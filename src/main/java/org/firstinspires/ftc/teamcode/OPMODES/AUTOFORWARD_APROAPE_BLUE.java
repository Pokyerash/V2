package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "FORWARD_APROAPE-BLUE")
public class AUTOFORWARD_APROAPE_BLUE extends LinearOpMode {

    Outtake out = new Outtake();
    Intake in = new Intake();
    Drivetrain drive = new Drivetrain();
    Assortment assort = new Assortment();

    public void runOpMode() {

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
        while (opModeIsActive()) {
            out.MOuttake1.setPower(0.82);
            out.MOuttake2.setPower(0.82);
            drive.forward();
            sleep(850);
            drive.stop();
            drive.rotateL();
            sleep(35);
            drive.stop();                              //incepe aruncarea preload
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(550);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            drive.rotateL();
            sleep(120);
            drive.stop();
            drive.strafeL();
            sleep( 380);
            drive.stop();
            sleep(300);
            in.Collect.setPower(1);               //colectare primele 3
            drive.backward3();
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            sleep(2240);
            assort.Assortment1.setPosition(0.42);
            assort.Assortment2.setPosition(0.42);
            sleep(600);
            assort.Assortment1.setPosition(0.048);
            assort.Assortment2.setPosition(0.048);
            sleep(625);
            drive.forward();
            sleep(530);
            drive.rotateR();
            sleep(220);
            drive.stop();
            out.MOuttake1.setPower(0.83);      //aruncare primele 3 de pe linie
            out.MOuttake2.setPower(0.83);
            drive.strafeR();
            sleep(230);
            drive.stop();
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            in.Collect.setPower(0);
            drive.rotateL();
            sleep(220);
            drive.stop();
            drive.strafeL();
            sleep(980);
            drive.stop();
            drive.rotateR();
            sleep(100);
            drive.stop();
            in.Collect.setPower(1);                        //caolectare a doua linie 3 bile
            drive.backward2();
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            sleep(2540);
            assort.Assortment1.setPosition(0.42);
            assort.Assortment2.setPosition(0.42);
            sleep(600);
            assort.Assortment1.setPosition(0.048);
            assort.Assortment2.setPosition(0.048);
            sleep(790);                           //aliniere aruncare
            drive.stop();
            drive.forward();
            sleep(450);
            drive.strafeR();
            sleep(1150);
            drive.rotateR();
            sleep(60);
            drive.stop();
            out.MOuttake1.setPower(0.82);      //aruncare a doua linie 3 bile
            out.MOuttake2.setPower(0.82);
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            drive.strafeL();
            sleep(900);
            drive.stop();
            sleep(300000000);

        }
    }
}