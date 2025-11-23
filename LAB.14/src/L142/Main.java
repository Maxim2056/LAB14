package L142;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        // Тестирование LinkedList<String>
        LinkedList<String> countries = new LinkedList<>();

        countries.add("Германия");
        countries.add("Франция");
        countries.addLast("Великобритания");
        countries.addFirst("Испания");
        countries.add(1, "Италия");

        System.out.println("Элемент по индексу 1: " + countries.get(1));
        countries.set(1, "Дания");

        System.out.println("Размер списка: " + countries.size());

        System.out.println("Содержимое списка:");
        for (String country : countries) {
            System.out.println(country);
        }

        if (countries.contains("Германия")) {
            System.out.println("Список содержит Германию.");
        }

        countries.remove("Германия");
        countries.removeFirst();
        countries.removeLast();

        System.out.println("\nПосле удалений:");
        for (String country : countries) {
            System.out.println(country);
        }

        // Тестирование LinkedList<Person>
        LinkedList<Person> people = new LinkedList<>();
        people.add(new Person("Mike"));
        people.addFirst(new Person("Tom"));
        people.addLast(new Person("Nick"));
        people.remove(1); // удаляем второй элемент

        System.out.println("\nСписок людей:");
        for (Person p : people) {
            System.out.println(p.getName());
        }

        Person firstPerson = people.getFirst();
        System.out.println("Первый человек: " + firstPerson.getName());
    }
}
