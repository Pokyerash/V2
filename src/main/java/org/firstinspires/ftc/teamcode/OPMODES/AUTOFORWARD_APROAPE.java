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
            out.MOuttake1.setPower(0.77);
            out.MOuttake2.setPower(0.77);
            drive.forward();
            sleep(950);
            drive.stop();
            drive.rotateL();
            sleep(44);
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
            drive.rotateR();
            sleep(205);
            drive.stop();
            sleep(100);
            drive.strafeR();
            sleep(300);
            drive.stop();
            sleep(100);
            in.Collect.setPower(1);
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
            sleep(238);
            out.MOuttake1.setPower(0.83);
            out.MOuttake2.setPower(0.83);
            drive.strafeL();
            sleep(160);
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
            drive.strafeR();
            sleep(250);
            drive.stop();
            sleep(300000000);

        }
    }
}