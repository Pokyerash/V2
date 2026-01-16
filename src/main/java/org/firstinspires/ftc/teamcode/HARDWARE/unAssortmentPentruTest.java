package org.firstinspires.ftc.teamcode.HARDWARE;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ColorSensor;

public class unAssortmentPentruTest {


    public ColorSensor Sensor1;// senzor culore sistem de sortare
    public Servo servoSebi;

    public void initAssortmentTestSingle(HardwareMap hardwareMap){



        Sensor1 = hardwareMap.get(ColorSensor.class, "S1");
        servoSebi = hardwareMap.get(Servo.class,"Sebicu");
        servoSebi.setPosition(0);


    }
}