package bg.tues.goldenspot.domain.location.spec;

import bg.tues.goldenspot.domain.location.Location;

public record WithinRadius(double latitude, double longitude, double radiusKm)
        implements LocationSpecification {

    private static final double EARTH_RADIUS_KM = 6371;

    @Override
    public boolean isSatisfiedBy(Location location) {
        return distanceKmTo(location) <= radiusKm;
    }

    // Haversine formula: distance between two points on a sphere
    private double distanceKmTo(Location location) {
        double lat1 = Math.toRadians(latitude);
        double lat2 = Math.toRadians(location.getLatitude());
        double latDiff = lat2 - lat1;
        double lonDiff = Math.toRadians(location.getLongitude() - longitude);

        double a = Math.pow(Math.sin(latDiff / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2) * Math.pow(Math.sin(lonDiff / 2), 2);

        return 2 * EARTH_RADIUS_KM * Math.asin(Math.sqrt(a));
    }
}