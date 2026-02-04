package org.firstinspires.ftc.teamcode.OPMODES;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@TeleOp(name = "TeleOpSemiAutomatizat")
public class TeleOpSemiAutomatizat extends LinearOpMode {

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

    double OintegralSum = 0;
    double OkP = 0.15;
    double OkI = 0.05;
    double OkD = 0;
    private double OlastError = 0;
    ElapsedTime Otimer = new ElapsedTime();

    double forward, strafe, rotate;

    enum ScoreState { Score_START,
        Score_NEXT,
        Score_STOP,
        Score_DO_START_SEQUENCE
    }

    double currenttime;

    ElapsedTime timer = new ElapsedTime();

    public void runOpMode(){

        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);
        assortment.initAssortmentT(hardwareMap);
        ScoreState scoreState = ScoreState.Score_START;

        waitForStart();
        while (opModeIsActive() && !isStopRequested()){

            forward = gamepad1.right_stick_y;
            rotate = gamepad1.right_stick_x;
            strafe = gamepad1.left_stick_x;

            drive.LeftBack.setPower(-forward - strafe + rotate);
            drive.RightBack.setPower(-forward + strafe - rotate);
            drive.RightFront.setPower(-forward - strafe - rotate);
            drive.LeftFront.setPower(-forward + strafe + rotate);

            switch (scoreState) {
                case Score_START:
                    if (gamepad2.triangle || gamepad1.right_bumper) {
                        // Pasul 1: Pornim motoarele și setăm poziția inițială
                        out.MOuttake1.setPower(OPIPIDController(2296, out.MOuttake1.getVelocity()));
                        out.MOuttake2.setPower(OPIPIDController(2296, out.MOuttake2.getVelocity()));
                        assortment.Assortment1.setPosition(0.88);
                        assortment.Assortment2.setPosition(0.88);

                        // PORNEȘTE TIMER-UL și treci la starea de execuție
                        timer.reset();
                        scoreState = ScoreState.Score_DO_START_SEQUENCE;
                    }
                    break;

                case Score_DO_START_SEQUENCE:
                    // Aici lăsăm timpul să curgă fără să resetăm timer-ul la fiecare loop
                    double time = timer.milliseconds();

                    if (time >= 200 && time < 250) {
                        assortment.Up.setPosition(0.3);
                    }

                    if (time >= 300 && time < 350) {
                        assortment.Up.setPosition(0);
                    }

                    if (time >= 300) {
                        // Abia după ce s-a terminat secvența de timp, trecem la NEXT
                        timer.reset();
                        scoreState = ScoreState.Score_NEXT;
                    }
                    break;

                case Score_NEXT:
                    double timeNext = timer.milliseconds();

                    if (timeNext >= 100) {
                        assortment.Assortment1.setPosition(0.50);
                        assortment.Assortment2.setPosition(0.50);
                    }

                    if (timeNext >= 400) {
                        assortment.Up.setPosition(0.3);
                    }

                    if (timeNext >= 500) {
                        assortment.Up.setPosition(0);
                        timer.reset();
                        scoreState = ScoreState.Score_STOP;
                    }
                    break;
            }

            if(gamepad2.right_trigger > 0 || gamepad1.right_trigger > 0){
                in.Collect.setPower(CPIPIDController(20000, in.Collect.getVelocity()));
            }

            if(gamepad2.left_trigger > 0|| gamepad1.left_trigger > 0){
                in.Collect.setPower(-CPIPIDController(20000, in.Collect.getVelocity()));
            }

            if(gamepad2.right_stick_button){
                out.MOuttake1.setPower(OPIPIDController(2296, out.MOuttake1.getVelocity()));
                out.MOuttake2.setPower(OPIPIDController(2296, out.MOuttake2.getVelocity()));
                in.Collect.setPower((CPIPIDController(20000, in.Collect.getVelocity())));
            }

            if(gamepad1.left_bumper){
                out.MOuttake1.setPower(-OPIPIDController(20000, in.Collect.getVelocity()));
                out.MOuttake2.setPower(-OPIPIDController(20000, in.Collect.getVelocity()));
            }

            if(gamepad2.dpad_left || gamepad1.dpad_left){
                assortment.Assortment1.setPosition(0.048);
                assortment.Assortment2.setPosition(0.048);
            }

            if(gamepad2.dpad_down || gamepad1.dpad_down){
                assortment.Assortment1.setPosition(0.42);
                assortment.Assortment2.setPosition(0.42);
            }

            if(gamepad2.dpad_right || gamepad1.dpad_right){
                assortment.Assortment1.setPosition(0.79);
                assortment.Assortment2.setPosition(0.79);
            }

            if(gamepad2.touchpad || gamepad1.touchpad){
                in.Collect.setPower(0);
                out.MOuttake1.setPower(0);
                out.MOuttake2.setPower(0);
            }

            if(gamepad2.a || gamepad1.square){
                assortment.Assortment1.setPosition(0.50);
                assortment.Assortment2.setPosition(0.50);
            }

            if(gamepad2.circle || gamepad1.cross){
                assortment.Assortment1.setPosition(0.14);
                assortment.Assortment2.setPosition(0.14);
            }

            if(gamepad2.square || gamepad1.circle){
                assortment.Assortment1.setPosition(0.88);
                assortment.Assortment2.setPosition(0.88);
            }

            if(gamepad2.left_stick_y > 0 || gamepad1.dpad_up){
                assortment.Up.setPosition(0);
            }

            if(gamepad2.left_stick_y < 0 || gamepad1.triangle){
                assortment.Up.setPosition(0.3);
            }

            if(gamepad1.share){
                out.AOuttake.setPosition(0.98);
            }

            if(gamepad1.options){
                out.AOuttake.setPosition(0.45);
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

}