package org.firstinspires.ftc.teamcode.OPMODES;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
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
@Autonomous (name = "DEPARTEROSU1")
public class AUTODEPARTEROSU1 extends LinearOpMode {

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
        lime = hardwareMap.get(Limelight3A.class, "limelight");
        FtcDashboard.getInstance().startCameraStream(lime, 0);
        int detectionCase = 3;
        lime.pipelineSwitch(1);
        lime.start();

        while (!isStarted() && !isStopRequested()) {
            LLResult result = lime.getLatestResult();
            if (result != null && result.isValid()) {
                List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults();
                for (LLResultTypes.FiducialResult fiducial : fiducials) {
                    int id = fiducial.getFiducialId();
                    if (id == 21) detectionCase = 1;
                    else if (id == 22) detectionCase = 2;
                    else if (id == 23) detectionCase = 3;
                }
            }
            telemetry.addData("Caz Detectat", detectionCase);
            telemetry.update();
        }

            Motif motif = Motif.MOTIF_3;
            if (detectionCase == 2) {motif = Motif.MOTIF_2;}
            if (detectionCase == 1) {motif = Motif.MOTIF_1;}

            TrajectoryActionBuilder pos3_1 = drive.actionBuilder(initialPose)
                    .lineToY(-44.8)
                    .afterTime(0.5, tempMarker);

            waitForStart();
            while (opModeIsActive() && !isStopRequested()) {

                switch (motif) { case MOTIF_3:

                    Action trajectory1 = pos3_1.build();

                    Actions.runBlocking(
                            new SequentialAction(
                                    trajectory1,


                                    assort.Shoot1(),
                                    assort.RiseUp()

                            )
                    );

                    break;




                }




            }





    }






}