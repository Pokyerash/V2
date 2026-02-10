package org.firstinspires.ftc.teamcode.OPMODES;

import android.graphics.Color;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@TeleOp
public class TeleOpAutomatizat extends LinearOpMode {

    FtcDashboard dash = FtcDashboard.getInstance();

    Drivetrain drive = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();
    Assortment assortment = new Assortment();

    double CintegralSum = 0;
    double CkP = 0.15;
    double CkI = 0.05;
    double CkD = 0;
    private double ClastError = 0;
    ElapsedTime Ctimer = new ElapsedTime();
    ElapsedTime BzzzbzzzzThomas = new ElapsedTime();
    ElapsedTime timer = new ElapsedTime();

    double OintegralSum = 0;
    double OkP = 0.15;
    double OkI = 0.05;
    double OkD = 0;
    int LazeaEsteSmecher=0;
    int SebiEsteBossul=0;
    int ChezuEsteTatalLor=0;

    private double OlastError = 0;
    ElapsedTime Otimer = new ElapsedTime();

    double forward, strafe, rotate;

    enum CollectState { Collect_START,
        Collect_NEXT,
        Collect_STOP
    }

    enum ScoreState { Score_START,
        Score_NEXT,
        Score_RESET, Score_STOP
    }

    public String detectArtefactColor() {

        int red = assortment.Sensor1.red();
        int green = assortment.Sensor1.green();
        int blue = assortment.Sensor1.blue();

        float hsv[] = new float[3];
        Color.RGBToHSV(red * 8, green * 8, blue * 8, hsv);

        float hue = hsv[0];

        if (hue > 154 && hue < 170) { //156
            return "GREEN";
        }

        if (hue > 185 && hue < 235 && blue > red) {
            return "PURPLE";
        }

        return "NONE";
    }
    int GoDownRequiered1 = 0;
    int GoDownRequiered2 = 0;
    int GoDownRequiered3 = 0;
    int resetRequiered = 0;

    public void runOpMode(){

        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);
        assortment.initAssortmentT(hardwareMap);
        CollectState collectState = CollectState.Collect_START;
        ScoreState scoreState = ScoreState.Score_START;
        ElapsedTime BzzzbzzzzThomas = new ElapsedTime();
        BzzzbzzzzThomas.time();


