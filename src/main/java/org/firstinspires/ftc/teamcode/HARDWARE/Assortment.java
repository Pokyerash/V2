package org.firstinspires.ftc.teamcode.HARDWARE;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ColorSensor;

public class Assortment {

    public Servo Assortment1; // servo sistem de sortare dreapta
    public Servo Assortment2; // servo sistem de sortare stanga
    public Servo Up; // servo care ridica mingea la outtake

    public ColorSensor Sensor1; // senzor culore sistem de sortare
    public ColorSensor Sensor2; // senzor culore sistem de sortare

    public void initAssortmentA(HardwareMap hardwareMap){

        Up = hardwareMap.get(Servo.class, "Palmuta");
        Assortment1 = hardwareMap.get(Servo.class, "A1");
        Assortment2 = hardwareMap.get(Servo.class, "A2");

        Sensor1 = hardwareMap.get(ColorSensor.class, "S1");
        Sensor2 = hardwareMap.get(ColorSensor.class, "S2");

        Assortment1.setPosition(0.14);
        Assortment2.setPosition(0.14);
        Up.setPosition(0.02);

    }

    public void initAssortmentT(HardwareMap hardwareMap){

        Up = hardwareMap.get(Servo.class, "Palmuta");
        Assortment1 = hardwareMap.get(Servo.class, "A1");
        Assortment2 = hardwareMap.get(Servo.class, "A2");

        Sensor1 = hardwareMap.get(ColorSensor.class, "S1"); // intake
        Sensor2 = hardwareMap.get(ColorSensor.class, "S2"); //outtake

        //Assortment1.setPosition(0.048);
        //Assortment2.setPosition(0.048);
        Up.setPosition(0.02);

    }

    public class Collect1 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Assortment1.setPosition(0.048);
            Assortment2.setPosition(0.048);
            return false;
        }
    }

    public Action Collect1(){
        return new Collect1();
    }

    public class Collect2 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Assortment1.setPosition(0.42);
            Assortment2.setPosition(0.42);
            return false;
        }
    }

    public Action Collect2(){
        return new Collect2();
    }

    public class Collect3 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Assortment1.setPosition(0.79);
            Assortment2.setPosition(0.79);
            return false;
        }
    }

    public Action Collect3(){
        return new Collect3();
    }

    public class Shoot1 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Assortment1.setPosition(0.12);
            Assortment2.setPosition(0.12);
            return false;
        }
    }

    public Action Shoot1(){
        return new Shoot1();
    }

    public class Shoot2 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Assortment1.setPosition(0.50);
            Assortment2.setPosition(0.50);
            return false;
        }
    }

    public Action Shoot2(){
        return new Shoot2();
    }

    public class Shoot3 implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Assortment1.setPosition(0.85);
            Assortment2.setPosition(0.85);
            return false;
        }
    }

    public Action Shoot3(){
        return new Shoot3();
    }

    public class RiseUp implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Up.setPosition(0.3);
            return false;
        }
    }

    public Action RiseUp(){
        return new RiseUp();
    }

    public class GoDown  implements Action {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            Up.setPosition(0);
            return false;
        }
    }

    public Action GoDown(){
        return new GoDown();
    }

}