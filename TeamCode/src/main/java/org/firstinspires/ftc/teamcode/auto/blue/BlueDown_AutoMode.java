package org.firstinspires.ftc.teamcode.auto.blue;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.auto.BaseAutoMode;
import org.firstinspires.ftc.teamcode.auto.paths.BlueAutoPaths;

@Autonomous(name = "27672 BioBuzz Auto (Blue Team, Basket Down)", group = "27672 BioBuzz Auto")
public class BlueDown_AutoMode extends BaseAutoMode {
    private BlueAutoPaths paths;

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
        /* -------------------- INITIALIZATION -------------------- */
        paths = new BlueAutoPaths();
        init_auto(paths.getStartPose_blueDown());

        waitForStart();

        schedule(autoRoutine());

        while (opModeIsActive()) {
            /* -------------------- PERFORM AUTONOMOUS SEQUENCE -------------------- */
            updateAuto();
        }
    }
}