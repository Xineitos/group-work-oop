package model;

import java.io.Serializable;

public class Spectator extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    public Spectator(String id, String name, String gender, int age) {
        super(id, name, gender, age);
    }

    @Override
    public String getRole() { return "Spectator"; }

    @Override
    public String toString() {
        return "Spectator[" + getId() + " | " + getName() + " | Age: " + getAge() + "]";
    }
}
