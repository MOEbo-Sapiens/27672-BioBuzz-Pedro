package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "27672 BioBuzz TeleOp", group = "27672 BioBuzz TeleOp")
public class TeleOpMode extends OpMode {
    /* -------------------- SETUP -------------------- */
    private Follower follower;

    DcMotorEx intakeMotor, rampIntakeMotor, flywheelMotor;

    final double flywheelPower = 0.45;
    final double intakePower = 0.8;
    final double outtakePower = -1;
    final double rampIntakePower = 1;


    @Override
    public void init() {
        /* -------------------- HARDWARE MAP -------------------- */
        follower = Constants.create(hardwareMap);

        intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
        rampIntakeMotor = hardwareMap.get(DcMotorEx.class, "rampIntakeMotor");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");

        rampIntakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        flywheelMotor.setDirection(DcMotor.Direction.REVERSE);
    }

    @Override
    public void start() {
        /* -------------------- CONSTANT SHOOTER -------------------- */
        flywheelMotor.setPower(flywheelPower);
    }

    @Override
    public void loop() {
        /* -------------------- ROBOT CONTROLS -------------------- */
        double forward = -gamepad1.left_stick_y;
        double lateral = -gamepad1.left_stick_x;
        double turn = -gamepad1.right_stick_x;

        follower.manual(forward, lateral, turn);
        follower.update();

        /* -------------------- ROBOT TRACKING -------------------- */
        Pose robotPose = follower.pose();

        telemetry.addData("Velocity", flywheelMotor.getVelocity());
        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));

        /* -------------------- INTAKE/RAMP -------------------- */
        double currentIntakePower = 0.0;
        double currentRampIntakePower = 0.0;

        if (gamepad1.right_trigger_pressed) {
            currentIntakePower = intakePower;
            currentRampIntakePower = 0;

        } else if (gamepad1.left_trigger_pressed) {
            currentIntakePower = outtakePower;
            currentRampIntakePower = -rampIntakePower;
        }

        if (gamepad1.right_bumper) {
            currentRampIntakePower = rampIntakePower;
        }

        intakeMotor.setPower(currentIntakePower);
        rampIntakeMotor.setPower(currentRampIntakePower);

        /* -------------------- FORCE QUIT/RESTART FLYWHEEL -------------------- */
        if (gamepad1.a) {
            flywheelMotor.setPower(0);

        } else if (gamepad1.b) {
            flywheelMotor.setPower(flywheelPower);
        }
    }
}