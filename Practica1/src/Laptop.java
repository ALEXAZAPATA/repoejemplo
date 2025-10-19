public class Laptop extends Computer implements PortableDevice {

private int batteryCapacity;
private double weight;

public Laptop( String model, String manufacturer,String operatingSystem ,int batteryCapacity,double weight ){
    super(model,manufacturer,operatingSystem);
    this.batteryCapacity = batteryCapacity;
    this.weight = weight;
    
}
 public String getComputerType(){
    return "computadora portatil";
 }

public int calculatePortabilityScore(){
 return (int) Math.round(weight);
}

public String getModel(){
    return super.getModel();
}

public int getBatteryCapacity(){
    return this.batteryCapacity;
}
    public double getWeight(){
        return this.weight;
    }
    public void setBatteryCapacity(int batteryCapacity){
        this.batteryCapacity = batteryCapacity;
    }
    
    public void setWeight(double weight){
        this.weight = weight;
    }
}