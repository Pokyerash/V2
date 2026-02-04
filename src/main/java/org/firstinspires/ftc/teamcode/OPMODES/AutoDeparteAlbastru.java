package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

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
            out.TOuttake.setPosition(0.8);
            out.MOuttake1.setPower(0.956);
            out.MOuttake2.setPower(0.956);
            drive.strafeR();
            sleep(10);
            drive.stop();
            sleep(200);
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.86);
            out.MOuttake1.setPower(0.954);
            out.MOuttake2.setPower(0.954);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.TOuttake.setPosition(0.82);
            out.MOuttake1.setPower(0.952);
            out.MOuttake2.setPower(0.952);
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
           /* drive.strafeL();
            sleep(700);
            drive.stop();
            */
            drive.backward();
            sleep(580);
            drive.rotateL();
            in.Collect.setPower(1);
            sleep(408);
            drive.backward2();
            assort.Assortment1.setPosition(0.048);
            assort.Assortment2.setPosition(0.048);
            sleep(2100);
            assort.Assortment1.setPosition(0.42);
            assort.Assortment2.setPosition(0.42);
            sleep(668);//519
            assort.Assortment1.setPosition(0.79);
            assort.Assortment2.setPosition(0.79);
            sleep(1223); //823
            drive.forward();
            in.Collect.setPower(0);
            sleep(660);
            drive.rotateR();
            sleep(408);
            drive.forward();
            sleep(498);
            /*out.TOuttake.setPosition(1);
            out.MOuttake1.setPower(0.961);
            out.MOuttake2.setPower(0.961);
            drive.strafeR();
            sleep(10);
            drive.stop();
            sleep(200);
            assort.Assortment1.setPosition(0.12);
            assort.Assortment2.setPosition(0.12);
            sleep(600);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.MOuttake1.setPower(0.959);
            out.MOuttake2.setPower(0.959);
            sleep(300);
            assort.Assortment1.setPosition(0.5);
            assort.Assortment2.setPosition(0.5);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            out.MOuttake1.setPower(0.957);
            out.MOuttake2.setPower(0.957);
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

             */
            drive.strafeL();
            sleep(700);
            drive.stop();
            sleep(300000000);
        }
    }
}