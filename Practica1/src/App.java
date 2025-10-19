import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        ArrayList<Computer> computadoras = new ArrayList<>();

        computadoras.add(new Desktop("2020", "IBM", "Linux", 45.0));
        computadoras.add(new Laptop("2024", "HP", "Win", 56, 1.2));
        computadoras.add(new Notebook("2022", "Apple", "MacOS", 30, 1.1));

        // Cabecera
        System.out.printf("%-5s %-8s %-8s %-8s %-30s\n", "No.", "Modelo", "Marca", "SO", "Tipo");

        // Cuerpo
        int index = 1;
        for (Computer comp : computadoras) {
            System.out.printf("%-5d %-8s %-8s %-8s %-30s\n",
                index++,
                comp.getModel(),
                comp.getManufacturer(),
                comp.getOperatingSystem(),
                comp.getComputerType()
            );
        }
    }
}