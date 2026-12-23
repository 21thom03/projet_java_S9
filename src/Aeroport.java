// Auteur : Thomas et Hugo, github : https://github.com/21thom03/projet_java_S9.git

public class Aeroport {
  private String iata;
  private String name;
  private String country;
  private double lattitude;
  private double longitude;

  public Aeroport (String iata, String name,String country,double lattitude,double longitude) {
    this.iata = iata;
    this.name = name;
    this.country = country;
    this.lattitude = lattitude;
    this.longitude = longitude;
  }

  public String getIATA() {
    return this.iata;
  }

  public String getName() {
    return this.name;
  }

  public String getCountry() {
    return this.country;
  }

  public double getLattitude() {
    return this.lattitude;
  }

  public double getLongitude() {
    return this.longitude;
  }

  @Override
  public String toString() {
    return "Aeroport [iata=" + iata + ", name=" + name + ", country=" + country +
        ", lattitude=" + lattitude + ", longitude=" + longitude + "]";
  }
}
