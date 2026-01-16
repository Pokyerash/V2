/*package org.firstinspires.ftc.teamcode.OPMODES;

import android.graphics.Color;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@TeleOp
public class unTeleopMarcaChezu extends LinearOpMode {

    FtcDashboard dash = FtcDashboard.getInstance();

    Drivetrain drive = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();
    Assortment assortment = new Assortment();

    double forward, strafe, rotate;

    enum CollectState { Collect_START, Collect_NEXT, Collect_STOP }
    enum ScoreState { Score_START, Score_NEXT, Score_STOP }

    // ---------------------------------------------------------
    //  Detectare culoare (GREEN / PURPLE) folosind HSV
    // ---------------------------------------------------------
    public String detectPixelColor() {

        int r = assortment.Sensor1.red();
        int g = assortment.Sensor1.green();
        int b = assortment.Sensor1.blue();

        float hsv[] = new float[3];
        Color.RGBToHSV(r * 8, g * 8, b * 8, hsv);

        float hue = hsv[0];

        // Folosește valorile calibrate de tine
        if (hue > 108 && hue < 170) {
            return "GREEN";
        }

        if (hue > 185 && hue < 235 && b > r) {
            return "PURPLE";
        }

        return "NONE";
    }


    // ---------------------------------------------------------
    //  Program principal
    // ---------------------------------------------------------
    @Override
    public void runOpMode() {

        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);
        assortment.initAssortment(hardwareMap);

        CollectState collectState = CollectState.Collect_START;
        ScoreState scoreState = ScoreState.Score_START;

        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {

            // ---------------------------------------------------------
            //  Drivetrain control (normalizat)
            // ---------------------------------------------------------
            forward = gamepad1.right_stick_y;
            rotate = gamepad1.right_stick_x;
            strafe = gamepad1.left_stick_x;

            double max = Math.max(1.0, Math.abs(forward) + Math.abs(strafe) + Math.abs(rotate));

            drive.LeftBack.setPower((-forward - strafe + rotate) / max);
            drive.RightBack.setPower((-forward + strafe - rotate) / max);
            drive.RightFront.setPower((-forward - strafe - rotate) / max);
            drive.LeftFront.setPower((-forward + strafe + rotate) / max);

            // ---------------------------------------------------------
            //  Detectare culoare artefact
            // ---------------------------------------------------------
            String pixel = detectPixelColor();

            // ---------------------------------------------------------
            //  State machine pentru colectare
            // ---------------------------------------------------------
            switch (collectState) {

                case Collect_START:
                    if (gamepad2.right_trigger > 0) {
                        in.Collect.setPower(0.6);
                    }

                    if (pixel.equals("GREEN") || pixel.equals("PURPLE")) {
                        assortment.Assortment1.setPosition(0.3);
                        assortment.Assortment2.setPosition(0.3);
                        collectState = CollectState.Collect_NEXT;
                    }
                    break;

                case Collect_NEXT:
                    if (pixel.equals("GREEN") || pixel.equals("PURPLE")) {
                        assortment.Assortment1.setPosition(0.6);
                        assortment.Assortment2.setPosition(0.6);
                        collectState = CollectState.Collect_STOP;
                    }
                    break;

                case Collect_STOP:
                    if (pixel.equals("GREEN") || pixel.equals("PURPLE")) {
                        in.Collect.setPower(0);
                        collectState = CollectState.Collect_START;
                    }
                    break;
            }

            // ---------------------------------------------------------
            //  State machine pentru scoring
            // ---------------------------------------------------------
            switch (scoreState) {

                case Score_START:
                    if (gamepad2.y) {
                        assortment.Assortment1.setPosition(0);
                        assortment.Assortment2.setPosition(0);
                        sleep(1000);

                        assortment.Up.setPosition(1);
                        sleep(1000);

                        out.MOuttake1.setPower(1);
                        out.MOuttake2.setPower(1);

                        scoreState = ScoreState.Score_NEXT;
                    }
                    break;

                case Score_NEXT:
                    assortment.Up.setPosition(0);
                    sleep(1000);

                    assortment.Assortment1.setPosition(0.3);
                    assortment.Assortment2.setPosition(0.3);
                    sleep(1000);

                    assortment.Up.setPosition(1);
                    sleep(2000);

                    out.MOuttake1.setPower(0);
                    out.MOuttake2.setPower(0);

                    scoreState = ScoreState.Score_STOP;
                    break;

                case Score_STOP:
                    assortment.Up.setPosition(0);
                    sleep(1000);

                    assortment.Assortment1.setPosition(0.3);
                    assortment.Assortment2.setPosition(0.3);
                    sleep(1000);

                    assortment.Up.setPosition(1);

                    scoreState = ScoreState.Score_START;
                    break;
            }

            // ---------------------------------------------------------
            //  Manual overrides
            // ---------------------------------------------------------
            if (gamepad2.dpad_down) {
                in.Collect.setPower(0);
            }

            if (gamepad2.dpad_up) {
                out.MOuttake1.setPower(0);
                out.MOuttake2.setPower(0);
            }

            // ---------------------------------------------------------
            //  Telemetry
            // ---------------------------------------------------------
            telemetry.addData("Pixel", pixel);
            telemetry.update();
        }
    }


}


 */