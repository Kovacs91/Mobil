package hu.unideb.inf.sor;

import java.io.Serializable;

public class Beer implements Serializable {
    private String name;
    private float rating;

    public Beer(String name, float rating) {
        this.name = name;
        this.rating = rating;
    }

    public String getName() { return name; }
    public float getRating() { return rating; }

    @Override
    public String toString() {
        return name + " - " + rating + " ⭐";
    }
}