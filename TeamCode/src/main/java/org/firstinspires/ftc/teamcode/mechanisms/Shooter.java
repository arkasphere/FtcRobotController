package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Shooter {

    private DcMotorEx launcher;
    private DcMotor transfer;

    public void init(HardwareMap hwMap) {
        try {
            launcher = hwMap.get(DcMotorEx.class, "launcherMotor1");
            launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            PIDFCoefficients pidfCoefficients = new PIDFCoefficients(14.8, 0, 0, 13.2);
            launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        } catch (Exception e) {
            launcher = null;
        }

        try {
            transfer = hwMap.get(DcMotor.class, "transferMotor1");
            transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        } catch (Exception e) {
            transfer = null;
        }
    }

    public void idle() {
        if (launcher != null) {
            launcher.setVelocity(1320);
        }
    }

    public void launch(boolean shoot) {
        if (transfer != null) {
            if (shoot) {
                transfer.setPower(1.0);
            } else {
                transfer.setPower(0.0);
            }
        }
    }
}