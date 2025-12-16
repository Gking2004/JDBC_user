package model;

public class Student {
    private final int id;
    private final String email;

    public Student(int id, String email) {
        this.id = id;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
}

