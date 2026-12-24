// Auteur : Thomas et Hugo, github : https://github.com/21thom03/projet_java_S9.git

public class Aeroport {
  private String iata;
  private String name;
  private String country;
  private double lattitude;
  private double longitude;

  // Methode de création d'un aeroport avec ses différents champs obliatoire
  public Aeroport (String iata, String name,String country,double lattitude,double longitude) {
    this.iata = iata;
    this.name = name;
    this.country = country;
    this.lattitude = lattitude;
    this.longitude = longitude;
  }

  // Methode pour récupérer le code IATA
  public String getIATA() {
    return this.iata;
  }

  // Methode pour récupérer le nom de l'aeroport
  public String getName() {
    return this.name;
  }

  // Methode pour récupérer le pays où se situe l'aeroport
  public String getCountry() {
    return this.country;
  }

  // Methode pour récupérer la lattitude de l'aeroport
  public double getLattitude() {
    return this.lattitude;
  }

  // Methode pour récupérer la longitude de l'aeroport
  public double getLongitude() {
    return this.longitude;
  }

  // Methode surcharger pour personnaliser la methode toString uniquement pour un objet de type Aeroport
  // Renvoie les données comme défini dans la méthode
  @Override
  public String toString() {
    return "Aeroport [iata=" + iata + ", name=" + name + ", country=" + country +
        ", lattitude=" + lattitude + ", longitude=" + longitude + "]";
  }
}
