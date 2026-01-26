package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "FORWARD_DEPARTE")
public class AUTOFORWARD_DEPARTE extends LinearOpMode {

    Outtake out = new Outtake();
    Intake in = new Intake();
    Drivetrain drive =  new Drivetrain();
    Assortment assort = new Assortment();

    public void runOpMode(){

        out.initOuttake(hardwareMap);
        in.initIntake(hardwareMap);
        drive.initDrivetrain(hardwareMap);
        assort.Up = hardwareMap.get(Servo.class, "Palmuta");
        assort.Assortment1 = hardwareMap.get(Servo.class, "A1");
        assort.Assortment2 = hardwareMap.get(Servo.class, "A2");

        assort.Sensor1 = hardwareMap.get(ColorSensor.class, "S1");
        //Sensor2 = hardwareMap.get(ColorSensor.class, "S2");

        assort.Assortment1.setPosition(0.14);
        assort.Assortment2.setPosition(0.14);
        assort.Up.setPosition(0.02);

        waitForStart();
        while(opModeIsActive()){
            drive.forward();
            sleep(450);
            drive.stop();
            sleep(300000000);
        }
    }
}