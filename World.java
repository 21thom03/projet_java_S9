import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class World {
  final ArrayList<Aeroport> list = new ArrayList<Aeroport>();

  // Method to read the CSV file and insert each airport with "large_airport" in type into the list for aeroports named "list"
  public World(String filePath) {
    try{
      BufferedReader buf = new BufferedReader(new FileReader(filePath));
      String s = buf.readLine(); // Skip the header line
      while (s != null) {
        s=s.replaceAll("\"", "");
        String fields[] = s.split(",");
        if (fields[1].equals("large_airport")) {
          String iata = fields[9].trim(); // get the IATA code from the 10th column (index 9)
          String name = fields[2].trim(); // get the name from the 3rd column (index 2)
          String country = fields[5].trim(); // get the country from the 6th column (index 5)
          double lattitude = Double.parseDouble(fields[11].trim()); // get the latitude from the 12th column (index 11)
          double longitude = Double.parseDouble(fields[12].trim()); // get the longitude from the 12th column (index 12)
          Aeroport aeroport = new Aeroport(iata, name, country, lattitude, longitude);
          this.list.add(aeroport);
        }
        s = buf.readLine();
      }
    }
    catch (Exception e) {
      // Show error if the code before doesn't work well
      System.out.println("Maybe the isn't there ? (" + filePath + "), error: " + e.getMessage());
      System.out.println(this.list.get(this.list.size()-1));
      e.printStackTrace();
    }
  }

  // public Aeroport findByCode(String code) {
  // }

  // public Aeroport findNearestAeroport(double lattitude, double longitude) {
  // }

  public ArrayList<Aeroport> getAeroports() {
    return this.list;
  }

  public static void main(String[] args) {
    // Load the "large_airport" in the list of aeroports from the CSV file and print them
    World world = new World("./data/airport.csv");
    world.getAeroports().forEach(aeroport -> System.out.println(aeroport));
  }
}
