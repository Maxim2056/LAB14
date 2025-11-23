package L143;

public class Main {
    public static void main(String[] args) {
        MyArrayList<String> countries = new MyArrayList<>();

        countries.add("Германия");
        countries.add("Франция");
        countries.add("Испания");
        countries.add(1, "Италия");

        System.out.println("Элемент по индексу 1: " + countries.get(1));

        countries.set(1, "Дания");
        System.out.println("Размер списка: " + countries.size());

        for (String country : countries) {
            System.out.println(country);
        }

        if (countries.contains("Германия")) {
            System.out.println("Список содержит Германию.");
        }

        countries.remove("Германия");
        countries.remove(0);

        Object[] array = countries.toArray();
        System.out.println("\nПреобразованный массив:");
        for (Object obj : array) {
            System.out.println(obj);
        }

        // Тест с Person
        MyArrayList<Person> people = new MyArrayList<>();
        people.add(new Person("Mike"));
        people.add(new Person("Tom"));
        people.add(new Person("Nick"));

        System.out.println("\nСписок людей:");
        for (Person p : people) {
            System.out.println(p.getName());
        }

        people.remove(1);
        System.out.println("\nПосле удаления второго:");
        for (Person p : people) {
            System.out.println(p.getName());
        }
    }
}