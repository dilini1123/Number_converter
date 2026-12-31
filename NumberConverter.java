import java.util.*;

class NumberConverter {

    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace();
        }
    }

    public static void printMenu() {
        System.out.println("\n\n\n\t\t\t\t\t __   ______             __");
        System.out.println("\t\t\t\t\t|  \\ /      \\           |  \\");
        System.out.println("\t\t\t\t\t \\$$|  $$$$$$\\  ______  | $$  _______");
        System.out.println("\t\t\t\t\t|  \\| $$   \\$$ |      \\ | $$ /       \\");
        System.out.println("\t\t\t\t\t| $$| $$        \\$$$$$$\\| $$|  $$$$$$$");
        System.out.println("\t\t\t\t\t| $$| $$   __  /      $$| $$| $$");
        System.out.println("\t\t\t\t\t| $$| $$__/  \\|  $$$$$$$| $$| $$_____");
        System.out.println("\t\t\t\t\t| $$ \\$$    $$ \\$$    $$| $$ \\$$     \\");
        System.out.println("\t\t\t\t\t \\$$  \\$$$$$$   \\$$$$$$$ \\$$  \\$$$$$$$");
        System.out.println("\n   _   _                       _                        _____                                         _");
        System.out.println("  | \\ | |                     | |                      / ____|                                       | |");
        System.out.println("  |  \\| |  _   _   _ __ ___   | |__     ___   _ __    | |        ___    _ __   __   __   ___   _ __  | |_    ___   _ __");
        System.out.println("  | . ` | | | | | | '_ ` _ \\  | '_ \\   / _ \\ | '__|   | |       / _ \\  | '_ \\  \\ \\ / /  / _ \\ | '__| | __|  / _ \\ | '__|");
        System.out.println("  | |\\  | | |_| | | | | | | | | |_) | |  __/ | |      | |____  | (_) | | | | |  \\ V /  |  __/ | |    | |_  |  __/ | |");
        System.out.println("  |_| \\_|  \\__,_| |_| |_| |_| |_.__/   \\___| |_|       \\_____|  \\___/  |_| |_|   \\_/    \\___| |_|     \\__|  \\___| |_|");
        System.out.println("\n===========================================================================================================================");
        System.out.println("\n\n\n\t[01] Decimal Converter");
        System.out.println("\n\t[02] Binary Converter");
        System.out.println("\n\t[03] Octal Converter");
        System.out.println("\n\t[04] Hexadecimal Converter");
        System.out.println("\n\t[05] Roman Number Converter");
        System.out.print("\n\nEnter Option -> ");
    }

    public static boolean askGoHome(Scanner input) {
        System.out.print("\n\nDo you want to go to homepage (Y/N)-> ");
        char c = input.next().charAt(0);
        return c == 'Y' || c == 'y';
    }

    public static boolean isValidBaseNumber(int num, int maxDigit) {
        if (num < 0) {
            return false;
        }
        if (num == 0) {
            return true;
        }
        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            if (digit > maxDigit) {
                return false;
            }
            temp /= 10;
        }
        return true;
    }

    public static String decimalToBinary(int num) {
              if (num == 0) {
            return "0";
        }
        String binary = "";
        int temp = num;
        while (temp > 0) {
            binary = (temp % 2) + binary;
            temp /= 2;
        }
        return binary;
    }

    public static String decimalToOctal(int num) { 
        if (num == 0) {
            return "0";
        }
        String octal = "";
        int temp = num;
        while (temp > 0) {
            octal = (temp % 8) + octal;
            temp /= 8;
        }
        return octal;
    }

    public static String decimalToHex(int num) {
        if (num == 0) {
            return "0";
        }
        String hex = "";
        int temp = num;
        while (temp > 0) {
            int rem = temp % 16;
            if (rem < 10) {
                hex = rem + hex;
            } else {
                hex = (char) (rem + 55) + hex;
            }
            temp /= 16;
        }
        return hex;
    }

    public static int binaryToDecimal(int binaryNumber) {
        int decimal = 0;
        int base = 1;
        int temp = binaryNumber;
        while (temp > 0) {
            int rem = temp % 10;
            decimal += rem * base;
            base *= 2;
            temp /= 10;
        }
        return decimal;
    }

    public static int octalToDecimal(int octalNumber) {
        int decimal = 0;
        int base = 1;
        int temp = octalNumber;
        while (temp > 0) {
            int rem = temp % 10;
            decimal += rem * base;
            base *= 8;
            temp /= 10;
        }
        return decimal;
    }

    public static int hexToDecimal(String hex) {
        int decimal = 0;
        int base = 1;
        for (int i = hex.length() - 1; i >= 0; i--) {
            char c = hex.charAt(i);
            int digit;
            if (c >= '0' && c <= '9') {
                digit = c - '0';
            } else if (c >= 'A' && c <= 'F') {
                digit = c - 'A' + 10;
            } else if (c >= 'a' && c <= 'f') {
                digit = c - 'a' + 10;
            } else {
                return -1;
            }
            decimal += digit * base;
            base *= 16;
        }
        return decimal;
    }

    public static String decimalToRoman(int num) {
        String roman = "";
        int temp = num;
        while (temp >= 1000) { roman += "M"; temp -= 1000; }
        while (temp >= 900)  { roman += "CM"; temp -= 900; }
        while (temp >= 500)  { roman += "D"; temp -= 500; }
        while (temp >= 400)  { roman += "CD"; temp -= 400; }
        while (temp >= 100)  { roman += "C"; temp -= 100; }
        while (temp >= 90)   { roman += "XC"; temp -= 90; }
        while (temp >= 50)   { roman += "L"; temp -= 50; }
        while (temp >= 40)   { roman += "XL"; temp -= 40; }
        while (temp >= 10)   { roman += "X"; temp -= 10; }
        while (temp >= 9)    { roman += "IX"; temp -= 9; }
        while (temp >= 5)    { roman += "V"; temp -= 5; }
        while (temp >= 4)    { roman += "IV"; temp -= 4; }
        while (temp >= 1)    { roman += "I"; temp -= 1; }
        return roman;
    }

    public static int romanToDecimal(String roman) {
        int decimal = 0;
        for (int i = 0; i < roman.length(); i++) {
            char ch = roman.charAt(i);
            switch (ch) {
                case 'M':
                    decimal += 1000;
                    break;
                case 'D':
                    decimal += 500;
                    break;
                case 'C':
                    if (i < roman.length() - 1 && (roman.charAt(i + 1) == 'D' || roman.charAt(i + 1) == 'M')) {
                        decimal -= 100;
                    } else {
                        decimal += 100;
                    }
                    break;
                case 'L':
                    decimal += 50;
                    break;
                case 'X':
                    if (i < roman.length() - 1 && (roman.charAt(i + 1) == 'L' || roman.charAt(i + 1) == 'C' || roman.charAt(i + 1) == 'M')) {
                        decimal -= 10;
                    } else {
                        decimal += 10;
                    }
                    break;
                case 'V':
                    decimal += 5;
                    break;
                case 'I':
                    if (i < roman.length() - 1 && (roman.charAt(i + 1) == 'V' || roman.charAt(i + 1) == 'X' || roman.charAt(i + 1) == 'L' || roman.charAt(i + 1) == 'C' || roman.charAt(i + 1) == 'D' || roman.charAt(i + 1) == 'M')) {
                        decimal -= 1;
                    } else {
                        decimal += 1;
                    }
                    break;
                default:
                    return -1;
            }
        }
        return decimal;
    }

    public static boolean runDecimalConverter(Scanner input) {
        while (true) {
            clearConsole();
            System.out.println("+-------------------------------------------+");
            System.out.println("|            Decimal Converter              |");
            System.out.println("+-------------------------------------------+");
            System.out.print("\n\nEnter an Decimal number: ");
            int decimal = input.nextInt();
            if (!isValidBaseNumber(decimal, 9)) {
                System.out.println("\tInvalid input...");
                System.out.print("\nDo you want to input number again (Y/N) -> ");
                char retry = input.next().charAt(0);
                if (retry == 'Y' || retry == 'y') {
                    continue;
                }
                return true;
            }
            System.out.println("\n\tBinary number: " + decimalToBinary(decimal));
            System.out.println("\tOctal number: " + decimalToOctal(decimal));
            System.out.println("\tHexadecimal number: " + decimalToHex(decimal));
            return askGoHome(input);
        }
    }

    public static boolean runBinaryConverter(Scanner input) {
        while (true) {
            clearConsole();
            System.out.println("+-------------------------------------------+");
            System.out.println("|            Binary Converter               |");
            System.out.println("+-------------------------------------------+");
            System.out.print("\n\nEnter an Binary number: ");
            int binaryNumber = input.nextInt();
            if (!isValidBaseNumber(binaryNumber, 1)) {
                System.out.println("\tInvalid input...");
                System.out.print("\nDo you want to input number again (Y/N) -> ");
                char retry = input.next().charAt(0);
                if (retry == 'Y' || retry == 'y') {
                    continue;
                }
                return true;
            }
            int decimal = binaryToDecimal(binaryNumber);
            System.out.println("\n\tDecimal Number: " + decimal);
            System.out.println("\tOctal number: " + decimalToOctal(decimal));
            System.out.println("\tHexadecimal number: " + decimalToHex(decimal));
            return askGoHome(input);
        }
    }

    public static boolean runOctalConverter(Scanner input) {
        while (true) {
            clearConsole();
            System.out.println("+-------------------------------------------+");
            System.out.println("|              Octal Converter              |");
            System.out.println("+-------------------------------------------+");
            System.out.print("\n\nEnter an Octal number: ");
            int octal = input.nextInt();
            if (!isValidBaseNumber(octal, 7)) {
                System.out.println("\tInvalid input...");
                System.out.print("\nDo you want to input number again (Y/N) -> ");
                char retry = input.next().charAt(0);
                if (retry == 'Y' || retry == 'y') {
                    continue;
                }
                return true;
            }
            int decimal = octalToDecimal(octal);
            System.out.println("\n\tDecimal Number: " + decimal);
            System.out.println("\tBinary Number: " + decimalToBinary(decimal));
            System.out.println("\tHexadecimal Number: " + decimalToHex(decimal));
            return askGoHome(input);
        }
    }

    public static boolean runHexConverter(Scanner input) {
        while (true) {
            clearConsole();
            System.out.println("+-------------------------------------------+");
            System.out.println("|            HexaDecimal Converter          |");
            System.out.println("+-------------------------------------------+");
            System.out.print("\n\nEnter an HexaDecimal number : ");
            String hex = input.next();
            int decimal = hexToDecimal(hex);
            if (decimal < 0) {
                System.out.println("\tInvalid input...");
                System.out.print("\nDo you want to input number again (Y/N) -> ");
                char retry = input.next().charAt(0);
                if (retry == 'Y' || retry == 'y') {
                    continue;
                }
                return true;
            }
            System.out.println("\n\tDecimal Number: " + decimal);
            System.out.println("\tBinary Number: " + decimalToBinary(decimal));
            System.out.println("\tOctal Number: " + decimalToOctal(decimal));
            return askGoHome(input);
        }
    }

    public static boolean runRomanConverter(Scanner input) {
        clearConsole();
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("|                     Roman Number Converter                   |");
        System.out.println("+--------------------------------------------------------------+");
        System.out.println("\n\n\t[01] Decimal Number to Roman Number Converter");
        System.out.println("\n\t[02] Roman Number to Decimal Number Converter");
        System.out.print("\n\nEnter an option -> ");
        int option2 = input.nextInt();
        switch (option2) {
            case 1:
                while (true) {
                    clearConsole();
                    System.out.println("+------------------------------------------------------------------+");
                    System.out.println("|            Decimal Number to Roman Number Converter              |");
                    System.out.println("+------------------------------------------------------------------+");
                    System.out.print("\n\nEnter an Decimal number: ");
                    int num = input.nextInt();
                    if (num > 0) {
                        System.out.println("\n\tRoman numeral: " + decimalToRoman(num));
                        return askGoHome(input);
                    } else {
                        System.out.println("\tInvalid input...");
                        System.out.print("\nDo you want to input number again (Y/N) -> ");
                        char retry = input.next().charAt(0);
                        if (retry == 'Y' || retry == 'y') {
                            continue;
                        }
                        return true;
                    }
                }
            case 2:
                while (true) {
                    clearConsole();
                    System.out.println("+------------------------------------------------------------------+");
                    System.out.println("|            Roman Number to Decimal Number Converter              |");
                    System.out.println("+------------------------------------------------------------------+");
                    System.out.print("\n\nEnter an Roman number: ");
                    String roman = input.next().toUpperCase();

                    int decimal = romanToDecimal(roman);
                    if (decimal <= 0) {
                        System.out.println("\tInvalid Roman numeral!");
                        System.out.print("\nDo you want to input number again (Y/N) -> ");
                        char retry = input.next().charAt(0);
                        if (retry == 'Y' || retry == 'y') {
                            continue;
                        }
                        return true;
                    }
                    System.out.println("\n\tDecimal number: " + decimal);
                    return askGoHome(input);
                }
            default:
                return true;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        L1: do {
            clearConsole();
            printMenu();
            int option = input.nextInt();
            boolean goHome = true;
            switch (option) {
                case 1:
                    goHome = runDecimalConverter(input);
                    break;
                case 2:
                    goHome = runBinaryConverter(input);
                    break;
                case 3:
                    goHome = runOctalConverter(input);
                    break;
                case 4:
                    goHome = runHexConverter(input);
                    break;
                case 5:
                    goHome = runRomanConverter(input);
                    break;
                default:
                    continue L1;
            }
            if (!goHome) {
                break L1;
            }
        } while (true);
    }
}
