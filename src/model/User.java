package model;

public class User {
    private int id;
    private String name;
    private String email;
    private boolean admin;

    public User(int id, String name, String email, boolean admin) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.admin = admin;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAdmin() {
        return admin;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (" + (admin ? "Admin" : "User") + ")";
    }
}
