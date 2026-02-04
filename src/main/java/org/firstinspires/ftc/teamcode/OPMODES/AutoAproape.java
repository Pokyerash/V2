package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "APROAPE")
public class AutoAproape extends LinearOpMode {

    Assortment assort = new Assortment();
    Drivetrain drive = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();

    public void runOpMode(){

        assort.initAssortmentA(hardwareMap);
        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);

        waitForStart();
        while (opModeIsActive()){
            out.MOuttake1.setPower(0.777);
            out.MOuttake2.setPower(0.777);
            drive.forward();
            sleep(950);
            drive.rotateL();
            sleep(10);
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
            drive.rotateL();
            sleep(178);
            drive.stop();
            sleep(100);
            drive.strafeL();
            sleep(290);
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
            drive.rotateR();
            sleep(190);
            out.MOuttake1.setPower(0.83);
            out.MOuttake2.setPower(0.83);
            drive.strafeL();
            sleep(250);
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
            drive.strafeL();
            sleep(250);
            drive.stop();
            sleep(300000000);
        }
    }
}