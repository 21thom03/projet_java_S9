import java.util.ArrayList;

import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;

public class Earth extends Group{
  private Rotate ry;
  private Sphere sph;
  private PhongMaterial material = new PhongMaterial();
  private ArrayList<Sphere> yellowSphere = new ArrayList<Sphere>();

  // private rotate ry;
  public Earth () {
    ry = new Rotate(0, Rotate.Y_AXIS);
    sph = new Sphere(300);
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
}
