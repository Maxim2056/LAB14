package L141;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Создаём ArrayList для хранения строк
        ArrayList<String> countries = new ArrayList<>();

        // Добавление элементов
        countries.add("Германия");
        countries.add("Франция");
        countries.add("Испания");
        countries.add(1, "Италия"); // Вставка по индексу

        // Вывод элемента по индексу
        System.out.println("Элемент по индексу 1: " + countries.get(1));

        // Изменение элемента по индексу
        countries.set(1, "Дания");

        // Размер списка
        System.out.println("Размер списка: " + countries.size());

        // Обход с помощью for-each
        System.out.println("Содержимое списка:");
        for (String country : countries) {
            System.out.println(country);
        }

        // Проверка наличия элемента
        if (countries.contains("Германия")) {
            System.out.println("Список содержит Германию.");
        } else {
            System.out.println("Германии в списке нет.");
        }

        // Удаление элементов
        countries.remove("Германия"); // по значению
        countries.remove(0);          // по индексу

        // Преобразование в массив
        Object[] array = countries.toArray();
        System.out.println("\nПреобразованный массив:");
        for (Object obj : array) {
            System.out.println(obj);
        }

        // Дополнительный тест: сортировка
        countries.sort(null); // сортировка по алфавиту (String реализует Comparable)
        System.out.println("\nСписок после сортировки:");
        for (String country : countries) {
            System.out.println(country);
        }
    }
}
