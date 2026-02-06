package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "DEPARTEALBASTRU")
public class AutoDeparteAlbastru extends LinearOpMode {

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
            out.MOuttake1.setPower(0.92);
            out.MOuttake2.setPower(0.92);
            out.TOuttake.setPosition(0.24);
            drive.backward();
            sleep(500);
            drive.stop();
            sleep(300);
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.24);
            out.MOuttake1.setPower(0.92);
            out.MOuttake2.setPower(0.92);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(900);
            assort.Up.setPosition(0.28);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.22);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(900);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.2);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            drive.backward();
            sleep(200);
            drive.rotateL();
            in.Collect.setPower(1);
            sleep(345);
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
            drive.forward();
            sleep(580);
            drive.rotateR();
            sleep(370);
            out.MOuttake1.setPower(0.93);
            out.MOuttake2.setPower(0.93);
            drive.forward();
            out.TOuttake.setPosition(0.24);
            sleep(165);
            drive.strafeR();
            sleep(480);
            in.Collect.setPower(0);
            drive.stop();
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.26);
            out.MOuttake1.setPower(0.93);
            out.MOuttake2.setPower(0.93);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(900);
            assort.Up.setPosition(0.28);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.22);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(900);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.2);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            sleep(300000000);
        }
    }
}