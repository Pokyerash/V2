package org.firstinspires.ftc.teamcode.Tests;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class sasiu extends LinearOpMode {

    public DcMotor LeftFront;
    public DcMotor LeftBack;
    public DcMotor RightFront;
    public DcMotor RightBack;

    public void runOpMode(){


        LeftFront = hardwareMap.get(DcMotorEx.class, "LF");
        LeftBack = hardwareMap.get(DcMotorEx.class, "LB");
        RightBack = hardwareMap.get(DcMotorEx.class, "RB");
        RightFront = hardwareMap.get(DcMotorEx.class, "RF");

        LeftFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        LeftBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        RightBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        RightFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        LeftFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        LeftBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        RightBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        RightFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        LeftBack.setDirection(DcMotorSimple.Direction.REVERSE);
        LeftFront.setDirection(DcMotorSimple.Direction.REVERSE);



        waitForStart();
        while (opModeIsActive()) {


          double  forward = gamepad1.right_stick_y;
          double  rotate = gamepad1.right_stick_x;
          double  strafe = gamepad1.left_stick_x;

            LeftBack.setPower(-forward + strafe + rotate);
            RightBack.setPower(-forward + strafe - rotate);
            RightFront.setPower(-forward - strafe - rotate);
            LeftFront.setPower(-forward - strafe + rotate);





        }
















    }





}
