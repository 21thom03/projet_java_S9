import java.util.ArrayList;

import javafx.scene.Group;
import javafx.scene.shape.Sphere;

public class Earth extends Group{
  private Sphere sph;
  private ArrayList<Sphere> yellowSphere = new ArrayList<Sphere>();

  // private rotate ry;
  public Earth () {
    sph = new Sphere(300);
    sph.setTranslateX(0);
    sph.setTranslateY(0);
    this.getChildren().add(this.sph);
  }
}
