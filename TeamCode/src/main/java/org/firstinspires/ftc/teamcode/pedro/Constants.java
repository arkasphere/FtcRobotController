package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Localizer;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    public static Follower create(HardwareMap hardwareMap) {
        // 1. Drivetrain Config
        MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
            c.frontLeftName.set("frontLeft");
            c.frontRightName.set("frontRight");
            c.backLeftName.set("backLeft");
            c.backRightName.set("backRight");

            c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
            c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
            c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
            c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
        });

        // Set drive motor run modes to RUN_USING_ENCODER
        DcMotorEx frontLeft = hardwareMap.get(DcMotorEx.class, "frontLeft");
        DcMotorEx frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
        DcMotorEx backLeft = hardwareMap.get(DcMotorEx.class, "backLeft");
        DcMotorEx backRight = hardwareMap.get(DcMotorEx.class, "backRight");

        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        Mecanum drivetrain = new Mecanum(hardwareMap, drivetrainConfig);

        // 2. Localizer Config (Example: Pinpoint)
        PinpointConfig localizerConfig = new PinpointConfig(c -> {
            c.name.set("odometryPod");
            c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
            c.xPodOffset.set(5.0);
            c.yPodOffset.set(3.3);
            c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
            c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
            c.globalDistanceUnit.set(DistanceUnit.INCH);
            c.offsetUnits.set(DistanceUnit.INCH);
        });
        Localizer localizer = new PinpointLocalizer(hardwareMap, localizerConfig);

        // 3. Algorithm Config (Foresight)
        ForesightConfig foresightConfig = new ForesightConfig(c -> {
            // Controllers
            c.headingFeedback.set(Controller.pid(1.5, 0.0, 0.05));
            c.forwardTranslational.set(Controller.pid(0.1, 0.0, 0.01));
            c.strafeTranslational.set(Controller.pid(0.1, 0.0, 0.01));
            c.brake.set(Controller.pid(0.1, 0.0, 0.01));
            c.coast.set(Controller.pid(0.05, 0.0, 0.005));

            // Velocities, Speed Cap & Decelerations
            c.maxPathSpeed.set(0.5);
            c.maxAchievableForwardVelocity.set(60.0);
            c.maxAchievableStrafeVelocity.set(50.0);
            c.naturalForwardDeceleration.set(100.0);
            c.naturalStrafeDeceleration.set(100.0);

            // Brake Coefficients
            c.linearBrakeCoefficients.set(Matrix.zero(2));
            c.quadraticBrakeCoefficients.set(Matrix.zero(2));
            c.headingBrakeCoefficients.set(Vector2D.zero());
        });
        Foresight algorithm = new Foresight(foresightConfig);

        // 4. Return Follower instance
        return new Follower(localizer, drivetrain, algorithm);
    }
}
