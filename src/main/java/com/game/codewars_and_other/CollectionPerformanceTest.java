package com.game.codewars_and_other;

import java.util.*;
import java.util.stream.IntStream;

public class CollectionPerformanceTest {
    public static void main(String[] args) {
//        testListPerformance();
//        testSetPerformance();
        testMapPerformance();
    }

    public static void testListPerformance() {
        List<Integer> linkedList = new LinkedList<>();
        List<Integer> arrayList = new ArrayList<>();


        IntStream.range(0, 10000).
                forEach(i -> linkedList.add(0, i));

        long start = System.currentTimeMillis();

        for (int i = 0; i < 10000; i++) {
            int randomIndex = (int) (Math.random() * linkedList.size());
            linkedList.get(randomIndex);
        }

        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Час виконання: " + time);


        IntStream.range(0, 10000)
                .forEach(a -> arrayList.add(0, a));

        long start1 = System.currentTimeMillis();

        IntStream.range(0, 10000).forEach(i -> {
            int randomIndex = (int) (Math.random() * arrayList.size());
            arrayList.get(randomIndex);
        });

        long end1 = System.currentTimeMillis();
        long time1 = end1 - start1;
        System.out.println("Час виконання: " + time1);
    }

    public static void testSetPerformance() {
        Set<Integer> hashSet = new HashSet<>();
        Set<Integer> treeSet = new TreeSet<>();
        Set<Integer> linkedHashSet = new LinkedHashSet<>();

        // 1. Підготовка - додаємо 10000 елементів в кожен Set
        IntStream.range(0, 10000)
                .forEach(i -> {
                    hashSet.add(i);
                    treeSet.add(i);
                    linkedHashSet.add(i);
                });

        // 2. Тестуємо швидкість пошуку
        // Завдання: знайдіть 10000 випадкових елементів в кожному Set
        // Використайте contains() метод

        // Ваш код для тестування HashSet:
        long start = System.currentTimeMillis();
        IntStream.range(0, 10000)
                .forEach(i-> {
                    int randomElement= (int) (Math.random() * hashSet.size());
                    hashSet.contains(randomElement);

                });
        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Час виконання: " + time);


        // Ваш код для тестування TreeSet:
        long start2 = System.currentTimeMillis();
        IntStream.range(0, 10000)
                .forEach(i-> {
                    int randomElement= (int) (Math.random() * treeSet.size());
                    treeSet.contains(randomElement);

                });
        long end2 = System.currentTimeMillis();
        long time2 = end2 - start2;
        System.out.println("Час виконання: " + time2);



        // Ваш код для тестування LinkedHashSet:
        long start3 = System.currentTimeMillis();
        IntStream.range(0, 10000)
                .forEach(i-> {
                    int randomElement= (int) (Math.random() * linkedHashSet.size());
                    linkedHashSet.contains(randomElement);

                });
        long end3 = System.currentTimeMillis();
        long time3 = end3 - start3;
        System.out.println("Час виконання: " + time3);

    }

    public static void testMapPerformance() {
        Map<Integer, String> hashMap = new HashMap<>();
        Map<Integer, String> treeMap = new TreeMap<>();
        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();

        // Підготовка - додаємо 10000 пар ключ-значення
        IntStream.range(0, 10000)
                .forEach(i -> {
                    String value = "value" + i;
                    hashMap.put(i, value);
                    treeMap.put(i, value);
                    linkedHashMap.put(i, value);
                });

        // Тестуємо швидкість пошуку за ключем
        // Використайте get(key) для випадкових ключів

        // Напишіть тести для всіх трьох Map'ів:
        long start = System.currentTimeMillis();
        IntStream.range(0, 10000)
                .forEach(i-> {
                    int randomElement= (int) (Math.random() * hashMap.size());
                    hashMap.get(randomElement);

                });
        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Час виконання: " + time);


        // Ваш код для тестування TreeSet:
        long start2 = System.currentTimeMillis();
        IntStream.range(0, 10000)
                .forEach(i-> {
                    int randomElement= (int) (Math.random() * treeMap.size());
                    treeMap.get(randomElement);

                });
        long end2 = System.currentTimeMillis();
        long time2 = end2 - start2;
        System.out.println("Час виконання: " + time2);



        // Ваш код для тестування LinkedHashSet:
        long start3 = System.currentTimeMillis();
        IntStream.range(0, 10000)
                .forEach(i-> {
                    int randomElement= (int) (Math.random() * linkedHashMap.size());
                    linkedHashMap.get(randomElement);

                });
        long end3 = System.currentTimeMillis();
        long time3 = end3 - start3;
        System.out.println("Час виконання: " + time3);

    }
}
