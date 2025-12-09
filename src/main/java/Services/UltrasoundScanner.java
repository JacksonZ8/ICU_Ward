package Services;

public class UltrasoundScanner extends Services.Service {
    public UltrasoundScanner(String initialBay) {
        super("Ultrasound", initialBay);
    }

    public int getDuration() {
        return 3;
    }
}
