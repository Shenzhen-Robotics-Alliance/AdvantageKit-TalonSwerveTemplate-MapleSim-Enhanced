package frc.robot;

import frc.robot.util.VirtualSubsystem;

public class RobotVisualizer extends VirtualSubsystem {
    
    private static RobotVisualizer instance;
    
    private RobotVisualizer() {
        super();
    }

    public static RobotVisualizer getInstance() {
        if (instance == null) {
            instance = new RobotVisualizer();
        }
        return instance;
    }

    @Override
    public void periodic() {
        
    }
}
