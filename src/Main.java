import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner sc = new Scanner(System.in);

    //Задача 1. «Нормализатор ФИО»
    public static String[] trimAndSplitAndLowerCase(String text) {
        return text.toLowerCase().trim().split("\s+");

    }


    //Задача 1. «Нормализатор ФИО»
    public static String toUC(String text) {
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    //Задача 1. «Нормализатор ФИО»
    public static String formatFIO(String fio) {
        String[] words = trimAndSplitAndLowerCase(fio);

        for (int i = 0; i < words.length; i++) {
            words[i] = toUC(words[i]);

            if (words.length > 0) {
                String temp = words[0];
                words[0] = words[1];
                words[1] = temp;
            }
            words[i] = toUC(words[i]);

        }

        return String.join(" ", words);
    }

    //Задача 2. «Санитар строки»
    public static String sanitarStroki(String text) {
        String result = text.replaceAll("[!0-9_-]", "");

        result = result.replaceAll("\\s+", " ");

        while (result.startsWith(" ") || result.startsWith("-") || result.startsWith("_")) {
            result = result.substring(1);
        }

        while (result.endsWith(" ") || result.endsWith("-") || result.endsWith("_")) {
            result = result.substring(0, result.length() - 1);
        }

        return result;
    }

    //Задача 3. «Парсер цены»
    public static double parcePrice(String word) {
        String result = word.replaceAll("[a-zA-Z\\s$:]", "");
        result = result.replaceAll(",", "");

        return Double.parseDouble(result);
    }

    //Задача 5. «Сжатие повторов (RLE light)»
    public static String rleLight(String text) {
        StringBuilder result = new StringBuilder();
        int count = 0;
        char currentChar = text.charAt(0);

        for (int i = 0; i < text.length(); i++) {
            char nextChar = text.charAt(i);
            if (nextChar == currentChar) count++;
            else {
                result.append(currentChar);
                if (count > 1) result.append(count);

                currentChar = nextChar;
                count = 1;
            }
        }

        result.append(currentChar);
        if (count > 1) result.append(count);

        return result.toString();
    }

    //Рекурсия¶
    //1. «Сумма цифр числа»
    public static int sumDigits(int n) {
        if (n < 10) return n;

        return sumDigits(n / 10) + (n % 10);

    }

    //2. «Разворот строки»
    public static String reverse(String s) {
        if (s == null) return null;
        if (s.length() <= 1) return s;

        return reverse(s.substring(1)) + s.charAt(0);


    }

    //Задача 1. «Оценка по шкале ECTS»
    public static String ectsGrade(int score) {

        if (score > 100 || score <= 0) throw new IllegalArgumentException("Invalid");

        int bucket = score / 10;


        switch (bucket) {
            case 10:
                return "A";
            case 9:
                return "A";

            case 8:
                return "B";

            case 7:
                return "C";

            case 6:
                return "D";

            case 5:
                return "E";

            default:
                return "F";

        }
    }

    //Задача 2. «Switch-выражение»
    public static int daysInMonth(int month, boolean leap) {
        int day = switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> {
                yield 31;
            }

            case 4, 6, 9, 11 -> {
                yield 30;
            }
            case 2 -> (leap ? 29 : 28);
            default -> -1;
        };

        return day;

    }

    public static void main(String[] args) {
        String text = "12414124253fsdf";

        System.out.println(text.matches("[1-9][a-z]+"));

        /*String str = "Test string for split";
        String[] words = str.split(" ");

        for (String word : words)
            System.out.println(word);

        Pattern p = Pattern.compile(" +- +");
        Matcher matcher = p.matcher("test - string    - test");

        while (matcher.find()) {
            System.out.println(matcher.start() + "-" + matcher.end());
        }*/

        /*Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int maxLength = 0;
        String num = "";
        Pattern p = Pattern.compile("[0-9]+");

        Matcher matcher = p.matcher(str);

        while (matcher.find()) {
            if (maxLength < matcher.end()- matcher.start()){
                maxLength = matcher.end()- matcher.start();
                num = matcher.group();
            }

        }
        System.out.println(maxLength + " " + num);*/

        System.out.println(formatFIO("    диНАР шАРАфутДИнов      иХСАНОВИЧ"));
        System.out.println(sanitarStroki("__ Привет!!!         мир --- "));
        System.out.println(parcePrice("Price: 2 228.40"));
        System.out.println(rleLight("aaaaabbbcdddd"));
        System.out.println(sumDigits(12345));
        System.out.println(reverse("Java"));
        System.out.println(ectsGrade(40));
        System.out.println(daysInMonth(11, true));
    }
}