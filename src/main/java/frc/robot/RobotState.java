package frc.robot;

import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.lib.EnumState;

public class RobotState {
    public enum MatchState {
        DISABLED,
        AUTONOMOUS,
        TELEOP,
        TEST,
        ENDGAME
    }

    public static final EnumState<MatchState> matchState = new EnumState<>("MatchState", MatchState.DISABLED);
    public static final Trigger isAutonomous = matchState.is(MatchState.AUTONOMOUS);
    public static final Trigger isTeleop = matchState.is(MatchState.TELEOP);
    public static final Trigger isTest = matchState.is(MatchState.TEST);
    public static final Trigger isEndgame = matchState.is(MatchState.ENDGAME);
    public static final Trigger isDisabled = matchState.is(MatchState.DISABLED);
    public static final Trigger isEnabled = matchState.isNot(MatchState.DISABLED);
}
