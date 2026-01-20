package model;

public class Task extends AbstractTask {

    protected String status;

    public static final String NOT_STARTED = "Not Started";
    public static final String ONGOING = "Ongoing";
    public static final String DONE = "Completed";

    public Task(int taskId, String taskName, String taskDescription, String status) {
        super(taskId, taskName, taskDescription);
        setStatus(status);
    }

    @Override
    public String getStatus() {
        return status;
    }

    @Override
    public void setStatus(String status) {
        if (status.equals(NOT_STARTED) ||
            status.equals(ONGOING) ||
            status.equals(DONE)) {
            this.status = status;
        } else {
            this.status = NOT_STARTED;
        }
    }
}

