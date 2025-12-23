package exceptions.VehicleException;

public class VehicleInExistence extends RuntimeException {
    public VehicleInExistence(String message) {
        super(message);
    }
}
