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
            out.MOuttake1.setPower(0.98);
            out.MOuttake2.setPower(0.98);
            out.TOuttake.setPosition(0.8);
            drive.backward();
            sleep(425);
            drive.strafeL();
            sleep(140);
            drive.rotateL();
            sleep(20);
            drive.stop();
            sleep(400);
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.8);
            out.MOuttake1.setPower(0.98);
            out.MOuttake2.setPower(0.98);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(900);
            assort.Up.setPosition(0.28);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.8);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(1200);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.78);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            drive.backward();
            sleep(200);
            drive.rotateL();
            in.Collect.setPower(1);
            sleep(380);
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
            out.MOuttake1.setPower(0.99);
            out.MOuttake2.setPower(0.99);
            drive.forward();
            out.TOuttake.setPosition(0.85);
            sleep(165);
            drive.strafeR();
            sleep(476);
            in.Collect.setPower(0);
            drive.rotateL();
            sleep(45);
            drive.stop();
            sleep(200);
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.85);
            out.MOuttake1.setPower(0.98);
            out.MOuttake2.setPower(0.98);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(900);
            assort.Up.setPosition(0.28);
            sleep(600);
            assort.Up.setPosition(0);
            out.MOuttake1.setPower(0.99);
            out.MOuttake2.setPower(0.99);
            out.TOuttake.setPosition(0.85);
            sleep(300);
            assort.Assortment1.setPosition(0.85);
            assort.Assortment2.setPosition(0.85);
            sleep(900);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.85);
            sleep(300);
            out.MOuttake2.setPower(0);
            out.MOuttake1.setPower(0);
            sleep(100);
            drive.backward();
            sleep(400);
            drive.stop();
            sleep(300000000);
        }
    }
}