import java.util.Arrays;

public class AdventurersGear {
    public static void adventure() {
        String[] arrayOfAdventurersItems = {"Фонарик", "Спички", "Калейдоскоп", "Веревка", "Телескоп"};
        System.out.println(Arrays.toString(arrayOfAdventurersItems));

        String biggest = "";
        for (String items : arrayOfAdventurersItems) {
            for (int i = 1; i < arrayOfAdventurersItems.length; i++) {
                if (items.length() < arrayOfAdventurersItems[i].length()) {
                    items = arrayOfAdventurersItems[i];
                }
            }
            biggest=items;
        }
        System.out.println(biggest + " - Самый громоздкий");
    }
}

