package org.firstinspires.ftc.teamcode.OPMODES;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;
import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;

@TeleOp (name = "TELEOP") // primitiv
public class Teleop extends LinearOpMode{

    Drivetrain drivetrain = new Drivetrain();
    Intake intake = new Intake();
    Outtake outtake = new Outtake();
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

    FtcDashboard dash = FtcDashboard.getInstance();

    double forward, strafe, rotate;

    public void runOpMode(){

        ElapsedTime kiribati = new ElapsedTime();
        drivetrain.initDrivetrain(hardwareMap);
        intake.initIntake(hardwareMap);
        outtake.initOuttake(hardwareMap);
        assortment.initAssortment(hardwareMap);
        int a = 0;
        kiribati.time();

        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {

            forward = gamepad1.right_stick_y;
            rotate = gamepad1.right_stick_x;
            strafe = gamepad1.left_stick_x;

            drivetrain.LeftBack.setPower(-forward + strafe + rotate);
            drivetrain.RightBack.setPower(-forward + strafe - rotate);
            drivetrain.RightFront.setPower(-forward - strafe - rotate);
            drivetrain.LeftFront.setPower(-forward - strafe + rotate);

            if(gamepad2.right_trigger > 0 || gamepad1.right_trigger > 0){
                intake.Collect.setPower(CPIPIDController(20000, intake.Collect.getVelocity()));
            }

            if(gamepad2.left_trigger > 0|| gamepad1.left_trigger > 0){
                intake.Collect.setPower(-CPIPIDController(20000, intake.Collect.getVelocity()));
            }

            if(gamepad2.triangle || gamepad1.right_bumper){
                outtake.MOuttake1.setPower(OPIPIDController(2296, outtake.MOuttake1.getVelocity()));
                outtake.MOuttake2.setPower(OPIPIDController(2296, outtake.MOuttake2.getVelocity()));
                intake.Collect.setPower(CPIPIDController(20000, intake.Collect.getVelocity()));
            }

            if(gamepad2.right_stick_button){
                outtake.MOuttake1.setPower(OPIPIDController(2296, outtake.MOuttake1.getVelocity()));
                outtake.MOuttake2.setPower(OPIPIDController(2296, outtake.MOuttake2.getVelocity()));
                intake.Collect.setPower((CPIPIDController(20000, intake.Collect.getVelocity())));
            }

            if(gamepad1.left_bumper){
                outtake.MOuttake1.setPower(-OPIPIDController(2296, outtake.MOuttake1.getVelocity()));
                outtake.MOuttake2.setPower(-OPIPIDController(2296, outtake.MOuttake2.getVelocity()));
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
                intake.Collect.setPower(0);
                outtake.MOuttake1.setPower(0);
                outtake.MOuttake2.setPower(0);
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

            if((gamepad2.left_stick_y > 0 || gamepad1.dpad_up)){
                assortment.Up.setPosition(0);

            }

            if(kiribati.milliseconds()>300){
                assortment.Up.setPosition(0);
            }


            if(gamepad2.left_stick_y < 0 || gamepad1.triangle){
                assortment.Up.setPosition(0.3);
                kiribati.reset();
            }

            if(gamepad1.share){
                outtake.AOuttake.setPosition(0.98);
            }

            if(gamepad1.options){
                outtake.AOuttake.setPosition(0.45);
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