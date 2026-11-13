package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    private DcMotor launcher;
    public void init(HardwareMap hwMap) {
        launcher = hwMap.get(DcMotor.class, "launcherMotor1");
    }

    public void launch(boolean shoot){
        if (shoot){
            launcher.setPower(0.64);
        }
        else {
            launcher.setPower(0.0);
        }
    }
}