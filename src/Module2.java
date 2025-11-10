// MODULE 2: Exception Handling and File Streams

import java.io.*;

public class Module2 {
    public static void saveResult(String vehicleName, double efficiency) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("fuel_data.txt", true))) {
            writer.write("Vehicle: " + vehicleName + " | Efficiency: " + efficiency + " km/L\n");
            System.out.println("Data saved successfully!");
        } catch (IOException e) {
            System.out.println("Error while saving data: " + e.getMessage());
        }
    }
}