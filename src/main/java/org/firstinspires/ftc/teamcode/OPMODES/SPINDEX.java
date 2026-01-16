package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@TeleOp
public class SPINDEX extends LinearOpMode {

    Drivetrain drivetrain = new Drivetrain();
    Intake intake = new Intake();
    Outtake outtake = new Outtake();
    Assortment assortment = new Assortment();

    public void runOpMode() {

        drivetrain.initDrivetrain(hardwareMap);
        intake.initIntake(hardwareMap);
        outtake.initOuttake(hardwareMap);
        assortment.initAssortment(hardwareMap);


        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {

            if(gamepad2.dpad_left){
               assortment.Assortment1.setPosition(0);
               assortment.Assortment2.setPosition(0);
            }

            if(gamepad2.dpad_down){
                assortment.Assortment1.setPosition(0.467);
                assortment.Assortment2.setPosition(0.467);
            }

            if(gamepad2.dpad_right){
                assortment.Assortment1.setPosition(0.917);
                assortment.Assortment2.setPosition(0.917);
            }



        }

    }
}