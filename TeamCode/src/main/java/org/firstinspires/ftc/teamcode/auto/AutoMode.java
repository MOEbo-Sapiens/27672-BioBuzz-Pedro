package org.firstinspires.ftc.teamcode.auto;

import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.auto.AutoPaths;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "27672 BioBuzz Auto", group = "Autonomous")
public class AutoMode extends LinearOpMode {
    /* -------------------- SETUP -------------------- */
    private Follower follower;
    private AutoPaths paths;

    DcMotorEx intakeMotor, rampIntakeMotor, flywheelMotor;

    final double flywheelPower = 0.55;
    final double intakePower = 0.65;
    final double rampIntakePower = 1;

    /* -------------------- AUTONOMOUS COMMANDS -------------------- */
    private final Command shooterOn = instant(() -> flywheelMotor.setPower(flywheelPower));
    private final Command shooterOff = instant(() -> flywheelMotor.setPower(0));

    private final Command intakeOn = instant(() -> intakeMotor.setPower(intakePower));
    private final Command intakeOff = instant(() -> intakeMotor.setPower(0));

    private final Command rampIntakeOn = instant(() -> rampIntakeMotor.setPower(rampIntakePower));
    private final Command rampIntakeOff = instant(() -> rampIntakeMotor.setPower(0));

    private final Command pause = instant(() -> waitMs(2000));

    /* -------------------- AUTONOMOUS SEQUENCE -------------------- */
    private Command autoRoutine() {
        return sequential(
                follow(follower, paths.shootPreloads()),
                rampIntakeOn,
                shooterOn,
                pause,
                rampIntakeOff,
                shooterOff,
                follow(follower, paths.collectGardenBalls()),
                intakeOn,
                pause,
                intakeOff,
                follow(follower, paths.shootGardenBalls()),
                rampIntakeOn,
                shooterOn,
                pause,
                rampIntakeOff,
                shooterOff,
                follow(follower, paths.park())
        );
    }

    @Override
    public void runOpMode() {
        /* -------------------- HARDWARE MAP -------------------- */
        Scheduler.reset();

        intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
        rampIntakeMotor = hardwareMap.get(DcMotorEx.class, "rampIntakeMotor");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");

        rampIntakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        flywheelMotor.setDirection(DcMotor.Direction.REVERSE);

        follower = Constants.create(hardwareMap);

        /* -------------------- INITIALIZATION -------------------- */
        paths = new AutoPaths();
        follower.setPose(paths.startPose());
        follower.update();

        telemetry.addLine("Ready");
        telemetry.update();

        waitForStart();

        schedule(autoRoutine());

        while (opModeIsActive()) {
            /* -------------------- PERFORM AUTONOMOUS SEQUENCE -------------------- */
            follower.update();
            Scheduler.execute();

            telemetry.addData("Robot X", follower.pose().x());
            telemetry.addData("Robot Y", follower.pose().y());
            telemetry.update();
        }
    }
}