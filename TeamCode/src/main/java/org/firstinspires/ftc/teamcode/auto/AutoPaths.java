package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(132.7027, 9.171, 270);
    private final Pose shootPreloads = poseFactory.of(82.5, 10, 270);
    private final Pose shootPreloadsControl1 = poseFactory.of(105, 45, 0);
    private final Pose collectGardenBallsStart = poseFactory.of(82.5, 10, 90);
    private final Pose collectGardenBalls = poseFactory.of(135, 133, 90);
    private final Pose collectGardenBallsControl1 = poseFactory.of(114, 35, 0);
    private final Pose shootGardenBallsStart = poseFactory.of(135, 133, 270);
    private final Pose shootGardenBalls = poseFactory.of(82.5, 10, 270);
    private final Pose shootGardenBallsControl1 = poseFactory.of(114, 35, 0);
    private final Pose parkStart = poseFactory.of(82.5, 10, 270);
    private final Pose park = poseFactory.of(135.4, 25, 270);
    private final Pose parkControl1 = poseFactory.of(105, 25, 0);

    public Path shootPreloads() {
        return Paths.curve(start, shootPreloadsControl1, shootPreloads).linear(start, shootPreloads);
    }

    public Path collectGardenBalls() {
        return Paths.curve(collectGardenBallsStart, collectGardenBallsControl1, collectGardenBalls).linear(collectGardenBallsStart, collectGardenBalls);
    }

    public Path shootGardenBalls() {
        return Paths.curve(shootGardenBallsStart, shootGardenBallsControl1, shootGardenBalls).linear(shootGardenBallsStart, shootGardenBalls);
    }

    public Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
    }

    public Pose startPose() {
        return start;
    }
}
