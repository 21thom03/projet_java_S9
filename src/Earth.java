// Auteur : Thomas et Hugo, github : https://github.com/21thom03/projet_java_S9.git

import java.util.ArrayList;
import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;

public class Earth extends Group{
  private Rotate ry;
  private Sphere sph;
  private double earth_rayon = 300;
  private PhongMaterial material = new PhongMaterial();
  private ArrayList<Sphere> yellowSphere = new ArrayList<Sphere>();

  // Methode de création de la terre
  public Earth () {
    ry = new Rotate(0, Rotate.Y_AXIS); // initialisation de la rotation sur l'axe Y uniquement
    sph = new Sphere(earth_rayon); // creation de la taille de la sphere en fonction de son rayon de 300 pixels
    sph.setTranslateX(0); // mise a la position 0 en X
    sph.setTranslateY(0); // mise a la position 0 en Y
    this.getChildren().add(sph);

    material.setDiffuseMap(new Image("file:data/earth_lights_4800.png")); // Assigne la texture a la variable material
    sph.setMaterial(material); // applique la texture de material a la sphere pour quelle ai la texture de la terre
    animationTimer.start(); // lance l'animation de rotation (la rotation de la terre)
    this.getTransforms().add(ry); // application de la rotation (changement de l'angle de la sphere selon l'axe Y)
  }

  // Methode d'animation de la sphere
  AnimationTimer animationTimer = new AnimationTimer() {
    @Override
    public void handle(long time) {
      ry.setAngle(ry.getAngle() +0.364); // Ajout de 0,364 à l'angle Y (calculer par un calcul en croix en 
      // fonction de la durée pour faire 360° souhaité)
    }
  };

  // Methode de creation d'une sphère de rayon 2 pixels, a la position d'un aeroport passé en parametre 
  // et d'un color donné en aparametre aussi
  public Sphere createSphere(Aeroport a, Color color) {
    double rayon = 2;
    Sphere sphere = new Sphere(rayon);
    double theta = Math.toRadians(a.getLattitude());
    double phi   = Math.toRadians(a.getLongitude());

    PhongMaterial material = new PhongMaterial();
    material.setDiffuseColor(color);
    sphere.setMaterial(material);
    sphere.setTranslateX(earth_rayon * Math.cos(theta) * Math.sin(phi)); // Met la coordonnée en X à un emplacement bien défini sur la sphere de la terre
    sphere.setTranslateY(-earth_rayon * Math.sin(theta)); // Met la coordonnée en Y à un emplacement bien défini sur la sphere de la terre
    sphere.setTranslateZ(-earth_rayon * Math.cos(theta) * Math.cos(phi)); // Met la coordonnée en Z à un emplacement bien défini sur la sphere de la terre
    // De maniere a ce que les positions renseigné en X, Y et Z correspondent a un emplacement précis sur la sphere de la terre
    return sphere;
  }

  // Methode qui appel la methode createSphere pour créer une sphère a partir d'un aeroport 
  // et lui donne la couleur rouge, puis l'ajoute a la sphere de la terre
  public void displayRedSphere(Aeroport a) {
    Sphere sphere = createSphere(a, Color.RED);
    this.getChildren().add(sphere);
  }
}
