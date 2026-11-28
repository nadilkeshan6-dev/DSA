import java.math.BigInteger;
import java.util.Scanner;

public class RabbitProblem {

    public static BigInteger calculateRabbits(int months) {
        if (months < 1) return BigInteger.ZERO;
        if (months <= 2) return BigInteger.ONE;

        BigInteger monthOneBack = BigInteger.ONE;
        BigInteger monthTwoBack = BigInteger.ONE;
        int month = 3;

        while (month <= months) {
            BigInteger total = monthOneBack.add(monthTwoBack);
            monthTwoBack = monthOneBack;
            monthOneBack = total;
            month++;
        }
        return monthOneBack;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of months: ");
        int months = scanner.nextInt();

        if (months < 1) {
            System.out.println("Please enter a positive number");
        } else {
            System.out.println("Month: " + months);
            System.out.println("Rabbit Pairs: " + calculateRabbits(months));
        }
        scanner.close();
    }
}
