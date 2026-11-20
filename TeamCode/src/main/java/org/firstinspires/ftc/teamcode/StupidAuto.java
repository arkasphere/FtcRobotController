package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

import java.net.ProtocolException;
import java.security.ProtectionDomain;

@Autonomous
public class StupidAuto extends OpMode {


    MecanumDrive mecDrive = new MecanumDrive();
    double forward, strafe, yaw;
    @Override
    public void init() {
        mecDrive.init(hardwareMap);

        forward = 1.0;
        strafe = 0.0;
        yaw = 0.0;
        waitMs(100);
        forward = -1.0;
        waitMs(100);
    }

    @Override
    public void loop() {

    }
}

