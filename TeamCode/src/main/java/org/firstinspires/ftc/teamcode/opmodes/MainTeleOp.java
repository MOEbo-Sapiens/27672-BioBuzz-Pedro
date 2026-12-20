package org.firstinspires.ftc.teamcode.opmodes;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "27672_BioBuzz_TeleOp", group = "TeleOp")
public class MainTeleOp extends LinearOpMode {
    /* -------------------- SETUP -------------------- */
    private Follower follower;

    DcMotorEx intakeMotor, rampIntakeMotor, flywheelMotor;

    /* -------------------- CONSTANTS -------------------- */
    int shooterVelocity = -100;
    double shooterPower = -0.55;

    long shooterTimeStamp = 0;

    boolean isShooting = false;

    @Override
    public void runOpMode() throws InterruptedException {
        /* -------------------- HARDWARE MAP -------------------- */
        follower = Constants.create(hardwareMap);

        intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
        rampIntakeMotor = hardwareMap.get(DcMotorEx.class, "rampIntakeMotor");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");

        rampIntakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
            /* -------------------- CONSTANT SHOOTER -------------------- */
            flywheelMotor.setPower(shooterPower);

            /* --------------------  */
            follower.manual(
                    -gamepad1.left_stick_y,
                    -gamepad1.left_stick_x,
                    -gamepad1.right_stick_x
            );
            follower.update();
            Pose robotPose = follower.pose();
            telemetry.addData("Velocity", flywheelMotor.getVelocity());
            telemetry.addData("Robot X", robotPose.x());
            telemetry.addData("Robot Y", robotPose.y());
            telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
        }

    }
}