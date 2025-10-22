package frc.lib;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import org.littletonrobotics.junction.Logger;

/**
 * Generic state manager for enum-based states.
 * 
 * Provides automatic mutual exclusivity, logging, and trigger generation
 * for any enum type.
 * 
 * Example usage:
 * <pre>
 * enum ScoringLevel { NONE, L1, L2, L3, L4 }
 * 
 * EnumState<ScoringLevel> scoringLevel = new EnumState<>("ScoringLevel", ScoringLevel.NONE);
 * 
 * // Create triggers
 * Trigger isL2 = scoringLevel.is(ScoringLevel.L2);
 * Trigger isStaged = scoringLevel.isNot(ScoringLevel.NONE);
 * 
 * // Create commands
 * Command setL2 = scoringLevel.command(ScoringLevel.L2);
 * 
 * // Use in bindings
 * operator.b().onTrue(scoringLevel.command(ScoringLevel.L2));
 * scoringLevel.is(L2).onTrue(elevator.moveToL2Command());
 * </pre>
 * 
 * @param <T> The enum type for this state
 */
public class EnumState<T extends Enum<T>> {
    
    private final String name;
    private T currentState;
    
    /**
     * Create a new EnumState with a default value.
     * 
     * @param name The name for logging (e.g., "ScoringLevel")
     * @param defaultValue The initial state value
     */
    public EnumState(String name, T defaultValue) {
        this.name = name;
        this.currentState = defaultValue;
        logState();
    }
    
    /**
     * Get the current state value.
     * 
     * @return Current state
     */
    public T get() {
        return currentState;
    }
    
    /**
     * Set the state to a new value.
     * This is the internal method - prefer using command() for actual state changes.
     * 
     * @param newState The new state value
     */
    public void set(T newState) {
        if (currentState != newState) {
            T oldState = currentState;
            currentState = newState;
            logState();
            
            Logger.recordOutput(name + "/Transition", 
                oldState.name() + " -> " + newState.name());
        }
    }
    
    /**
     * Log the current state to AdvantageKit.
     */
    private void logState() {
        Logger.recordOutput(name + "/Current", currentState.name());
        Logger.recordOutput(name + "/Ordinal", currentState.ordinal());
    }
    
    /**
     * Create a trigger that activates when the state equals the specified value.
     * 
     * @param value The value to check for
     * @return Trigger that is true when state equals value
     */
    public Trigger is(T value) {
        return new Trigger(() -> currentState == value);
    }
    
    /**
     * Create a trigger that activates when the state does NOT equal the specified value.
     * 
     * @param value The value to check against
     * @return Trigger that is true when state does not equal value
     */
    public Trigger isNot(T value) {
        return new Trigger(() -> currentState != value);
    }
    
    /**
     * Create a trigger that activates when the state is any of the specified values.
     * 
     * @param values The values to check for
     * @return Trigger that is true when state matches any value
     */
    @SafeVarargs
    public final Trigger isAnyOf(T... values) {
        return new Trigger(() -> {
            for (T value : values) {
                if (currentState == value) {
                    return true;
                }
            }
            return false;
        });
    }
    
    /**
     * Create a trigger that activates when the state is none of the specified values.
     * 
     * @param values The values to check against
     * @return Trigger that is true when state matches none of the values
     */
    @SafeVarargs
    public final Trigger isNoneOf(T... values) {
        return new Trigger(() -> {
            for (T value : values) {
                if (currentState == value) {
                    return false;
                }
            }
            return true;
        });
    }
    
    /**
     * Create a command that sets the state to the specified value.
     * 
     * @param value The value to set
     * @return Command that sets the state
     */
    public Command command(T value) {
        return Commands.runOnce(() -> set(value))
            .withName(name + ".set(" + value.name() + ")");
    }
    
    /**
     * Get the name of this state machine.
     * 
     * @return Name used for logging
     */
    public String getName() {
        return name;
    }
    
    @Override
    public String toString() {
        return name + "=" + currentState.name();
    }
}
