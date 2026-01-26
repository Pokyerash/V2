package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "FORWARD_APROAPE")
public class AUTOFORWARD_APROAPE extends LinearOpMode {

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
            drive.backward();
            sleep(950);
            drive.stop();
            out.MOuttake1.setPower(0.74);
            out.MOuttake2.setPower(0.74);
            assort.Assortment1.setPosition(0.14);
            assort.Assortment2.setPosition(0.14);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            out.MOuttake1.setPower(0.74);
            out.MOuttake2.setPower(0.74);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            out.MOuttake1.setPower(0.74);
            out.MOuttake2.setPower(0.74);
            assort.Assortment1.setPosition(0.88);
            assort.Assortment2.setPosition(0.88);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(400);
            sleep(400);
            drive.rotateL();
            sleep(350);
            drive.backward();
            sleep(600);
            drive.stop();
            sleep(300000000);
        }
    }
}