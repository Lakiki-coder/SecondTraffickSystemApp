package dtos.request;

import data.model.Owner;

public class RegisterVehicleRequestDto {
    private String name;
    private String model;
    private String colour;
    private int chassisNumber;
    private Owner owner;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public String getColour() {
        return colour;
    }
    public void setColour(String colour) {
        this.colour = colour;
    }
    public int getChassisNumber() {
        return chassisNumber;
    }
    public void setChassisNumber(int chassisNumber) {
        this.chassisNumber = chassisNumber;
    }

    public int getId() {
        return 0;
    }


}
