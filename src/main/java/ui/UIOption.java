package ui;

/**
 * Represents an option in a UI menu
 */
public class UIOption {

    private final String label;
    private final Runnable action;

    /**
     * Constructs a UIOption with the specified label and action
     *
     * @param label the label describing the option
     * @param action the {@link Runnable} to execute when the option is selected
     */
    public UIOption(String label, Runnable action) {
        this.label = label;
        this.action = action;
    }

    /**
     * Returns the label of this option.
     *
     * @return the option label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Executes the {@link Runnable} associated with this option.
     */
    public void execute() {
        action.run();
    }

}
