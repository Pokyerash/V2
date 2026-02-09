package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "DEPARTEROSU")
public class AutoDeparteRosu extends LinearOpMode {

    Assortment assort = new Assortment();
    Drivetrain drive = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();

    public void runOpMode() {

        assort.initAssortmentA(hardwareMap);
        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);

        waitForStart();
        while (opModeIsActive()) {
            out.MOuttake1.setPower(0.96);
            out.MOuttake2.setPower(0.96);
            out.TOuttake.setPosition(0.32);
            drive.backward();
            sleep(400);
            drive.stop();
            sleep(300);
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.32);
            out.MOuttake1.setPower(0.98);
            out.MOuttake2.setPower(0.98);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(900);
            assort.Up.setPosition(0.28);
            sleep(600);
            assort.Up.setPosition(0);
            out.MOuttake1.setPower(0.98);
            out.MOuttake2.setPower(0.98);
            out.TOuttake.setPosition(0.32);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(900);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.32);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            drive.forward();
            sleep(225);
            drive.stop();
            drive.rotateR();
            sleep(390);
            drive.stop();
            in.Collect.setPower(1);
            drive.backward1();
            sleep(2000);
            drive.stop();
            assort.Assortment1.setPosition(0.048);
            assort.Assortment2.setPosition(0.048);
            sleep(300);
            drive.rotateR();
            sleep(300);
            drive.stop();
            sleep(2240);
            assort.Assortment1.setPosition(0.42);
            assort.Assortment2.setPosition(0.42);
            sleep(900);
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            in.Collect.setPower(0);
            drive.stop();
            sleep(300000000);
        }
    }
}