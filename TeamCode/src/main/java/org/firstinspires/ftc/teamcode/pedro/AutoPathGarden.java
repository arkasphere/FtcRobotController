package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;

@Autonomous(name = "AutoPathGarden", group = "Autonomous")
public class AutoPathGarden extends LinearOpMode {

    private Follower follower;
    private Shooter shooter = new Shooter();
    private Intake intake = new Intake();

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(8.9663, 103.6085, 0);
    private final Pose shootPoint = poseFactory.of(57.3333, 9.202, 90);
    private final Pose path1Control = poseFactory.of(19.5176, 23.6798, 0);
    private final Pose point2Control = poseFactory.of(24.5717, 36.8285, 0);
    private final Pose end = poseFactory.of(24.5717, 36.8285, 0);


    public Path path1() {
        return Paths.curve(start, path1Control, shootPoint).linear(start, shootPoint);
    }

    public Path path2() {
        return Paths.curve(shootPoint, point2Control, end).linear(shootPoint, end);
    }
    public Command follow(Follower follower, Path path) {
        return Command.build()
                .setStart(() -> follower.follow(path))
                .setDone(() -> !follower.isBusy());
    }

    public Command shootCommand() {
        return Command.build()
                .setStart(() -> shooter.launch(true))
                .setDone(() -> true);
    }

    // Autonomous routine: Drive out (path1), launch ball, and return back (path2)
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                shootCommand(),
                follow(follower, path2())
        );
    }

    @Override
    public void runOpMode() {
        shooter.init(hardwareMap);
        intake.init(hardwareMap);
        Scheduler.reset();

        IMU imu = hardwareMap.get(IMU.class, "imu");
        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT
        );
        imu.initialize(new IMU.Parameters(orientationOnRobot));

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        intake.setIntake(false);
        shooter.idle();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            // Odometry Telemetry Outputs (X, Y, Heading)
            telemetry.addData("Pose X (Inches)", "%.2f", follower.pose().x());
            telemetry.addData("Pose Y (Inches)", "%.2f", follower.pose().y());
            telemetry.addData("Heading (Deg)", "%.2f", Math.toDegrees(follower.pose().heading()));
            telemetry.addData("Heading (Rad)", "%.2f", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Path Distance Remaining", "%.2f", follower.distanceToEndpoint());
                telemetry.addData("Path Index", follower.pathIndex());
            }

            telemetry.update();
        }
    }
}
