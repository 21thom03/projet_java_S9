// Auteur : Thomas et Hugo, github : https://github.com/21thom03/projet_java_S9.git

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
          double longitude = Double.parseDouble(fields[11].trim()); // get the latitude from the 12th column (index 11)
          double lattitude = Double.parseDouble(fields[12].trim()); // get the longitude from the 12th column (index 12)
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

  // Methode pour trouver un aeroport a partir de sont code IATA
  public Aeroport findByCode(String code) {
    for (Aeroport aeroport : getAeroports()) { //tester tous les aeroport pour savoir si leur code concorde
      if (aeroport.getIATA().equals(code)) {
        return aeroport; // si le code est le meme que celui chercher on sort de la fonction et renvoie l'aeroport souhaité
      }
    }
    return null;
  }

  // Methode pour connaitre la distance entre deux positions, retourne la différence
  private double distance(double lat1, double lon1, double lat2, double lon2) {
    double result = Math.sqrt(Math.pow(lat2 - lat1, 2)) + 
      Math.sqrt(Math.pow(lon2 - lon1, 2) * Math.cos( (Math.toRadians(lat1) + Math.cos( Math.toRadians(lat2))) / 2));
    return result;
  }

  // Methode pour connaitre l'aeroport le plus proche de la position demandé, retourne l'aeroport le plus proche
  public Aeroport findNearestAeroport(double lattitude, double longitude) {
    double nearestDistance = Double.MAX_VALUE; // Assigne a la distance la plus proche une valeur haute
                                            // pour qu'elle soit remplacer par la distance la plus proche par la suite
    Aeroport nearestAeroport = null;
    for (Aeroport aeroport : getAeroports()) {
      double distance = distance(aeroport.getLattitude(), aeroport.getLongitude(), lattitude, longitude); //recupere la distance qui sépare l'aeroport
      // avec lequel on test de la position entré en parametre de la methode
      if (distance < nearestDistance) {
          nearestDistance = distance;
          nearestAeroport = aeroport;
        }
      }
    return nearestAeroport;
  }

  // Methode pour récupéré un Aeroport
  public ArrayList<Aeroport> getAeroports() {
    return this.list;
  }

  // Methode Main de test
  // public static void main(String[] args) {
  //   // Load the "large_airport" in the list of aeroports from the CSV file and print them
  //   World world = new World("./data/airport.csv");

  //   Aeroport nearest_aeroport = world.findNearestAeroport(48.866,  2.316); // Paris coordinates
  //   System.out.println("Nearest airport to Paris: " + nearest_aeroport);
  //   Aeroport aeroport = world.findByCode("CDG");
  //   if (aeroport != null) {
  //     System.out.println("Airport with IATA code CDG: " + aeroport);
  //   } else {
  //     System.out.println("Airport with IATA code CDG not found.");
  //   }
  // }

  public static void main(String[] args){
    World w = new World("./data/airport.csv");
    System.out.println("Found " + w.getAeroports().size() + " airports.");

    Aeroport paris = w.findNearestAeroport(48.866, 2.316);      // lat, lon
    Aeroport cdg = w.findByCode("CDG");

    System.out.println(paris);
    System.out.println(w.distance(48.866, 2.316, paris.getLattitude(), paris.getLongitude()));
    System.out.println(cdg);
    System.out.println(w.distance(48.866, 2.316, cdg.getLattitude(), cdg.getLongitude()));
  }
}
