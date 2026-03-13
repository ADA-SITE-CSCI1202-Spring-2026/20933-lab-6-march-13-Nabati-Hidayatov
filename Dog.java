public class Dog extends Animal {

    private String breed;

    public Dog(String animalName, String ownerName, int age, String breed) {
        super(animalName, ownerName, age);
        this.breed = breed;
    }

    public String toString() {
        return super.toString() + ", Type: Dog, Breed: " + breed;
    }

    public boolean equals(Object obj) {

        if (!super.equals(obj)) return false;

        Dog other = (Dog) obj;

        return breed.equals(other.breed);
    }
}