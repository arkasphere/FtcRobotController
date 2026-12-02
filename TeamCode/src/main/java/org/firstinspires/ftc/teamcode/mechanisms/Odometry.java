package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Odometry {

    private GoBildaPinpointDriver pinpoint;

    public void init(HardwareMap hwMap) {

        pinpoint = hwMap.get(GoBildaPinpointDriver.class, "pinpoint");
    }

    double adjustedStartX;
    double adjustedStartY;

    double adjustedEndX;
    double adjustedEndY;

    double forwardSpeed;
    double strafeSpeed;
    double rotateSpeed;
    double xRobo;
    double yRobo;
    double rRobo;
    public void pathPos(double givenStartX, double givenstartY, double startR, double givenEndX, double givenEndY, double endR) {
        xRobo = pinpoint.getPosX(DistanceUnit.INCH);
        yRobo = pinpoint.getPosY(DistanceUnit.INCH);
        rRobo = pinpoint.getPitch(AngleUnit.DEGREES);

        adjustedStartX = givenStartX + 3.5;
        adjustedStartY = givenstartY + 6.5;

        adjustedEndX = givenEndX + 3.5;
        adjustedEndY = givenEndY+6.5;

        forwardSpeed = (xRobo - adjustedEndX) / (adjustedStartX - adjustedEndX) + (Math.abs(adjustedStartX - adjustedEndX) / (adjustedStartX - adjustedEndX));
        strafeSpeed = (yRobo - adjustedStartY) / (adjustedStartY - adjustedEndY);
        rotateSpeed = rRobo - endR;



    }
}
