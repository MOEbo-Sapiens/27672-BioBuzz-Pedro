package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "27672_BioBuzz_Auto", group = "Autonomous")
public class PathingTest extends LinearOpMode {
    private Follower follower;
    private AutoPaths paths;

    DcMotorEx intakeMotor, rampIntakeMotor, flywheelMotor;

    double flywheelPower = -0.55;
    double intakePower = 1;
    double rampIntakePower = 1;

    private Command shooterOn = instant(() -> flywheelMotor.setPower(flywheelPower));
    private Command shooterOff = instant(() -> flywheelMotor.setPower(0));

    private Command intakeOn = instant(() -> intakeMotor.setPower(intakePower));
    private Command intakeOff = instant(() -> intakeMotor.setPower(0));

    private Command rampIntakeOn = instant(() -> rampIntakeMotor.setPower(rampIntakePower));
    private Command rampIntakeOff = instant(() -> rampIntakeMotor.setPower(0));

    private Command autoRoutine() {
        return sequential(
                follow(follower, paths.shooting()),
                rampIntakeOn,
                shooterOn,
                waitMs(2000),
                rampIntakeOff,
                shooterOff,
                follow(follower, paths.parking())
        );
    }

    @Override
    public void runOpMode() {
        /* -------------------- SETUP -------------------- */
        Scheduler.reset();

        intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
        rampIntakeMotor = hardwareMap.get(DcMotorEx.class, "rampIntakeMotor");
        flywheelMotor = hardwareMap.get(DcMotorEx.class, "flywheelMotor");

        rampIntakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        flywheelMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        follower = Constants.create(hardwareMap);
        paths = new AutoPaths();
        follower.setPose(paths.startPose());
        follower.update();

        telemetry.addLine("Ready");
        telemetry.update();

        waitForStart();

        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("Robot X", follower.pose().x());
            telemetry.addData("Robot Y", follower.pose().y());
            telemetry.update();
        }
    }
}