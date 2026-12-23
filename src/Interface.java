// Auteur : Thomas et Hugo, github : https://github.com/21thom03/projet_java_S9.git

import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.geometry.Point3D;
import javafx.scene.AmbientLight;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.input.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;

public class Interface extends Application{

  @Override
  public void start(Stage primaryStage) throws Exception{
    primaryStage.setTitle("Hello world");
    Earth earth = new Earth();
    Pane pane = new Pane(earth, new AmbientLight(Color.WHITE));
    Scene theScene = new Scene(pane, 1920, 1080,false);
    World world = new World ("./data/airport.csv");
    primaryStage.setScene(theScene);
    
    primaryStage.show();

    PerspectiveCamera camera = new PerspectiveCamera(true);
    camera.setTranslateZ(-1500);
    camera.setNearClip(0.1);
    camera.setFarClip(2000.0);
    camera.setFieldOfView(35);
    theScene.setCamera(camera);

    theScene.addEventHandler(MouseEvent.ANY, event -> {
      if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
        System.out.println("Clicked on : (" + event.getSceneX()+ ", "+ event.getSceneY()+")");
      }
      if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) {
        camera.getTransforms().add(new Translate(0,0,event.getY() * 0.1));
      }
      if (event.getButton() == MouseButton.SECONDARY && event.getEventType() == MouseEvent.MOUSE_CLICKED) {
        PickResult pickResult = event.getPickResult();
        if (pickResult.getIntersectedNode() != null) {
          Point2D p = pickResult.getIntersectedTexCoord();

          double lat = 180 * (0.5 - p.getY());
          double lon = 360 * (p.getX() - 0.5);
          Aeroport nearest = world.findNearestAeroport(lat, lon);
          System.out.println(nearest);
          earth.displayRedSphere(nearest);
        }
      }
    });
  }
  public static void main(String[] args) {
    launch(args);
  }
}