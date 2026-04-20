package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField radiusField;

    @FXML
    private TextField surfaceField;

    @FXML
    private TextField volumeField;

    @FXML
    void onClickCalcButton(ActionEvent event) {
        this.startCalc();
    }

    void startCalc(){
        //System.out.println("Működik ...");
        double radius = Double.parseDouble(radiusField.getText());
        Sphere sphere = new Sphere();
        
        Double surface = sphere.calcSurface(radius);
        surfaceField.setText(surface.toString());

        Double volume = sphere.calcVolume(radius);
        volumeField.setText(volume.toString());
        
        String line = makeLine(radius,volume,surface);
        Storage.writeLine(line);
        
    }

    String makeLine(double radius,double surface, double volume){
        return radius + ":" + surface + ":" + volume + "\n";
    }

}
