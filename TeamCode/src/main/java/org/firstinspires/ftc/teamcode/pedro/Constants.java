package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Localizer;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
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

            c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
            c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
            c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
            c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
        });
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

        // 3. Algorithm Config
        ForesightConfig foresightConfig = new ForesightConfig(c -> {
            // Tuning parameters generated from running ForesightTuner
        });
        Foresight algorithm = new Foresight(foresightConfig);

        // 4. Return Follower instance
        return new Follower(localizer, drivetrain, algorithm);
    }
}
