package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.mechanisms.Turret;

@TeleOp
public class FundamentOpMode extends OpMode {

//  mecanum dive mechanism
    MecanumDrive mecDrive = new MecanumDrive();
    double forward, strafe, yaw;

//   Turret
    Turret turret = new Turret();
    double hivePos;

    Intake intake = new Intake();
    boolean leftTrig;
    boolean leftBump;

//    Launcher
    Shooter shooter = new Shooter();
    boolean rightTrig;

    @Override
    public void init() {
        mecDrive.init(hardwareMap);
        turret.init(hardwareMap);
        intake.init(hardwareMap);
        shooter.init(hardwareMap);

    }
    @Override
    public void init_loop() {

    }
    @Override
    public void loop() {
//        Mecanum Drive
        forward = gamepad1.left_stick_y * -1;
        strafe = gamepad1.left_stick_x;
        yaw = gamepad1.right_stick_x;
        mecDrive.drive(forward, strafe, yaw, 1);

//       turret
        if (gamepad2.right_bumper) {
            hivePos = -90;
            telemetry.addData("hivePos", "right");
        }
        else if (gamepad2.left_bumper) {
            hivePos = 90;
            telemetry.addData("hivePos", "left");
        }
        turret.setServoPos(hivePos);

//        intake
        leftTrig = gamepad1.left_trigger_pressed;
        leftBump = gamepad1.left_bumper;
        intake.setIntake(leftTrig,leftBump);

//        Shooter
        rightTrig = gamepad1.right_trigger_pressed;
        shooter.launch(rightTrig);
    }
}