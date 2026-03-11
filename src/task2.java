
public class task2 {


     // Student: Sharjeel Khan
     // Group: 2
     //Student ID: 70547



    public static void main(String[] args) {
        System.out.println("=== TASK 2: EVEN OR NOT EVEN? ===");

        int randomNumber = (int) (Math.random() * 100) + 1;
        System.out.println("Random number: " + randomNumber);

        if (randomNumber % 2 == 0) {
            System.out.println(randomNumber + " is EVEN");
        } else {
            System.out.println(randomNumber + " is ODD");
        }
    }
}