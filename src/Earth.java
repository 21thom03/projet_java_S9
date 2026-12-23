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

  // private rotate ry;
  public Earth () {
    ry = new Rotate(0, Rotate.Y_AXIS);
    sph = new Sphere(earth_rayon);
    sph.setTranslateX(0);
    sph.setTranslateY(0);
    this.getChildren().add(sph);

    material.setDiffuseMap(new Image("file:data/earth_lights_4800.png"));
    sph.setMaterial(material);
    animationTimer.start();
    this.getTransforms().add(ry);
  }

  AnimationTimer animationTimer = new AnimationTimer() {
    @Override
    public void handle(long time) {
      ry.setAngle(ry.getAngle() +0.2);//+0.364);
    }
  };

  public Sphere createSphere(Aeroport a, Color color) {
    double rayon = 2;
    Sphere sphere = new Sphere(rayon);
    double theta = Math.toRadians(a.getLattitude());
    double phi   = Math.toRadians(a.getLongitude());

    PhongMaterial material = new PhongMaterial();
    material.setDiffuseColor(color);
    sphere.setMaterial(material);
    sphere.setTranslateX(earth_rayon * Math.cos(theta) * Math.sin(phi));
    sphere.setTranslateY(-earth_rayon * Math.sin(theta));
    sphere.setTranslateZ(-earth_rayon * Math.cos(theta) * Math.cos(phi));   
    return sphere;
  }

  public void displayRedSphere(Aeroport a) {
    Sphere sphere = createSphere(a, Color.RED);
    this.getChildren().add(sphere);
  }
}
