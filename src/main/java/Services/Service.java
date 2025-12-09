package Services;

public abstract class Service {
    protected String name;
    protected String currentBay;
    protected boolean isActive;
    protected int startHour;

    public String getName() {
        return name;
    }

    public String getCurrentBay() {
        return currentBay;
    }

    public boolean isActive() {
        return isActive;
    }
    public Service(String name, String initialBay) {
        this.name = name;
        this.currentBay = initialBay;
        this.isActive = false;
        this.startHour = -1;
    }
    public abstract int getDuration();

    public void deployTo(String bay, int currentHour) {
        this.currentBay = bay;
        this.isActive = true;
        this.startHour = currentHour;
    }

    public void checkAndUpdateStatus(int currentHour) {
        if (isActive && (currentHour - startHour >= getDuration())) {
            isActive = false;
            startHour = -1;
        }
    }

    public String getStatusString() {
        return name + (isActive ? " (Active)" : " (Inactive)");
    }
}
