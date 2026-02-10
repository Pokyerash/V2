package org.firstinspires.ftc.teamcode.HARDWARE;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Outtake {

    public Servo AOuttake; // servoul de la outtake pt unghi
    public Servo TOuttake; // servoul de la outtake pt tureta
    public DcMotorEx MOuttake1; // motorul de la outtake dreapta
    public DcMotorEx MOuttake2; // motorul de la outtake stanga

    public void initOuttake(HardwareMap hardwareMap){

        AOuttake = hardwareMap.get(Servo.class, "Unghi");
        TOuttake = hardwareMap.get(Servo.class, "GearOut");
        MOuttake1 = hardwareMap.get(DcMotorEx.class, "Outtake1");
        MOuttake2 = hardwareMap.get(DcMotorEx.class, "Outtake2");

        MOuttake1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        MOuttake1.setDirection(DcMotorSimple.Direction.FORWARD);
        MOuttake1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        MOuttake2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        MOuttake2.setDirection(DcMotorSimple.Direction.REVERSE);
        MOuttake2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        AOuttake.setPosition(0.98);
        TOuttake.setPosition(0.5);
    }

    public void initOuttakeAR(HardwareMap hardwareMap){

        AOuttake = hardwareMap.get(Servo.class, "Unghi");
        TOuttake = hardwareMap.get(Servo.class, "GearOut");
        MOuttake1 = hardwareMap.get(DcMotorEx.class, "Outtake1");
        MOuttake2 = hardwareMap.get(DcMotorEx.class, "Outtake2");

        MOuttake1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        MOuttake1.setDirection(DcMotorSimple.Direction.FORWARD);
        MOuttake1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        MOuttake2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        MOuttake2.setDirection(DcMotorSimple.Direction.REVERSE);
        MOuttake2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        AOuttake.setPosition(0.98);
        TOuttake.setPosition(0.24);
    }

    public class StartOuttakeF0 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            MOuttake1.setPower(0.92);
            MOuttake2.setPower(0.92);
            return false;
        }
    }

    public Action StartOuttakeF0(){
        return new StartOuttakeF0();
    }


    public class StartOuttakeF implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            MOuttake1.setPower(0.95);
            MOuttake2.setPower(0.95);
            return false;
        }
    }

    public Action StartOuttakeF(){
        return new StartOuttakeF();
    }

    public class StartOuttakeF1 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            MOuttake1.setPower(0.98);
            MOuttake2.setPower(0.98);
            return false;
        }
    }

    public Action StartOuttakeF1(){
        return new StartOuttakeF1();
    }

    public class StartOuttakeC implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            MOuttake1.setPower(0.8);
            MOuttake2.setPower(0.8);
            return false;
        }
    }

    public Action StartOuttakeC(){
        return new StartOuttakeC();
    }

    public class StopOuttake implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            MOuttake1.setPower(0);
            MOuttake2.setPower(0);
            return false;
        }
    }

    public Action StopOuttake(){
        return new StopOuttake();
    }

    public class ABlue implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            TOuttake.setPosition(1);
            return false;
        }
    }

    public Action ABlue(){
        return new ABlue();
    }

    public class ARed implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            TOuttake.setPosition(0.28);//28
            return false;
        }
    }

    public Action ARed(){
        return new ARed();
    }

    public class ARed1 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            TOuttake.setPosition(0.24);//28
            return false;
        }
    }

    public Action ARed1(){
        return new ARed1();
    }

    public class AReset implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            TOuttake.setPosition(0.5);
            return false;
        }
    }

    public Action AReset(){
        return new AReset();
    }

}