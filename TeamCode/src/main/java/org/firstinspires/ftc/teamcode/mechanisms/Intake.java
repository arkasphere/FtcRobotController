package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    private DcMotor intake;

    public void init(HardwareMap hwMap) {
        try {
            intake = hwMap.get(DcMotor.class, "intakeMotor");
        } catch (Exception e) {
            intake = null;
        }
    }

    public void setIntake(boolean backward) {
        if (intake != null) {
            if (backward) {
                intake.setPower(-1.0);
            } else {
                intake.setPower(1.0);
            }
        }
    }
}
