import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String action = scanner.nextLine();
        String[] parts = action.split(" ");
        if (parts.length < 3) {
            throw new Exception("Cтрока не является математической операцией");
        }
        if (parts.length > 3) {
            throw new Exception("Формат математической операции не удовлетворяет заданию - два операнда и один оператор (+, -, /, *)");
            }


        int num1 = Integer.parseInt(parts[0]);
        String operation = parts[1];
        int num2 = Integer.parseInt(parts[2]);
        int result = 0;
         {
            if (num1 < 1 || num2 > 10 || num1 > 10 || num2 <1 ) {
                throw new Exception("Числа должны быть от 1 до 10 включительно");
            }
        }
        if (Objects.equals(operation, "+") || Objects.equals(operation, "-") || Objects.equals(operation, "*") || Objects.equals(operation, "/")) {
            switch (operation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":

                        result = num1 / num2;


                    break;
                default:
                    throw new Exception("Операция не поддерживается");

            }
        } else {
            throw new Exception("Cтрока не является математической операцией");
        }


        scanner.close();
        System.out.println(result);
    }

    }