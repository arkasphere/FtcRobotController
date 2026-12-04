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

@Autonomous(name = "AutoPath", group = "Autonomous")
public class AutoPath extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose park = poseFactory.of(7.7, 103.0, 0);
    private final Pose end = poseFactory.of(15.0, 103.6, 0);

    public Path path1() {
        return Paths.line(park, end).linear(park, end);
    }

    public Path path2() {
        return Paths.line(end, park).linear(end, park);
    }

    public Command follow(Follower follower, Path path) {
        return Command.build()
                .setStart(() -> follower.follow(path))
                .setDone(() -> !follower.isBusy());
    }

    // Autonomous routine: Drive out (path1) and return back (path2)
    public Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                follow(follower, path2())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();

        IMU imu = hardwareMap.get(IMU.class, "imu");
        RevHubOrientationOnRobot orientationOnRobot = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.RIGHT
        );
        imu.initialize(new IMU.Parameters(orientationOnRobot));

        follower = Constants.create(hardwareMap);
        follower.setPose(park);
        follower.update();

        waitForStart();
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