        waitForStart();
        while (opModeIsActive() && !isStopRequested()){

            forward = gamepad1.right_stick_y;
            rotate = gamepad1.right_stick_x;
            strafe = gamepad1.left_stick_x;

            drive.LeftBack.setPower(-forward - strafe + rotate);
            drive.RightBack.setPower(-forward + strafe - rotate);
            drive.RightFront.setPower(-forward - strafe - rotate);
            drive.LeftFront.setPower(-forward + strafe + rotate);

            String artefact = detectArtefactColor();

            switch (collectState){ case Collect_START: if(gamepad2.right_trigger > 0 || gamepad1.right_trigger > 0) {
                in.Collect.setPower(CPIPIDController(20000, in.Collect.getVelocity()));
                LazeaEsteSmecher=0;
                SebiEsteBossul=0;
                ChezuEsteTatalLor=0;
            }
                    while (LazeaEsteSmecher==0 && BzzzbzzzzThomas.milliseconds()>500 &&(artefact.equals("GREEN") || artefact.equals("PURPLE"))) {
                        assortment.Assortment1.setPosition(0.42);
                        assortment.Assortment2.setPosition(0.42);
                        collectState = CollectState.Collect_NEXT;
                        LazeaEsteSmecher=1;
                        ChezuEsteTatalLor=0;
                        BzzzbzzzzThomas.reset();
                    }



                break;

                case Collect_NEXT:
                    while(SebiEsteBossul==0 && BzzzbzzzzThomas.milliseconds()>500 && (artefact.equals("GREEN") || artefact.equals("PURPLE"))){
                                         assortment.Assortment1.setPosition(0.79);
                                         assortment.Assortment2.setPosition(0.79);
                                         collectState = CollectState.Collect_STOP;
                                         SebiEsteBossul=1;
                                         LazeaEsteSmecher=0;
                                         BzzzbzzzzThomas.reset();
                    }
                break;

                case Collect_STOP: if(assortment.Assortment1.getPosition() == 0.79){
                    while(ChezuEsteTatalLor==0 && BzzzbzzzzThomas.milliseconds()>500 && (artefact.equals("GREEN") || artefact.equals("PURPLE"))){ in.Collect.setPower(0);
                                         collectState = CollectState.Collect_START;
                                         ChezuEsteTatalLor=1;
                                         SebiEsteBossul=1;
                                         LazeaEsteSmecher=1;
                    }}
                break;
            }




            /*switch (scoreState){ case Score_START: if(gamepad2.triangle || gamepad1.triangle){ assortment.Assortment1.setPosition(0.048);
                                                                   assortment.Assortment2.setPosition(0.048);
                                                                   sleep(1000);
                                                                   assortment.Up.setPosition(1);
                                                                   sleep(1000);
                                                                   out.MOuttake1.setPower(CPIPIDController(20000, out.MOuttake1.getVelocity()));
                                                                   out.MOuttake2.setPower(CPIPIDController(20000, out.MOuttake2.getVelocity()));
                                                                   scoreState = ScoreState.Score_NEXT;
            }
            break;
                case Score_NEXT: assortment.Up.setPosition(0);
                                 sleep(1000);
                                 assortment.Assortment1.setPosition(0.3);
                                 assortment.Assortment2.setPosition(0.3);
                                 sleep(1000);
                                 assortment.Up.setPosition(1);
                                 sleep (2000);
                                 out.MOuttake1.setPower(0);
                                 out.MOuttake2.setPower(0);
                                 scoreState = ScoreState.Score_STOP;
            break;
                case Score_STOP: assortment.Up.setPosition(0);
                    sleep(1000);
                    assortment.Assortment1.setPosition(0.3);
                    assortment.Assortment2.setPosition(0.3);
                    sleep(1000);
                    assortment.Up.setPosition(1);
                    sleep(200);
                    out.MOuttake1.setPower(0);
                    out.MOuttake2.setPower(0);
                    assortment.Up.setPosition(0);
                    assortment.Assortment1.setPosition(0);
                    assortment.Assortment2.setPosition(0);
                    scoreState = ScoreState.Score_START;
            break;
            }

             */

            switch (scoreState) {
                case Score_START:
                    if (gamepad2.triangle || gamepad1.triangle) {
                        GoDownRequiered1 = 1;
                        out.MOuttake1.setPower(0.8);
                        out.MOuttake2.setPower(0.8);
                        assortment.Assortment1.setPosition(0.85);
                        assortment.Assortment2.setPosition(0.85);
                    }
                    if(assortment.Assortment1.getPosition() == 0.85 || assortment.Assortment2.getPosition() == 0.85 && GoDownRequiered1 == 1){
                        timer.reset();
                    }
                    if(timer.seconds() > 1 && GoDownRequiered1 == 1){
                        assortment.Up.setPosition(0.3);
                    }
                    if(timer.seconds() > 1.3 && GoDownRequiered1 == 1){
                        assortment.Up.setPosition(0);
                    }
                    if (timer.seconds() > 1.5 && GoDownRequiered1 == 1) {
                        GoDownRequiered1 = 0;
                        resetRequiered = 1;
                        scoreState = ScoreState.Score_NEXT;
                    }
                    break;

                    case Score_NEXT:
                    if(resetRequiered == 1){
                        resetRequiered = 0;
                        timer.reset();
                    }
                    assortment.Assortment1.setPosition(0.5);
                    assortment.Assortment2.setPosition(0.5);
                    if(timer.seconds() > 0.6){
                        assortment.Up.setPosition(0.3);
                    }
                    if(timer.seconds() > 1){
                        assortment.Up.setPosition(0);
                        resetRequiered = 1;
                        scoreState = ScoreState.Score_STOP;
                    }
                    break;

                    case Score_STOP:
                        if(resetRequiered == 1){
                            timer.reset();
                            resetRequiered = 0;
                        }
                        if(timer.seconds() > 0.4) {
                            assortment.Assortment1.setPosition(0.12);
                            assortment.Assortment2.setPosition(0.12);
                        }
                        if(timer.seconds() > 0.8){
                            assortment.Up.setPosition(0.3);
                        }

                        if(timer.seconds() > 1.2){
                            assortment.Up.setPosition(0);
                            out.MOuttake1.setPower(0);
                            out.MOuttake2.setPower(0);
                            scoreState = ScoreState.Score_START;
                        }
                    break;
            }

            telemetry.addData("State", scoreState);
            telemetry.addData("Timp", timer.milliseconds());
            telemetry.addData("Variabila", GoDownRequiered2);
            telemetry.update();

            int r = assortment.Sensor1.red();
            int g = assortment.Sensor1.green();
            int b = assortment.Sensor1.blue();

            float hsv[] = new float[3];
            Color.RGBToHSV(r * 8, g * 8, b * 8, hsv);

            float hue = hsv[0];
            String detected = detectColor(hue, r, g, b);


            telemetry.addLine(String.valueOf(collectState));
            telemetry.update();
            telemetry.addLine("Culoare");
            if(artefact.equals("GREEN")){
                telemetry.addLine("GALBEN");
            }

            if(artefact.equals("PURPLE")){
                telemetry.addLine("PORTOCALIU");
            }

            if(gamepad2.left_trigger > 0 || gamepad1.left_trigger > 0){
            in.Collect.setPower(-CPIPIDController(20000, in.Collect.getVelocity()));
            }

            if(gamepad2.touchpad || gamepad1.touchpad){
                in.Collect.setPower(0);
                out.MOuttake1.setPower(0);
                out.MOuttake2.setPower(0);
                collectState = CollectState.Collect_START;
                scoreState = ScoreState.Score_START;
            }


            if(gamepad2.dpad_right || gamepad1.dpad_right){
                assortment.Assortment1.setPosition(0.048);
                assortment.Assortment2.setPosition(0.048);
            }

            if(gamepad2.dpad_down || gamepad1.dpad_down){
                assortment.Assortment1.setPosition(0.42);
                assortment.Assortment2.setPosition(0.42);
            }

            if(gamepad2.dpad_left || gamepad1.dpad_left){
                assortment.Assortment1.setPosition(0.79);
                assortment.Assortment2.setPosition(0.79);
            }



        }
    }

    public double CPIPIDController (double Creference, double Cstate){
        double Cerror = Creference - Cstate;
        CintegralSum+=Cerror * Ctimer.seconds();
        double Cderivative = (Cerror - ClastError) / Ctimer.seconds();
        ClastError = Cerror;
        Ctimer.reset();
        double Coutput = (Cerror * CkP) + (Cderivative * CkD) + (CintegralSum * CkI);
        return Coutput;
    }

    public double OPIPIDController (double Oreference, double Ostate){
        double Oerror = Oreference - Ostate;
        OintegralSum+=Oerror * Otimer.seconds();
        double Oderivative = (Oerror - OlastError) / Otimer.seconds();
        OlastError = Oerror;
        Otimer.reset();
        double Ooutput = (Oerror * OkP) + (Oderivative * OkD) + (OintegralSum * OkI);
        return Ooutput;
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

    double GREEN_HUE_MIN = 156;
    double GREEN_HUE_MAX = 160;

    double PURPLE_HUE_MIN = 185;
    double PURPLE_HUE_MAX = 235;

}