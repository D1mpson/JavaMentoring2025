package com.game.codewars_and_other;
import java.util.*;
import java.util.stream.Collectors;

public class CodeWars {
    public static int points(String[] games) {
        //implement me
        int x;
        int y;
        int total = 0;

        for (String game : games) {
            String[] parts = game.split(":");
            x = Integer.parseInt(parts[0]);
            y = Integer.parseInt(parts[1]);
            if (x > y) total += 3;
            else if (x < y) total += 0;
            else total += 1;
        }
        return total;
    }

    public static int[] map(int[] arr) {
        return Arrays.stream(arr)
                .map(x -> x *= 2)
                .toArray();

    }

    public static String findNeedle(Object[] haystack) {
        // Your code here
        for (int i = 0; i < haystack.length; i++) {
            if (haystack[i].equals("needle")) {
                return "found the needle at position " + i;
            }
        }

        return "not found";
    }

    public static String getMiddle(String word) {
        //Code goes here!
        int length = word.length();
        int middle = length / 2;

        if (length % 2 == 0) {
            return word.substring(middle - 1, middle + 1);
        } else {
            return word.substring(middle, middle + 1);
        }
    }

    public static int[] countPositivesSumNegatives(int[] input) {

        int[] output;
        int count = 0;
        int sum = 0;
        if (input == null || input.length == 0) {
            return new int[0];
        }
        for (int i : input) {
            if (i > 0) {
                count++;
            }
            if (i < 0) {
                sum = sum + i;
            }
        }
        return new int[]{count, sum};
//        {
//            if (input == null || input.length == 0) return new int[]{};
//            int count = 0, sum = 0;
//            for (int i : input) {
//                if (i > 0) count++;
//                if (i < 0) sum += i;
//            }
//            return new int[]{count, sum};
//        }
    }

    public static String fakeBin(String numberString) {
        String result = "";
        for (int i = 0; i < numberString.length(); i++) {
            int digit = Character.getNumericValue(numberString.charAt(i));
            if (digit < 5) result += "0";
            else result += "1";
        }
        return result;
//        return numberString.replaceAll("[0-4]", "0").replaceAll("[5-9]", "1");
    }

    public static String numberToString(int num) {
        return Integer.toString(num); // Return a string of the number here!
    }

    public static String order(String words) {
        if (words == null || words.length() == 0) return "";

        String[] wordsArray = words.split(" ");
        String[] result = new String[wordsArray.length];

        for (String word : wordsArray) {
            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);
                if (Character.isDigit(c)) {
                    int position = Character.getNumericValue(c);
                    result[position - 1] = word;
                    break;
                }
            }
        }

        return String.join(" ", result);
