package org.firstinspires.ftc.teamcode.OPMODES;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;
import org.firstinspires.ftc.teamcode.MecanumDrive;

import java.util.List;

@Config
@Autonomous (name = "DEPARTEROSUPRIMITIV")
public class AutoRosuPrimitivaDeparte extends LinearOpMode {

    Assortment assort = new Assortment();
    Drivetrain drivetrain = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();
    public Limelight3A lime;

    public enum Motif { MOTIF_1,
        MOTIF_2,
        MOTIF_3
    };

    @Override
    public void runOpMode() throws InterruptedException {

        assort.initAssortmentA(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);
        drivetrain.initDrivetrain(hardwareMap);
        Pose2d initialPose = new Pose2d(10.12, -64, Math.toRadians(90));
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        TrajectoryActionBuilder pos3_1 = drive.actionBuilder(initialPose)
                .lineToYConstantHeading(-44);
        Pose2d endPos3_1 = new Pose2d(10.12, -44, Math.toRadians(90));

        TrajectoryActionBuilder pos3_2 = drive.actionBuilder(endPos3_1)
                .turnTo(Math.toRadians(0));
        Pose2d endPos3_2 = new Pose2d(10.12, -44, Math.toRadians(0));

        TrajectoryActionBuilder pos3_3 = drive.actionBuilder(endPos3_2)
                .lineToXConstantHeading(62);
        Pose2d endPos3_3 = new Pose2d(62, -44, Math.toRadians(0));

        TrajectoryActionBuilder pos3_3_1 = drive.actionBuilder(endPos3_3)
                        .lineToXConstantHeading(58);
        Pose2d endPos3_3_1 = new Pose2d(58, -44, Math.toRadians(0));

        TrajectoryActionBuilder pos3_3_2 = drive.actionBuilder(endPos3_3)
                .lineToXConstantHeading(64);
        Pose2d endPos3_3_2 = new Pose2d(64, -44, Math.toRadians(0));

        TrajectoryActionBuilder pos3_4 = drive.actionBuilder(endPos3_3_2)
                        .lineToXConstantHeading(10.12)
                                .waitSeconds(0.4)
                                        .turnTo(Math.toRadians(90))
                                                .waitSeconds(0.4);
        Pose2d endPos3_4 = new Pose2d(10.12, -44, Math.toRadians(90));

        TrajectoryActionBuilder pos3_5 = drive.actionBuilder(endPos3_4)
                        .lineToYConstantHeading(-20)
                .waitSeconds(0.1)
                .turnTo(Math.toRadians(0))
                .afterTime(0.4, in.StartIntake())
                .lineToXConstantHeading(60)
                .afterTime(0.5, assort.Collect1())
                //.afterTime(0.8, assort.Collect2())
                //.afterTime(0.9, assort.Collect3())
        ;






        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {

                Action trajectory1 = pos3_1.build();
                Action trajectory2 = pos3_2.build();
                Action trajectory3 = pos3_3.build();
                Action trajectory3_1 = pos3_3_1.build();
                Action trajectory3_2 = pos3_3_2.build();
                Action trajectory4 = pos3_4.build();
                Action trajectory5 = pos3_5.build();

                Actions.runBlocking(
                        new ParallelAction(
                                trajectory1,
                                out.StartOuttakeF(),
                                out.ARed1()
                        )
                );

                Actions.runBlocking(
                        new SequentialAction(
                                assort.Shoot1(),
                                new SleepAction(0.5),
                                assort.RiseUp(),
                                new SleepAction(0.2),
                                assort.GoDown(),
                                new SleepAction(0.2),
                                assort.Shoot2(),
                                new SleepAction(0.5),
                                assort.RiseUp(),
                                new SleepAction(0.2),
                                assort.GoDown(),
                                new SleepAction(0.2),
                                assort.Shoot3(),
                                new SleepAction(0.5),
                                assort.RiseUp(),
                                new SleepAction(0.2),
                                assort.GoDown(),
                                out.StopOuttake(),
                                trajectory2
                        )
                );

                Actions.runBlocking(
                        new ParallelAction(
                                trajectory3,
                                assort.Collect1(),
                                in.StartIntake()
                        )

                );

                Actions.runBlocking(
                        new SequentialAction(
                                trajectory3_1,
                                new SleepAction(0.2),
                                assort.Collect2(),
                                trajectory3_2,
                                new SleepAction(0.2),
                                trajectory4,
                                new SleepAction(0.5),
                                new SleepAction(0.3),
                                assort.Shoot1(),
                                new SleepAction(0.9),
                                assort.RiseUp(),
                                new SleepAction(0.3),
                                assort.GoDown(),
                                new SleepAction(0.2),
                                assort.Shoot3(),
                                new SleepAction(0.9),
                                assort.RiseUp(),
                                new SleepAction(0.3),
                                assort.GoDown(),
                                new SleepAction(0.4),
                                trajectory5
                        )
                );




            sleep(300000000);



        }





    }






}