package org.firstinspires.ftc.teamcode.mechanisms;

import static android.os.SystemClock.sleep;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {

    private DcMotor launcher;
    private DcMotor transfer;
    public void init(HardwareMap hwMap) {
        launcher = hwMap.get(DcMotor.class, "launcherMotor1");
        transfer = hwMap.get(DcMotor.class, "transferMotor1");
    }

    public void idle () {
        launcher.setPower(0.64);
    }
    public void launch(boolean shoot){
        if (shoot) {
            transfer.setPower(1.0);
            sleep(100);
            transfer.setPower(0.0);
            sleep(20);
            }
        }
    }