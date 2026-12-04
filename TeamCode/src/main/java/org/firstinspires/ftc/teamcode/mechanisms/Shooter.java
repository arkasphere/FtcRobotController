package org.firstinspires.ftc.teamcode.mechanisms;

import static android.os.SystemClock.sleep;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Shooter {

    private DcMotorEx launcher;
    private DcMotor transfer;
    public void init(HardwareMap hwMap) {
        launcher = hwMap.get(DcMotorEx.class, "launcherMotor1");
        transfer = hwMap.get(DcMotor.class, "transferMotor1");
        transfer.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(14.4, 0, 0, 14.1);
        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
    }

    public void idle() {
        launcher.setVelocity(3720);
    }
    public void launch(boolean shoot){
        if (shoot) {
            transfer.setPower(1.0);
            sleep(25);
            transfer.setPower(0.0);
            sleep(50);
            if (shoot) {
                if (!shoot);
            }
            }
        }
    }