package org.firstinspires.ftc.teamcode.mechanisms;


import static android.service.autofill.Validators.or;

import androidx.annotation.AttrRes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;

@Autonomous
public class PersonalAuto extends OpMode {
    MecanumDrive mecDrive = new MecanumDrive();
    double forward, strafe, yaw;
    Odometry odometry = new Odometry();

    @Override
    public void init() {
        mecDrive.init(hardwareMap);
    }

    @Override
    public void loop() {
        //First path
        while (odometry.xRobo != odometry.adjustedEndX && odometry.yRobo != odometry.adjustedEndY) {
            odometry.pathPos(7.6624f, 103.4906, 0, 30.5, 103.0, 0);
        }
    }
}
