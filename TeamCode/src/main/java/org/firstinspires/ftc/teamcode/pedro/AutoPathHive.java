package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;

@Autonomous(name = "AutoPathHive", group = "Autonomous")
public class AutoPathHive extends LinearOpMode {

    private Follower follower;
    private Shooter shooter = new Shooter();
    private Intake intake = new Intake();

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.066, 9.1062, 90);
    private final Pose path1 = poseFactory.of(59.066, 15.8734, 90);
    private final Pose point2 = poseFactory.of(27.5681, 46.6939, 135.6399);
    private final Pose point3 = poseFactory.of(14.335, 92.9468, 105.9659);

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).tangent();
    }

    public Path path3() {
        return Paths.line(point2, point3).tangent();
    }

    public Command follow(Follower follower, Path path) {
        return Command.build()
                .setStart(() -> follower.follow(path))
                .setDone(() -> !follower.isBusy());
    }

    public Command idleCommand() {
        return Command.build()
                .setStart(() -> shooter.idle());
    }

    public Command shootCommand() {
        return Command.build()
                .setStart(() -> shooter.launch(true));
    }

    // Autonomous routine: Idle/spin-up, wait 2s, shoot, wait 10s, then drive path1
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                shootCommand()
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