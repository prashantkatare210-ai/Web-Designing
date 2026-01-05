
    import java.util.Scanner;

class prashant_katare {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter Principal amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double r = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        double t = sc.nextDouble();

        // Calculating Simple Interest
        double si = (p * r * t) / 100;

        // Output with your name
        System.out.println("\nProgram by: Prashant Katare");
        System.out.println("Simple Interest = " + si);
    }
}


