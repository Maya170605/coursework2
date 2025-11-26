package sample.xxx;

import javafx.scene.control.TableColumn;

public class Fuel {
    private int idfuel;
    private String fuelprice;
    private String fueltype;

public int getIdfuel() {
    return idfuel;
}
public void setIdfuel(int idfuel) {
    this.idfuel = idfuel;
}

public Fuel(){}

public Fuel(int idfuel, String fuelprice, String fueltype){
    this.idfuel = idfuel;
    this.fuelprice = fuelprice;
    this.fueltype = fueltype;
}

public Fuel(TableColumn<Fuel, Integer> idfuelTable, TableColumn<Fuel, String> priceTable, TableColumn<Fuel, String> tyopeTable){}

public String getFuelprice() {
    return fuelprice;
}

public void setFuelprice(String fuelprice) {
    this.fuelprice = fuelprice;
}

public String getFueltype() {
    return fueltype;
}

public void setFueltype(String fueltype) {
    this.fueltype = fueltype;
}
}

