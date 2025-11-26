package sample.xxx;

import javafx.scene.control.TableColumn;

public class Column {
    private String columntype;
    private String columnlocation;
    private int idcolumn;

    public int getIdcolumn() {
        return idcolumn;
    }

    public void setIdcolumn(int idcolumn) {
        this.idcolumn = idcolumn;
    }

    public Column(){}

    public Column(int idcolumn, String columntype, String columnlocation){
        this.idcolumn = idcolumn;
        this.columntype = columntype;
        this.columnlocation = columnlocation;

    }

    public Column(TableColumn<Column, Integer> idcolumnType, TableColumn<Column, String> columntypeTable, TableColumn<Column, String> columnlocationTable){}

    public String getColumntype() {
        return columntype;
    }

    public void setColumntype(String columntype) {
        this.columntype = columntype;
    }

    public String getColumnlocation() {
        return columnlocation;
    }

    public void setColumnlocation(String columnlocation) {
        this.columnlocation = columnlocation;
    }
}
