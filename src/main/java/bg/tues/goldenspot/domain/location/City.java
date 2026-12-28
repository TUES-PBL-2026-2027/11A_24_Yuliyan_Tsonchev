package bg.tues.goldenspot.domain.location;

public enum City {
    SOFIA(42.70, 23.32),
    PLOVDIV(42.15, 24.75),
    VARNA(43.21, 27.91),
    BURGAS(42.50, 27.47),
    RUSE(43.85, 25.95),
    STARA_ZAGORA(42.43, 25.63),
    VELIKO_TARNOVO(43.08, 25.63),
    BLAGOEVGRAD(42.02, 23.10);

    private final double latitude;
    private final double longitude;

    City(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}