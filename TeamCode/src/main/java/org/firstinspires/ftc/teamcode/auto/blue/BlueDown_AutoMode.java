package org.firstinspires.ftc.teamcode.auto.blue;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.auto.paths.BlueAutoPaths;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "27672 BioBuzz Auto (Blue Team, Basket Down)", group = "27672 BioBuzz Auto")
public class BlueDown_AutoMode extends LinearOpMode {
    /* -------------------- SETUP -------------------- */
    private Follower follower;
    private BlueAutoPaths paths;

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
                follow(follower, paths.shootPreloads_blueDown()),
                rampIntakeOn,
                shooterOn,
                pause,
                rampIntakeOff,
                shooterOff,
                follow(follower, paths.collectGardenBalls()),
                intakeOn,
                pause,
                intakeOff,
                follow(follower, paths.moveToRotate()),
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
        paths = new BlueAutoPaths();
        follower.setPose(paths.getStartPose_blueDown());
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