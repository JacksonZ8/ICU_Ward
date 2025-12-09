package Services;

public class DialysisMachine extends Services.Service {
    public DialysisMachine(String initialBay) {
        super("Dialysis", initialBay);
    }

    public int getDuration() {
        return 4;
    }
}
