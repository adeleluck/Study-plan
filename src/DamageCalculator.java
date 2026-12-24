import java.util.Scanner;

public class DamageCalculator {
    public static void calculate (){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите силу удара: ");
        int forceOfTheImpact = scanner.nextInt();

        System.out.println("Введите критический удар: ");
        double criticalHit = scanner.nextDouble();

        int totalDamage = (int) (forceOfTheImpact * criticalHit);
        if (totalDamage > 100){
            System.out.println("КРИТ!");
        }else{
            System.out.println("Обычный удар");
        }
    }
}
