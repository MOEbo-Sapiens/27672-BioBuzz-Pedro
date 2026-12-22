package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(132.7027, 9.171, 90);
    private final Pose shooting = poseFactory.of(82.5, 10, 90);
    private final Pose shootingControl1 = poseFactory.of(105, 45, 0);
    private final Pose parkingStart = poseFactory.of(82.5, 10, 90);
    private final Pose parking = poseFactory.of(133, 35, 90);

    public Path shooting() {
        return Paths.curve(start, shootingControl1, shooting).linear(start, shooting);
    }

    public Path parking() {
        return Paths.line(parkingStart, parking).linear(parkingStart, parking);
    }

    public Pose startPose() {
        return start;
    }
}
