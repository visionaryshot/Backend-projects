package data.models;

public class Officer {
    private int id;
    private String name;
    private Gender gender;

    public Officer() {
        this.id = 0;
        this.name = null;
        this.gender = null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Officer officer = (Officer) o;
        return id == officer.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}