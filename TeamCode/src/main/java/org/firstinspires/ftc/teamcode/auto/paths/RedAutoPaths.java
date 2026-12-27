package org.firstinspires.ftc.teamcode.auto.paths;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class RedAutoPaths {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose redUpStart = poseFactory.of(58.5, 10, 270);
    private final Pose redDownStart = poseFactory.of(9, 133, 270);

    private final Pose shootPreloads = poseFactory.of(58.5, 12, 270);
    private final Pose shootPreloadsControl1 = poseFactory.of(10, 65, 0);

    private final Pose collectGardenBallsStart = poseFactory.of(58.5, 12, 180);
    private final Pose collectGardenBalls = poseFactory.of(9, 9, 180);

    private final Pose moveToRotateStart = poseFactory.of(9, 9, 180);
    private final Pose moveToRotate = poseFactory.of(14, 12, 180);

    private final Pose shootGardenBallsStart = poseFactory.of(14, 12, 270);
    private final Pose shootGardenBalls = poseFactory.of(58.5, 12, 270);

    private final Pose parkStart = poseFactory.of(58.5, 12, 270);
    private final Pose park = poseFactory.of(10, 115, 270);
    private final Pose parkControl1 = poseFactory.of(10, 65, 0);

    public Path shootPreloads_redUp() {
        return Paths.line(redUpStart, shootPreloads).linear(redUpStart, shootPreloads);
    }

    public Path shootPreloads_redDown() {
        return Paths.curve(redDownStart, shootPreloadsControl1, shootPreloads).linear(redDownStart, shootPreloads);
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

    public Pose getStartPose_redUp() {
        return redUpStart;
    }
    public Pose getStartPose_redDown() {
        return redDownStart;
    }
}
