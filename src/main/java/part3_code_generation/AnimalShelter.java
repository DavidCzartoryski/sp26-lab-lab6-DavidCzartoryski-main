package part3_code_generation;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages a collection of animals in a shelter.
 * Provides functionality for adding animals, processing adoptions,
 * and querying shelter statistics.
 */
public class AnimalShelter {
    private List<Animal> animals;
    private Map<AnimalType, Integer> adoptionCounts;

    /**
     * Creates a new empty animal shelter.
     */
    public AnimalShelter() {
        this.animals = new ArrayList<>();
        this.adoptionCounts = new LinkedHashMap<>();
    }

    /**
     * Adds an animal to the shelter.
     * 
     * @param animal the animal to add
     */
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    /**
     * Finds all available animals of the specified type.
     * 
     * @param type the type of animal to find
     * @return a list of available animals of the specified type
     */
    public List<Animal> findAvailableByType(AnimalType type) {
        List<Animal> result = new ArrayList<>();
        for (Animal animal : animals) {
            if (animal.getType() == type && animal.getStatus() == AnimalStatus.AVAILABLE) {
                result.add(animal);
            }
        }
        return result;
    }

    /**
     * Attempts to adopt an animal by name.
     * Only available animals can be adopted.
     * Uses .equals() for string comparison.
     * 
     * @param name the name of the animal to adopt
     * @return true if adoption was successful, false otherwise
     */
    public boolean adoptAnimal(String name) {
        for (Animal animal : animals) {
            if (animal.getName().equals(name) && animal.getStatus() == AnimalStatus.AVAILABLE) {
                animal.setStatus(AnimalStatus.ADOPTED);
                // Track adoption count by type
                AnimalType type = animal.getType();
                adoptionCounts.put(type, adoptionCounts.getOrDefault(type, 0) + 1);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the count of animals with the specified status.
     * 
     * @param status the status to count
     * @return the number of animals with the specified status
     */
    public int getCountByStatus(AnimalStatus status) {
        int count = 0;
        for (Animal animal : animals) {
            if (animal.getStatus() == status) {
                count++;
            }
        }
        return count;
    }

    /**
     * Finds animals that have been in the shelter for at least minDays.
     * Includes animals at exactly the threshold.
     * 
     * @param minDays the minimum number of days
     * @return a list of animals with days >= minDays
     */
    public List<Animal> findLongTermResidents(int minDays) {
        List<Animal> result = new ArrayList<>();
        for (Animal animal : animals) {
            if (animal.getDays() >= minDays) {
                result.add(animal);
            }
        }
        return result;
    }

    /**
     * Gets all animals of the specified size.
     * Uses a switch statement to handle all size cases.
     * 
     * @param size the size to filter by
     * @return a list of animals with the specified size
     */
    public List<Animal> getAnimalsBySize(AnimalSize size) {
        List<Animal> result = new ArrayList<>();
        for (Animal animal : animals) {
            switch (animal.getSize()) {
                case SMALL:
                    if (size == AnimalSize.SMALL) {
                        result.add(animal);
                    }
                    break;
                case MEDIUM:
                    if (size == AnimalSize.MEDIUM) {
                        result.add(animal);
                    }
                    break;
                case LARGE:
                    if (size == AnimalSize.LARGE) {
                        result.add(animal);
                    }
                    break;
                default:
                    break;
            }
        }
        return result;
    }

    /**
     * Gets the animal type with the most adoptions.
     * Returns the first type encountered when there's a tie.
     * Returns null if no animals have been adopted.
     * 
     * @return the most adopted animal type, or null if none
     */
    public AnimalType getMostAdoptedType() {
        if (adoptionCounts.isEmpty()) {
            return null;
        }

        AnimalType mostAdopted = null;
        int maxCount = -1;

        // Iterate through adoptionCounts (LinkedHashMap maintains insertion order)
        // This ensures we return the first type when there's a tie
        for (Map.Entry<AnimalType, Integer> entry : adoptionCounts.entrySet()) {
            int count = entry.getValue();
            if (count > maxCount) {
                maxCount = count;
                mostAdopted = entry.getKey();
            }
        }

        return mostAdopted;
    }
}
