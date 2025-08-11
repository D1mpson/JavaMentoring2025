package com.game.codewars_and_other;

/*
public class Main {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Анна", 25, "anna@gmail.com"),
                new Person("Богдан", 30, "bogdan@yahoo.com"),
                new Person("Віктор", 22, "viktor@gmail.com"),
                new Person("Ганна", 28, "hanna@gmail.com"),
                new Person("Дмитро", 35, "dmytro@yahoo.com"),
                new Person("Елена", 24, "elena@outlook.com")
        );

        // Тут будемо писати завдання
        people.stream().filter(person -> person.getAge() > 25)
                .forEach(System.out::println);

        people.stream().filter(person -> person.getEmail().contains("@gmail.com"))
                .forEach(System.out::println);

        people.stream().filter(person -> person.getName().length() > 5)
                .forEach(System.out::println);

        //***********************************************************************************************


        List<String> names = people.stream()
                .map(person -> person.getName())
                .collect(Collectors.toList());
        System.out.println("Імена: " + names);

        List<String> upperNames = people.stream()
                .map(person -> person.getName().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Великі імена: " + upperNames);

        List<Integer> ages = people.stream()
                .map(person -> person.getAge())
                .collect(Collectors.toList());
        System.out.println("Віки: " + ages);

        List<String> formatted = people.stream()
                .map(person -> person.getName() + " (" + person.getAge() + " років)")
                .collect(Collectors.toList());
        System.out.println("Форматовано: " + formatted);

        //***********************************************************************************************

        List<String> sortedNames = people.stream()
                .filter(person -> person.getAge() > 25)
                .map(person -> person.getName())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Відсортовані імена >25: " + sortedNames);

        List<Person> youngest = people.stream()
                .filter(person -> person.getEmail().contains("gmail"))
                .sorted(Comparator.comparing(Person::getAge))
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("3 наймолодших з gmail: " + youngest);

        double averageAge = people.stream()
                .filter(person -> person.getEmail().contains("yahoo"))
                .mapToInt(Person::getAge)
                .average()
                .orElse(0.0);
        System.out.println("Середній вік yahoo користувачів: " + averageAge);

        boolean hasYoung = people.stream()
                .anyMatch(person -> person.getAge() < 20);
        System.out.println("Є хтось молодше 20: " + hasYoung);

        //***********************************************************************************************

        Map<String, List<Person>> groupedByDomain = people.stream()
                .collect(Collectors.groupingBy(person -> {
                    String email = person.getEmail();
                    if (email.contains("gmail")) return "Gmail";
                    if (email.contains("yahoo")) return "Yahoo";
                    return "Інші";
                }));

        System.out.println("Групування за доменами:");
        groupedByDomain.forEach((domain, persons) -> {
            System.out.println(domain + ": " + persons.size() + " осіб");
        });

        Map<String, List<Person>> groupedByDomain = people.stream()
                .collect(Collectors.groupingBy(person -> {
                    String email = person.getEmail();
                    if (email.contains("gmail")) return "Gmail";
                    if (email.contains("yahoo")) return "Yahoo";
                    if (email.contains("outlook")) return "Outlook";
                    return "Other";
                }));
        System.out.println("Групування");
        groupedByDomain.forEach((domain, persons) -> {
            System.out.println(domain + ": " + persons.size() + " осіб");
        });
    }
}
*/