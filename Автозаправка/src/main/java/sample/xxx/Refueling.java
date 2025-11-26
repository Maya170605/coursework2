package sample.xxx;

import javafx.scene.control.TableColumn;

public class Refueling {
    private int idrefueling;
    private String data;
    private String markaavto;
    private String fueltype;


    public Refueling() {
    }

    public Refueling(int idrefueling, String data, String markaavto, String fueltype) {
        this.idrefueling = idrefueling;
        this.data = data;
        this.markaavto = markaavto;
        this.fueltype = fueltype;
    }

    public Refueling(TableColumn<Refueling, Integer> idrefuelingTable, TableColumn<Refueling,
    String> dataTable, TableColumn<Refueling, String> markaTable, TableColumn<Refueling, String> fueltypeTable){}


    public int getIdrefueling() {
        return idrefueling;
    }

    public void setIdrefueling(int idrefueling) {
        this.idrefueling = idrefueling;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getMarkaavto() {
        return markaavto;
    }

    public void setMarkaavto(String markaavto) {
        this.markaavto = markaavto;
    }

    public String getFueltype() {
        return fueltype;
    }

    public void setFueltype(String fueltype) {
        this.fueltype = fueltype;
    }

}