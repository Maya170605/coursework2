package sample.xxx;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;

public class User {
    private int idusers;
    private String name;
    private String password;
    private String phone_number;
    private String age;
    private Boolean isOnline;

    public int getIdusers() {
        return idusers;
    }

    public void setIdusers(int idusers) {
        this.idusers = idusers;
    }

    public User() {}
    public User(int idusers, String name, String password, String phone_number, String age, Boolean isOnline) {
        this.idusers = idusers;
        this.name = name;
        this.password = password;
        this.phone_number = phone_number;
        this.age = age;
        this.isOnline = isOnline;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

}
