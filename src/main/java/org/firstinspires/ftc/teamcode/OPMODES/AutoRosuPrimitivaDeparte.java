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


    @Override
    public void runOpMode() throws InterruptedException {

        assort.initAssortmentA(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttakeAR(hardwareMap);
        drivetrain.initDrivetrain(hardwareMap);
        Pose2d initialPose = new Pose2d(10.12, -64, Math.toRadians(90));
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);

        TrajectoryActionBuilder pos3_1 = drive.actionBuilder(initialPose)
                .lineToYConstantHeading(-44);
        Pose2d endPos3_1 = new Pose2d(10.12, -43, Math.toRadians(90));

        TrajectoryActionBuilder pos3_2 = drive.actionBuilder(endPos3_1)
                .turnTo(Math.toRadians(0));
        Pose2d endPos3_2 = new Pose2d(10.12, -43, Math.toRadians(0));

        TrajectoryActionBuilder pos3_3 = drive.actionBuilder(endPos3_2)
                .lineToXConstantHeading(62);
        Pose2d endPos3_3 = new Pose2d(62, -44, Math.toRadians(0));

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
                .lineToXConstantHeading(35);
        Pose2d endPos3_5 = new Pose2d(35, -20, Math.toRadians(0));

        TrajectoryActionBuilder pos3_6 = drive.actionBuilder(endPos3_5)
                .lineToXConstantHeading(45);
        Pose2d endPos3_6 = new Pose2d(45, -20, Math.toRadians(0));

        TrajectoryActionBuilder pos3_7 = drive.actionBuilder(endPos3_6)
                .lineToXConstantHeading(60);
        Pose2d endPos3_7 = new Pose2d(60, -20, Math.toRadians(0));

        TrajectoryActionBuilder pos3_9 = drive.actionBuilder(endPos3_7)
                        .lineToXConstantHeading(10.12)
                                .waitSeconds(0.3)
                                        .turnTo(Math.toRadians(90))
                                                .waitSeconds(0.1)
                                                        .lineToYConstantHeading(-44);





        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {

                Action trajectory1 = pos3_1.build();
                Action trajectory2 = pos3_2.build();
                Action trajectory3 = pos3_3.build();
                Action trajectory3_2 = pos3_3_2.build();
                Action trajectory4 = pos3_4.build();
                Action trajectory5 = pos3_5.build();
                Action trajectory6 = pos3_6.build();
                Action trajectory7 = pos3_7.build();
                Action trajectory9 = pos3_9.build();

                Actions.runBlocking(
                        new ParallelAction(
                                trajectory1,
                                out.StartOuttakeF0()
                        )
                );

                Actions.runBlocking(
                        new SequentialAction(
                                assort.Shoot1(),
                                new SleepAction(0.4),
                                assort.RiseUp(),
                                new SleepAction(0.2),
                                out.StartOuttakeF(),
                                assort.GoDown(),
                                new SleepAction(0.2),
                                assort.Shoot2(),
                                new SleepAction(0.5),
                                assort.RiseUp(),
                                new SleepAction(0.2),
                                assort.GoDown(),
                                out.StartOuttakeF1(),
                                new SleepAction(0.2),
                                assort.Shoot3(),
                                new SleepAction(0.5),
                                assort.RiseUp(),
                                new SleepAction(0.2),
                                assort.GoDown(),
                                new SleepAction(0.4),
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
                                new SleepAction(0.2),
                                assort.Collect2(),
                                trajectory3_2,
                                new SleepAction(0.2),
                                in.StopIntake(),
                                out.ARed(),
                                trajectory4,
                                out.StartOuttakeF1(),
                                new SleepAction(0.3),
                                assort.Shoot1(),
                                new SleepAction(0.5),
                                assort.RiseUp(),
                                new SleepAction(0.3),
                                assort.GoDown(),
                                new SleepAction(0.2),
                                assort.Shoot3(),
                                new SleepAction(0.5),
                                assort.RiseUp(),
                                new SleepAction(0.3),
                                assort.GoDown(),
                                out.StopOuttake(),
                                in.StartIntake(),
                                new SleepAction(0.5)
                        )
                );

            Actions.runBlocking(
                    new ParallelAction(
                            trajectory5,
                            assort.Collect3()
                    )
            );

            Actions.runBlocking(
                    new ParallelAction(
                            trajectory6,
                            assort.Collect2()
                    )
            );

            Actions.runBlocking(
                    new ParallelAction(
                            trajectory7,
                            assort.Collect1(),
                            new SleepAction(0.2),
                            in.StopIntake()
                    )
            );

            Actions.runBlocking(
                    new ParallelAction(
                            trajectory9,
                            assort.Shoot3(),
                            out.ARed1(),
                            out.StartOuttakeF()
                            )
            );

            Actions.runBlocking(
                    new SequentialAction(
                            new SleepAction(0.1),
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
                            assort.Shoot1(),
                            new SleepAction(0.5),
                            assort.RiseUp(),
                            new SleepAction(0.2),
                            assort.GoDown(),
                            new SleepAction(0.3),
                            out.StopOuttake()
                    )
            );



            sleep(300000000);



        }





    }






}