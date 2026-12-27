package org.firstinspires.ftc.teamcode.auto.paths;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class BlueAutoPaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose blueUpStart = poseFactory.of(82.5, 132, 90);
    private final Pose blueDownStart = poseFactory.of(133, 8, 90);

    private final Pose shootPreloads = poseFactory.of(82.5, 130, 90);
    private final Pose shootPreloadsControl1 = poseFactory.of(135, 65, 0);

    private final Pose collectGardenBallsStart = poseFactory.of(82.5, 130, 0);
    private final Pose collectGardenBalls = poseFactory.of(133, 133, 0);

    private final Pose moveToRotateStart = poseFactory.of(133, 133, 0);
    private final Pose moveToRotate = poseFactory.of(128, 130, 0);

    private final Pose shootGardenBallsStart = poseFactory.of(128, 130, 90);
    private final Pose shootGardenBalls = poseFactory.of(82.5, 130, 90);

    private final Pose parkStart = poseFactory.of(82.5, 130, 90);
    private final Pose park = poseFactory.of(135.4, 25, 90);
    private final Pose parkControl1 = poseFactory.of(135, 65, 0);

    public Path shootPreloads_blueUp() {
        return Paths.line(blueUpStart, shootPreloads).linear(blueUpStart, shootPreloads);
    }

    public Path shootPreloads_blueDown() {
        return Paths.curve(blueDownStart, shootPreloadsControl1, shootPreloads).linear(blueDownStart, shootPreloads);
    }

    public Path collectGardenBalls() {
        return Paths.line(collectGardenBallsStart, collectGardenBalls).linear(collectGardenBallsStart, collectGardenBalls);
    }

    public Path moveToRotate() {
        return Paths.line(moveToRotateStart, moveToRotate).linear(moveToRotateStart, moveToRotate);
    }

    public Path shootGardenBalls() {
        return Paths.line(shootGardenBallsStart, shootGardenBalls).linear(shootGardenBallsStart, shootGardenBalls);
    }

    public Path park() {
        return Paths.curve(parkStart, parkControl1, park).linear(parkStart, park);
    }

    public Pose getStartPose_blueUp() {
        return blueUpStart;
    }
    public Pose getStartPose_blueDown() {
        return blueDownStart;
    }

}
