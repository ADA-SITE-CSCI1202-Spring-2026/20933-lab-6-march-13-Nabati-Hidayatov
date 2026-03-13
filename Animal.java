public class Animal {

    private String animalName;
    private String ownerName;
    private int age;

    public Animal(String animalName, String ownerName, int age) {
        this.animalName = animalName;
        this.ownerName = ownerName;
        setAge(age);
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.age = age;
    }

    public String getAnimalName() {
        return animalName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getAge() {
        return age;
    }

    public String toString() {
        return "Animal Name: " + animalName +
               ", Owner: " + ownerName +
               ", Age: " + age;
    }

    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof Animal)) return false;

        Animal other = (Animal) obj;

        return animalName.equals(other.animalName)
                && ownerName.equals(other.ownerName)
                && age == other.age;
    }
}