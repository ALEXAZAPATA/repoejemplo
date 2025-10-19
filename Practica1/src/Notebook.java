public final class Notebook extends Laptop{

    public Notebook( String model, String manufacturer,String operatingSystem ,int batteryCapacity,double weight){
        super( model, manufacturer, operatingSystem, batteryCapacity, weight  );
    }
    public String getComputerType(){
    return "computadora laptop: Notebook";
 }
    public int calculatePortabilityScore(){
 return  1;
}
}
