package Services;

public class Masseur extends Services.Service {
    public Masseur(String initialBay) {
        super("Massage", initialBay);
    }

    public int getDuration() {
        return 2;
    }
}
