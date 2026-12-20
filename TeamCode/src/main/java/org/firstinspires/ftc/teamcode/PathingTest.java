package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "Pathing Test", group = "Autonomous")
public class PathingTest extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(132.7027, 9.171, 90);
    private final Pose gotoShootingSpot = poseFactory.of(82.3483, 9.8469, 90);
    private final Pose gotoShootingSpotControl1 = poseFactory.of(105.3838, 45.9942, 0);
    private final Pose parkStart = poseFactory.of(82.3483, 9.8469, 90);
    private final Pose park = poseFactory.of(133.8906, 37.5418, 90);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, gotoShootingSpot()),
                follow(follower, park())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path gotoShootingSpot() {
        return Paths.curve(start, gotoShootingSpotControl1, gotoShootingSpot).linear(start, gotoShootingSpot);
    }

    public Path park() {
        return Paths.line(parkStart, park).linear(parkStart, park);
    }
}
