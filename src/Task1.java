public class Task1 {

    // Name: Sharjeel Khan
    // Student ID: 70547
    // Group: 2

    // Variables declared at the top
    static float earthWeightKhan = 80.0f;
    static float marsGravityKhan = 0.38f;
    static float marsWeightKhan;

    static double marsWeightDoubleKhan;
    static int marsWeightIntKhan;
    static char marsWeightCharKhan;
    static int charMathResultKhan;

    public static void main(String[] args) {

        // Calculate weight on Mars
        marsWeightKhan = earthWeightKhan * marsGravityKhan;
        System.out.println("Step 1: Calculated Mars weight using float. Result = " + marsWeightKhan);

        // Assign result to double
        marsWeightDoubleKhan = marsWeightKhan;
        System.out.printf("Step 2: Converted float to double and printed with 4 decimal places = %.4f%n", marsWeightDoubleKhan);

        // Cast double to int
        marsWeightIntKhan = (int) marsWeightDoubleKhan;
        System.out.println("Step 3: Cast double to int. Result = " + marsWeightIntKhan);

        // Cast int to char
        marsWeightCharKhan = (char) marsWeightIntKhan;
        System.out.println("Step 4: Cast int to char. Result = " + marsWeightCharKhan);

        // Math operation on char
        charMathResultKhan = marsWeightCharKhan + 10;
        System.out.println("Step 5: Performed math operation on char (+10) and stored in int. Result = " + charMathResultKhan);
    }
}