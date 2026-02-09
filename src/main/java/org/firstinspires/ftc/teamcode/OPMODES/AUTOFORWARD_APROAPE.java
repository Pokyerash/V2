package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "FORWARD_APROAPE-RED")
public class AUTOFORWARD_APROAPE extends LinearOpMode {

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
            out.MOuttake1.setPower(0.76);
            out.MOuttake2.setPower(0.76);
            drive.forward();
            sleep(950);
            drive.stop();
            drive.rotateL();
            sleep(25);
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
            drive.rotateR();
            sleep(205);
            drive.stop();
            sleep(100);
            drive.strafeR();
            sleep(325);
            drive.stop();
            sleep(100);
            in.Collect.setPower(1);               //colectare primele 3
            drive.backward2();
            assort.Assortment1.setPosition(0.048);
            assort.Assortment2.setPosition(0.048);
            sleep(2540);
            assort.Assortment1.setPosition(0.42);
            assort.Assortment2.setPosition(0.42);
            sleep(600);
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            sleep(790);
            drive.forward();
            sleep(520);
            drive.rotateL();
            sleep(220);
            out.MOuttake1.setPower(0.85);      //aruncare primele 3 de pe linie
            out.MOuttake2.setPower(0.85);
            drive.strafeL();
            sleep(180);
            drive.stop();
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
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
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            in.Collect.setPower(0);
            drive.rotateR();              //aliniere colect linea 2
            sleep(220);
            drive.stop();
            drive.strafeR();
            sleep(650);
            drive.stop();
            drive.rotateL();
            sleep(35);
            drive.stop();
            in.Collect.setPower(1);                        //caolectare a doua linie 3 bile
            drive.backward2();
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            sleep(2340);
            assort.Assortment1.setPosition(0.42);
            assort.Assortment2.setPosition(0.42);
            sleep(600);
            assort.Assortment1.setPosition(0.048);
            assort.Assortment2.setPosition(0.048);
            sleep(790);                           //aliniere aruncare
            drive.forward();
            sleep(300);
            drive.strafeL();
            sleep(1220);
            drive.rotateL();
            sleep(100);
            drive.stop();
            out.MOuttake1.setPower(0.83);      //aruncare a doua linie 3 bile
            out.MOuttake2.setPower(0.83);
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
            drive.strafeR();
            sleep(900);
            drive.stop();


            sleep(300000000);

        }
    }
}