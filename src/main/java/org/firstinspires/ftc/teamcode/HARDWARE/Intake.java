package org.firstinspires.ftc.teamcode.HARDWARE;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    public DcMotorEx Collect; //motorul de la intake

    public void initIntake(HardwareMap hardwareMap) {

        Collect = hardwareMap.get(DcMotorEx.class, "MIntake");
        Collect.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        Collect.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        Collect.setDirection(DcMotorEx.Direction.REVERSE);

    }

    public class StartIntake implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
                Collect.setPower(1);
            return false;
        }
    }

    public Action StartIntake(){
        return new StartIntake();
    }

    public class StopIntake implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Collect.setPower(0);
            return false;
        }
    }

    public Action StopIntake(){
        return new StopIntake();
    }

}