/*
        public static String order(String words) {
            String[] arr = words.split(" ");
            StringBuilder result = new StringBuilder("");
            for (int i = 0; i < 10; i++) {
                for (String s : arr) {
                    if (s.contains(String.valueOf(i))) {
                        result.append(s + " ");
                    }
                }
            }
            return result.toString().trim();
        }
*/
    }

    public static String oddOrEven(int[] array) {
        if (array == null || array.length == 0) return "even";
        int sum = 0;
        for (int i : array) {
            sum += i;
        }
        if (sum % 2 == 0) {
            return "even";
        } else {
            return "odd";
        }
//         return stream(array).sum() % 2 == 0 ? "even" : "odd";
    }

    public static int century(int number) {
        if (number % 100 == 0) {
            return number / 100;
        } else {
            return (number / 100) + 1;
        }
    }

    public static String convert(boolean b) {
        return String.valueOf(b);
    }

    public static boolean isLove(final int flower1, final int flower2) {
        if (flower1 % 2 == 0 && flower2 % 2 != 0) {
            return true;
        }
        if (flower2 % 2 == 0 && flower1 % 2 != 0) {
            return true;
        }
        return false;
        //  return flower1 % 2 != flower2 % 2;
    }

    public String dnaToRna(String dna) {
        return dna.replace("T", "U");  //Замена в стринг T на U
    }

    public static String rps(String p1, String p2) {
        if (p1.equals("scissors") && p2.equals("paper")
                || p1.equals("paper") && p2.equals("rock")
                || p1.equals("rock") && p2.equals("scissors")) return "Player 1 won!";

        if (p2.equals("scissors") && p1.equals("paper")
                || p2.equals("paper") && p1.equals("rock")
                || p2.equals("rock") && p1.equals("scissors")) return "Player 2 won!";

        return "Draw!";
    }

    public static String[] towerBuilder(int nFloors) {

        String[] result = new String[nFloors];

        for (int i = 0; i < nFloors; i++) {
            int spaces = nFloors - i - 1;
            int stars = 2 * i + 1;

            String leftSpaces = " ".repeat(spaces);
            String starsPart = "*".repeat(stars);
            String rightSpaces = " ".repeat(spaces);

            result[i] = leftSpaces + starsPart + rightSpaces;
        }

        return result; // йобаті трикутники з зірочок
    }

    public static String whoLikesIt(String... names) {
        if (names == null || names.length == 0) return "no one likes this";
        if (names.length == 1) return names[0] + " likes this";
        if (names.length == 2) return names[0] + " and " + names[1] + " like this";
        if (names.length == 3) return names[0] + ", " + names[1] + " and " + names[2] + " like this";

        if (names.length >= 4) {
            int others = names.length - 2;
            return names[0] + ", " + names[1] + " and " + others + " others like this";
        }

        return "no one likes this";
    }

    public boolean check(String sentence) {
        Set<Character> letters = new HashSet<>();

        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);

            if (Character.isLetter(c)) {
                char lowerCase = Character.toLowerCase(c);
                letters.add(lowerCase);
            }
        }
        if (letters.size() == 26) return true;

        return false;
    }

    public static int[] deleteNth(int[] elements, int maxOccurrences) {
        //Code here ;) знайти число з засиву N кількість разів

        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();


        for (int element : elements) {
            int currentCount = map.getOrDefault(element, 0);

            if (currentCount < maxOccurrences) {
                result.add(element);
                map.put(element, currentCount + 1);
            }
        }

        return result.stream().mapToInt(i -> i).toArray();
    }

    public static long findNextSquare(long sq) {
        double sqrt = Math.sqrt(sq);
        long intSqrt = (long) sqrt;

        if (intSqrt * intSqrt == sq) {
            return (intSqrt + 1) * (intSqrt + 1);
        }
        return -1;
        // return Math.sqrt(sq) % 1 != 0 ? -1 : (long)Math.pow(Math.sqrt(sq)+1,2);
    }

    public static boolean hero(int bullets, int dragons) {
        // please code here
        if (bullets / dragons >= 2) return true;
        return false;
    }

    public static boolean comp(int[] a, int[] b) {
        if (a == null || b == null) return false;
        if (a.length != b.length) return false;

        Map<Integer, Integer> countA = new HashMap<>();
        Map<Integer, Integer> countB = new HashMap<>();

        for (int x : a) {
            int square = x * x;
            countA.put(square, countA.getOrDefault(square, 0) + 1);
        }

        for (int x : b) {
            countB.put(x, countB.getOrDefault(x, 0) + 1);
        }

        return countA.equals(countB);

//        public static boolean comp(int[] a, int[] b) {
//        		if ((a == null) || (b == null)){
//        		      return false;
//        		}
//        		int[] aa = Arrays.stream(a).map(n -> n * n).toArray();
//        		Arrays.sort(aa);
//        		Arrays.sort(b);
//        		return (Arrays.equals(aa, b));
//
//        	}
    }

    static String greet(String name, String owner) {
        // Add code here
        if (name.equals(owner)) {
            return "'Hello boss'";
        }
        return "'Hello guest'";
    }

    public static String noSpace(final String x) {
        return x.replace(" ", "");
    }


    public int squareDigits(int n) {
        String result = "";
        String numStr = String.valueOf(n);

        for (int i = 0; i < numStr.length(); i++) {
            char digitChar = numStr.charAt(i);
            int digit = Character.getNumericValue(digitChar);
            int square = digit * digit;
            result += square;
        }

        return Integer.parseInt(result);
    }

    public static long sumTwoSmallestNumbers(long[] numbers) {
        Arrays.sort(numbers);
        return numbers[0] + numbers[1];
    }

    public static int[] sortArray(int[] array) {
        List<Integer> odds = new ArrayList<>();
        for (int num : array) {
            if (num % 2 != 0) {
                odds.add(num);
            }
        }

        Collections.sort(odds);

        int addIndex = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 != 0) {
                array[i] = odds.get(addIndex++);
            }
        }
        return array;
    }

    public static double findAverage(int[] array) {
        if (array == null || array.length == 0) return 0;

        double sum = 0;

        for (int num : array) {
            sum += num;
        }
        return sum / array.length;
        //return Arrays.stream(array).average().orElse(0);

    }

    public String toJadenCase(String phrase) {
        // TODO put your code below this comment
        if (phrase == null || phrase.isEmpty()) return null;
        String[] words = phrase.split(" ");

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                char firstChar = Character.toUpperCase(words[i].charAt(0));
                String result = words[i].substring(1);
                words[i] = firstChar + result;
            }
        }

        return String.join(" ", words);
    }

    public static double[] tribonacci(double[] signature, int n) {
        if (n == 0) return new double[0];
        if (n <= 3) return Arrays.copyOf(signature, n);

        List<Double> result = new ArrayList<>();

        for (double num : signature) {
            result.add(num);
        }

        while (result.size() < n) {
            double sum = 0;
            int currentSize = result.size();
            for (int i = currentSize - 3; i < currentSize; i++) {
                sum += result.get(i);
            }
            result.add(sum);
        }

        return result.stream().mapToDouble(Double::doubleValue).toArray();

    }

    public static int[][] findNeighborPairs(int[] arr, int target) {
        // твій код тут
        if (arr == null || arr.length < 2) return new int[0][0];

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] + arr[i + 1] == target) {
                result.add(new int[]{arr[i], arr[i + 1]});
            }
        }

        return result.toArray(new int[result.size()][]);
    }


    public static int[] doubleArray(int[] arr) {
        // твій код
//        if (arr == null || arr.length < 0) return new int[0]; arr.length НІКОЛИ не < 0!
        if (arr == null) return new int[0]; // або взагалі забрати цю перевірку

        List<Integer> result = new ArrayList<>();
        for (int num : arr) {
            result.add(num);
        }
        return result.stream().mapToInt(i -> i * 2).toArray();
//        return Arrays.stream(arr).map(i -> i * 2).toArray();  Масив → Stream (без копіювання)
    }

    public static int findIndex(int[] arr, int target) {
        // Твій код тут!
        if (arr == null || arr.length == 0) return -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length <= 1) return;

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static int binarySearch(int[] arr, int target) {
        // повертає індекс елемента або -1 якщо не знайдено
        if (arr == null || arr.length == 0) return -1;

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) return mid;

            if (arr[mid] > target) right = mid - 1;

            if (arr[mid] < target) left = mid + 1;

        }

        return -1;
    }

    public static void selectionSort(int[] arr) {
        // твій код тут
        for (int i = 0; i < arr.length; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    public static int sortAndFind(int[] arr, int target) {
        // використай свої методи selectionSort() і binarySearch()!

        if (arr != null && arr.length != 0) {
            selectionSort(arr);
            return binarySearch(arr, target);
        }

        return -1;
    }

    public static ArrayList<Integer> filterEven(ArrayList<Integer> input) {
        // твій код
        ArrayList<Integer> result = new ArrayList<>();
        for (int num : input) {
            if (num % 2 == 0) result.add(num);
        }
        return result;
    }

    public static List<Integer> filterEven1(List<Integer> input) {
        return input.stream()
                .filter(x -> x % 2 == 0)
                .collect(Collectors.toList());
    }

    public static void removeOdd(ArrayList<Integer> list) {
        if (list == null) return;

        for (int i = list.size() - 1; i >= 0; i--) { // Зворотний цикл!
            if (list.get(i) % 2 != 0) {
                list.remove(i);
            }
        }
    }
//    list.removeIf(num -> num % 2 != 0);

    public static void removeDuplicates(ArrayList<Integer> list) {
        if (list == null) return;

        ArrayList<Integer> result = new ArrayList<>();
        for (int num : list) {
            if (!result.contains(num)) result.add(num);
        }

        // Замінити вміст оригінального списку
        list.clear();           // Очистити оригінальний
        list.addAll(result);    // Додати унікальні елементи
    }

    /*
    Збереження: ["Діма", "+380123456789", "Мама", "+380987654321"]
                   0        1             2        3

        Щоб знайти номер Діми:
    for (int i = 0; i < list.size(); i += 2) {
          if (list.get(i).equals("Діма")) {
          String phone = list.get(i + 1);  // витягуємо наступний елемент
          break;
              }
          }
     */
    public static HashMap<String, Integer> countWords(String text) {
        // твій код
        String[] words = text.split(" ");

        HashMap<String, Integer> map = new HashMap<>();
        for (String word : words) {
            /*
            Замість if-else можна використати getOrDefault
            map.put(word, map.getOrDefault(word, 0) + 1);
             */

            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }
        return map;
    }

    public static HashMap<Integer, ArrayList<String>> groupByGrades(ArrayList<String> students) {
        // твій код
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();

        for (String student : students) {
            String[] parts = student.split(":");
            String name = parts[0];
            int grade = Integer.parseInt(parts[1]);
            if (map.containsKey(grade)) {        // ✅ Перевіряємо чи є КЛЮЧ в мапі
                map.get(grade).add(name);        // ✅ Додаємо до існуючого списку
            } else {
                ArrayList<String> list = new ArrayList<>();
                list.add(name);
                map.put(grade, list);            // ✅ Створюємо новий список
            }
        }
        return map;

    }

    public static HashMap<String, int[]> calculateInventory(ArrayList<String> purchases) {
        HashMap<String, int[]> inventory = new HashMap<>();

        for (String purchase : purchases) {
            String[] parts = purchase.split(":");
            String name = parts[0];
            int quantity = Integer.parseInt(parts[1]);
            int price = Integer.parseInt(parts[2]);

            if (inventory.containsKey(name)) {
                int[] existing = inventory.get(name);
                existing[0] += quantity;              // додати кількість
                existing[1] += quantity * price;      // додати вартість
            } else {
                inventory.put(name, new int[]{quantity, quantity * price});
            }
        }
        return inventory;
    }

    public static HashMap<String, int[]> calculateDepartmentStats(ArrayList<String> employees) {
        // int[] = {кількість_працівників, загальна_зарплата}
        // повертає мапу: відділ → [кількість, сума_зарплат]
        HashMap<String, int[]> departmentStats = new HashMap<>();

        for (String employee : employees) {
            String[] parts = employee.split(":");
            String department = parts[0];
            String name = parts[1];
            int salary = Integer.parseInt(parts[2]);

            if (departmentStats.containsKey(department)) {
                int[] stats = departmentStats.get(department);
                stats[0] += 1;
                stats[1] += salary;
            } else {
                departmentStats.put(department, new int[]{1, salary});
            }

        }
        return departmentStats;

    }

    public static HashMap<String, int[]> analyzeByCategory(ArrayList<String> sales) {
        // Повернути мапу: категорія → [загальна_кількість_товарів, загальна_сума_продажів]
        if(sales == null || sales.isEmpty()) return new HashMap<>();
        HashMap<String, int[]> categorys = new HashMap<>();

        for (String sale : sales) {
            String[] parts = sale.split(":");
            String date = parts[0];
            String category = parts[1];
            String product = parts[2];
            int quantity = Integer.parseInt(parts[3]);
            int price = Integer.parseInt(parts[4]);

            if (categorys.containsKey(category)) {
                int[] stats = categorys.get(category);
                stats[0] += quantity;
                stats[1] += quantity * price;
            }else {
                categorys.put(category, new int[]{quantity, quantity * price});
            }
        }
        return categorys;
    }

//    products.put(product, products.getOrDefault(product, 0) + quantity); (низ)
    public static HashMap<String, Integer> getTopProducts(ArrayList<String> sales) {
        if(sales == null || sales.isEmpty()) return new HashMap<>();
        HashMap<String, Integer> products = new HashMap<>();

        for (String sale : sales) {
            String[] parts = sale.split(":");
            String product = parts[2];
            int quantity = Integer.parseInt(parts[3]);

            if (products.containsKey(product)) {
                int currentQuantity = products.get(product);
                products.put(product, currentQuantity + quantity);
            } else {
                products.put(product, quantity);
            }
        }

        return products;
    }

    public static HashMap<String, HashMap<String, Integer>> salesByDate(ArrayList<String> sales) {
        // Повернути мапу: дата → {категорія → загальна_сума_за_день}
        if(sales == null || sales.isEmpty()) return new HashMap<>();
        HashMap<String, HashMap<String, Integer>> salesByDate = new HashMap<>();

        for (String sale : sales) {
            String[] parts = sale.split(":");
            String date = parts[0];
            String category = parts[1];
            String product = parts[2];
            int quantity = Integer.parseInt(parts[3]);
            int price = Integer.parseInt(parts[4]);

            if(salesByDate.containsKey(date)) {
                HashMap<String, Integer> map = salesByDate.get(date);
                map.put(category, map.getOrDefault(category, 0) + quantity * price);
            }else{
                HashMap<String, Integer> newMap = new HashMap<>();
                newMap.put(category, quantity * price);
                salesByDate.put(date, newMap); // ОБОВ'ЯЗКОВО додай до основної мапи!
            }
        }
        return salesByDate;
    }

    /*
    List<String> students = Arrays.asList(
            "Діма:22:95",
            "Аня:21:87",
            "Петро:23:92",
            "Марія:20:89"
    );
    */

    public static String generateStudentTable(List<String> students) {
        StringBuilder html = new StringBuilder("<table>\n");

        // Додай заголовки
        html.append("<tr>\n")
                .append("<th>Ім'я</th>\n")
                .append("<th>Вік</th>\n")
                .append("<th>Оцінка</th>\n")
                .append("</tr>\n");

        for (String student : students) {        // ✅ student це рядок
            String[] parts = student.split(":"); // ✅ Розбий на частини
            html.append("<tr>\n");
            for (String part : parts) {          // ✅ Перебери частини
                html.append("<td>").append(part).append("</td>\n");
            }
            html.append("</tr>\n");
        }

        html.append("</table>");
        return html.toString();
    }


    public static List<Integer> findEvenNumbers(List<Integer> numbers) {
        // Твій код з лямбдою тут
        // Використай numbers.stream().filter(...).collect(...)

        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
    }

    public static List<String> numbersToStrings(List<Integer> numbers) {
        return numbers.stream()
                .map(n -> "Number: " + n)  // Лямбда: як перетворити число в рядок?
                .collect(Collectors.toList());
    }

    public static List<String> processNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)   // Крок 1: парні
                .map(n -> n * 2)      // Крок 2: помножити на 2
                .map(n -> "Result: " + n)      // Крок 3: в рядок з префіксом
                .collect(Collectors.toList());
    }

    public static Optional<String> findTopStudent(List<String> students) {
        return students.stream()
                .map(x -> x.split(":"))          // Перетворити в оцінку
                .max(Comparator.comparing(x -> Integer.parseInt(x[2])))          // Знайти максимум
                .map(x -> x[0]);         // Повернути назад до формату студента
        //Поверне Імʼя в кого максимальна оцінка
    }

    public static Optional<String> findTopStudent1(List<String> students) {
        return students.stream()
                .max(Comparator.comparing(student ->
                        Integer.parseInt(student.split(":")[2])
                ));  // поверне "Імʼя:Предмен:Оцінка"
    }

    public static Map<String, List<String>> groupBySubject(List<String> students) {
        return students.stream()
                .collect(Collectors.groupingBy(x -> {
                    String[] parts = x.split(":");
                    return parts[1];
                })); // Як витягти предмет?

        // return students.stream().collect(Collectors.groupingBy(x -> x.split(":")[1]));
    }

    public static Map<String, Double> averageGradeBySubject(List<String> students) {
        return students.stream()
                .collect(Collectors.groupingBy(
                        x -> x.split(":")[1],
                                Collectors.averagingDouble(
                                        x -> Double.parseDouble(x.split(":")[2])
                                )
                ));
    }

    public static int findMax(int[] array) {
        if(array == null || array.length == 0) return Integer.MIN_VALUE;
        int max = array[0];
        for (int i = 0; i < array.length; i++) {
            if(array[i] > max) max = array[i];
        }
        return max;
    }

    public static String reverseString(String str) {
        // твій код тут
        if(str == null || str.isEmpty()) return str;
        return new StringBuilder(str).reverse().toString();
    }

    public static int countVowels(String str) {
        // твій код тут
        if(str == null || str.isEmpty()) return 0;

        int countVowels = 0;
        str = str.toLowerCase();
        String result = str.replaceAll("[bcdfghjklmnpqrstvwxyz]", "");
        countVowels = result.length();
        return countVowels;

    }

    public static boolean isPalindrome(String str) {
        // твій код тут
        if(str == null || str.isEmpty()) return false;
        str = str.toLowerCase().replaceAll(" ", "");
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }else {
                left++;
                right--;
            }
        }
        return true;
    }

    public static long factorial(int n) {
        // твій код тут
        if (n == 0) return 1;
        if (n == 1) return 1;
        return n * factorial(n - 1);
    }

    public static int findSecondLargest(int[] array) {
        if (array == null || array.length < 2) return Integer.MIN_VALUE;

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int num : array) {
            if (num > max) {
                secondMax = max;  // старий максимум стає другим
                max = num;        // новий максимум
            } else if (num > secondMax && num != max) {
                secondMax = num;  // новий другий максимум
            }
        }

        return (secondMax == Integer.MIN_VALUE) ? Integer.MIN_VALUE : secondMax;
    }

    public static int[] removeDuplicates(int[] array) {
        // твій код тут
        return Arrays.stream(array).distinct().toArray();
    }

    public static boolean areAnagrams(String str1, String str2) {
        // твій код тут
        if (str1 == null || str2 == null) return false;
        str1 = str1.toLowerCase().replaceAll("\\s", "");
        str2 = str2.toLowerCase().replaceAll("\\s", "");

        char[] chars1 = str1.toCharArray();
        char[] chars2 = str2.toCharArray();
        Arrays.sort(chars1);
        Arrays.sort(chars2);

        return Arrays.equals(chars1, chars2);


    }

    public static int fibonacci(int n) {
        if (n < 0) return -1;
        if (n == 0) return 0;
        if (n == 1) return 1;

        int fib = 1;      // fibonacci(1)
        int prevFib = 0;  // fibonacci(0)

        for (int i = 2; i <= n; i++) {  // увага: i <= n
            int temp = fib;
            fib += prevFib;
            prevFib = temp;
        }
        return fib;
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;  // числа <= 1 не є простими
        if (n == 2) return true;   // 2 - єдине парне просте число
        if (n % 2 == 0) return false;  // інші парні числа не прості

        // Перевіряємо непарні дільники до √n
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;  // знайшли дільник
            }
        }
        return true;  // не знайшли дільників - число просте
    }






}
