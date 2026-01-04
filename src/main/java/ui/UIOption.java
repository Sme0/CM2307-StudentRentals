package ui;

public class UIOption {

    private final String label;
    private final Runnable action;

    public UIOption(String label, Runnable action) {
        this.label = label;
        this.action = action;
    }

    public String getLabel() {
        return label;
    }

    public void execute() {
        action.run();
    }

}
