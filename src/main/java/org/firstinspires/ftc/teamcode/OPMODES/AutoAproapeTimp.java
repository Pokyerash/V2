package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "APROAPE")
public class AutoAproapeTimp extends LinearOpMode {

    Assortment assort = new Assortment();
    Drivetrain drive = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();

    public void runOpMode(){

        assort.initAssortment(hardwareMap);
        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);

        waitForStart();
        while (opModeIsActive()){
            drive.forward();
            sleep(1000);//1300
            drive.stop();
            out.MOuttake1.setPower(0.8);
            out.MOuttake2.setPower(0.8);
            assort.Assortment1.setPosition(0.14);
            assort.Assortment2.setPosition(0.14);
            sleep(400);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(400);
            assort.Assortment1.setPosition(0.50);
            assort.Assortment2.setPosition(0.50);
            sleep(500);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(400);
            assort.Assortment1.setPosition(0.88);
            assort.Assortment2.setPosition(0.88);
            sleep(400);
            assort.Up.setPosition(0.3);
            sleep(600);
            assort.Up.setPosition(0);
            sleep(400);
            out.MOuttake1.setPower(0);
            out.MOuttake2.setPower(0);
            assort.Assortment1.setPosition(0);
            assort.Assortment2.setPosition(0);
            sleep(2000000000);
            sleep(2000000000);
        }
    }
}