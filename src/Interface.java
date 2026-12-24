// Auteur : Thomas et Hugo, github : https://github.com/21thom03/projet_java_S9.git

import javafx.application.Application;
import javafx.geometry.Point2D;
import javafx.scene.AmbientLight;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.input.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;

public class Interface extends Application{

  // Methode de génération d'une fenetre au nom de "Hello world" avec les différents élements
  @Override
  public void start(Stage primaryStage) throws Exception{
    primaryStage.setTitle("Hello world");
    Earth earth = new Earth(); // Creation de la sphere de la terre
    Pane pane = new Pane(earth, new AmbientLight(Color.WHITE)); // ajout de la terre au pane
    Scene theScene = new Scene(pane, 1920, 1080,false); // définition de la fenetre (1920 x 1080)qui va etre créer 
    // et ajout du rendu graphique du pane dans la fenetre 
    World world = new World ("./data/airport.csv"); // creation de la liste des aeroports a partir de la methode de creation World
    primaryStage.setScene(theScene);
    
    primaryStage.show(); // Affichage de la fenetre

    PerspectiveCamera camera = new PerspectiveCamera(true);
    camera.setTranslateZ(-1500); // modification de la vue depuis la fenetre pour voir la sphere (la terre) de maniere propre
    camera.setNearClip(0.1);
    camera.setFarClip(2000.0);
    camera.setFieldOfView(35);
    theScene.setCamera(camera);

    theScene.addEventHandler(MouseEvent.ANY, event -> { // Gestionnaitre d'evenement, 
    // permettant de recuperer les informations lier a un evenement de la souris
      if (event.getEventType() == MouseEvent.MOUSE_PRESSED) { // si on detecte un click gauche sur la souris 
      // affichage des coordonées du click
        System.out.println("Clicked on : (" + event.getSceneX()+ ", "+ event.getSceneY()+")");
      }
      if (event.getEventType() == MouseEvent.MOUSE_DRAGGED) { // si un appuie long on vient dans cet evenement
        camera.getTransforms().add(new Translate(0,0,event.getY() * 0.1)); 
        // modification de la distance entre la camera et la terre en fonction de la position en Y de la souris lors du click long
      }
      if (event.getButton() == MouseButton.SECONDARY && event.getEventType() == MouseEvent.MOUSE_CLICKED) { //si on detect un click droit
        PickResult pickResult = event.getPickResult();
        if (pickResult.getIntersectedNode() != null) { // si le click se situe a une intersection entre deux objet (la terre et le pane)
          Point2D p = pickResult.getIntersectedTexCoord(); // recuperation des coordonnées

          double lat = 180 * (0.5 - p.getY()); // calcul des coordonnées en fonction de la lattitude
          double lon = 360 * (p.getX() - 0.5); // calcul des coordonnées en fonction de la longitude
          Aeroport nearest = world.findNearestAeroport(lat, lon); // recherche de l'aeroport le plus proche
          System.out.println(nearest); // Affichage du nom de l'aeroport le plus proche de la position
          earth.displayRedSphere(nearest); // ajout d'une sphere rouge à la sphere de la terre
        }
      }
    });
  }
  public static void main(String[] args) {
    launch(args);
  }
}