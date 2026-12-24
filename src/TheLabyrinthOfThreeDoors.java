import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class TheLabyrinthOfThreeDoors {
    public static void chooseADoor () {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] door = {
                "Сокровище",
                "Монстр",
                "Ловушка."
        };

        int randomIndex = random.nextInt(door.length);
        String randomDoor = door[randomIndex];

        System.out.println("Введите номер двери");
        int exodus = scanner.nextInt();
        switch (exodus) {
            case 1:
                System.out.println(randomDoor);
                break;
            case 2:
                System.out.println(randomDoor);
                break;
            case 3:
                System.out.println(randomDoor);
                break;
            default:
                System.out.println("Такой двери нет");
                break;
        }

    }
}
