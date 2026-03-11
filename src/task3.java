/**
 * Student: Sharjeel Khan
 * Group: 2
 * Student ID: 70547
 */
public class task3 {
    public static void main(String[] args) {
        System.out.println("=== TASK 3: HOW MANY CONTAINERS FOR BLOCKS NEED? ===");

        int amountOfBricks = 73;
        int containerCapacity = 8;

        System.out.println("Lego bricks: " + amountOfBricks);
        System.out.println("Container capacity: " + containerCapacity);

        int fullContainers = amountOfBricks / containerCapacity;
        System.out.println("Full containers: " + fullContainers);

        int totalContainers = (int) Math.ceil((double) amountOfBricks / containerCapacity);
        System.out.println("Total containers needed: " + totalContainers);

        int bricksInLastContainer = amountOfBricks % containerCapacity;
        System.out.println("Bricks in last container: " + bricksInLastContainer);
    }
}