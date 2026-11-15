package org.firstinspires.ftc.teamcode.mechanisms;

import static android.os.SystemClock.sleep;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import android.app.ApplicationErrorReport;
import android.util.Log;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.RobotLog;

public class Shooter {

    private DcMotor launcher;
    public void init(HardwareMap hwMap) {
        launcher = hwMap.get(DcMotor.class, "launcherMotor1");
    }

    public void launch(boolean shoot, double power){
        if (shoot){
            launcher.setPower(power);
        }
        else {
            launcher.setPower(0.0);
        }
    }
}