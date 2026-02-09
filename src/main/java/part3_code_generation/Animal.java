package part3_code_generation;

/**
 * Represents an animal in the shelter system.
 * Each animal has a name, type, size, status, and tracks days in shelter.
 */
public class Animal {
    private String name;
    private AnimalType type;
    private AnimalSize size;
    private AnimalStatus status;
    private int days;

    /**
     * Creates a new animal with the specified attributes.
     * Animals start with AVAILABLE status and 0 days in shelter.
     * 
     * @param name the animal's name
     * @param type the type of animal
     * @param size the size of the animal
     * @param age the age of the animal (not used for days tracking)
     */
    public Animal(String name, AnimalType type, AnimalSize size, int age) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.status = AnimalStatus.AVAILABLE;
        this.days = 0;
    }

    public String getName() {
        return name;
    }

    public AnimalType getType() {
        return type;
    }

    public AnimalSize getSize() {
        return size;
    }

    public AnimalStatus getStatus() {
        return status;
    }

    public void setStatus(AnimalStatus status) {
        this.status = status;
    }

    public int getDays() {
        return days;
    }

    /**
     * Increments the number of days the animal has been in the shelter.
     */
    public void incrementDays() {
        this.days++;
    }
}
