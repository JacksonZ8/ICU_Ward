package Services;

public class ECGRecorder extends Services.Service {
    public ECGRecorder(String initialBay) {
        super("ECG", initialBay);
    }

    public int getDuration() {
        return 1;
    }
}
