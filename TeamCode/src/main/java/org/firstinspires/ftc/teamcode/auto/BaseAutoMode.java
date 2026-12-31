package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedro.Constants;

abstract public class BaseAutoMode extends LinearOpMode {
    /* -------------------- SETUP -------------------- */
    protected Follower follower;

    DcMotorEx intakeMotor, rampIntakeMotor, flywheelMotor;

    final double flywheelPower = 0.45;
    final double intakePower = 0.8;
    final double rampIntakePower = 1;

    /* -------------------- AUTONOMOUS COMMANDS -------------------- */
    protected final Command shooterOn = instant(() -> flywheelMotor.setPower(flywheelPower));
    protected final Command shooterOff = instant(() -> flywheelMotor.setPower(0));

    protected final Command intakeOn = instant(() -> intakeMotor.setPower(intakePower));
    protected final Command intakeOff = instant(() -> intakeMotor.setPower(0));

    protected final Command rampIntakeOn = instant(() -> rampIntakeMotor.setPower(rampIntakePower));
    protected final Command rampIntakeOff = instant(() -> rampIntakeMotor.setPower(0));

    protected final Command pause = instant(() -> waitMs(2000));

    public void init_auto(Pose startPose) {
        /* -------------------- HARDWARE MAP -------------------- */
        Scheduler.reset();

        intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
        rampIntakeMotor = hardwareMap.get(DcMotorEx.class, "rampIntakeMotor");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");

        rampIntakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        flywheelMotor.setDirection(DcMotor.Direction.REVERSE);

        follower = Constants.create(hardwareMap);

        /* -------------------- Set Starting Pose -------------------- */
        follower.setPose(startPose);
        follower.update();

        telemetry.addLine("Ready");
        telemetry.update();
    }

    public void updateAuto() {
        follower.update();
        Scheduler.execute();

        telemetry.addData("Robot X", follower.pose().x());
        telemetry.addData("Robot Y", follower.pose().y());
        telemetry.update();
    }
}
