package org.firstinspires.ftc.teamcode.OPMODES;

import android.graphics.Color;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.HARDWARE.unAssortmentPentruTest;

@TeleOp(name = "Color Sensor Calibrare", group = "Testing")
public class TestSenzorCuloare extends LinearOpMode {

    unAssortmentPentruTest assortment = new unAssortmentPentruTest();

    // AICI modifici TU pragurile după ce vezi valorile
    double GREEN_HUE_MIN = 156;
    double GREEN_HUE_MAX = 160;

    double PURPLE_HUE_MIN = 185;
    double PURPLE_HUE_MAX = 235;

    @Override
    public void runOpMode() {

        assortment.initAssortmentTestSingle(hardwareMap);

        telemetry.addLine("Calibrare senzor culoare");
        telemetry.addLine("Apropie senzorul de: verde, mov, rosu, podea");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            int r = assortment.Sensor1.red();
            int g = assortment.Sensor1.green();
            int b = assortment.Sensor1.blue();

            float hsv[] = new float[3];
            Color.RGBToHSV(r * 8, g * 8, b * 8, hsv);

            float hue = hsv[0];

            String detected = detectColor(hue, r, g, b);

            telemetry.addData("R", r);
            telemetry.addData("G", g);
            telemetry.addData("B", b);
            telemetry.addData("HUE", hue);
            telemetry.addData("Detected", detected);
            telemetry.update();
        }
        if(gamepad2.dpad_left){
            assortment.servoSebi.setPosition(1);
        }
    }

    private String detectColor(float hue, int r, int g, int b) {

        if (hue > GREEN_HUE_MIN && hue < GREEN_HUE_MAX) {
            return "GREEN";
        }

        if (hue > PURPLE_HUE_MIN && hue < PURPLE_HUE_MAX && b >= r) {
            return "PURPLE";
        }

        return "NONE";
    }

}
