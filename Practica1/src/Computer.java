public abstract class Computer {
    private String model;
    private String manufacturer;  
    private String operatingSystem;

    public Computer( String model,String manufacturer,String operatingSystem){
        this.model = model;
        this.manufacturer = manufacturer;
        this.operatingSystem = operatingSystem;

    }
    public abstract String getComputerType();

    public abstract int calculatePortabilityScore();


public String getModel(){
    return model;
}

public String getManufacturer(){
    return manufacturer;
}

public String getOperatingSystem(){
    return operatingSystem;
}

public String toString(){
    return ("model:" + model + 
    "manufacturer: " + manufacturer + 
    "SO" + operatingSystem + 
    "Computer Type" + getComputerType() + 
    " Portability Score:" + calculatePortabilityScore() );
}


}
