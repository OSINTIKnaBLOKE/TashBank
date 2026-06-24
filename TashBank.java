package inum;

import java.util.Scanner;

public class TashBank{
    private static final String NAME_COMPANY = "TASHBANK";
    private double balance = 1000.0;
    private double[] history = new double[5];
    private int historyIndex = 0;

    static void main(String[] args) {
        TashBank bank = new TashBank();
        Scanner scanner = new Scanner(System.in);
        boolean isActive = true;
        System.out.println("Добро пожаловать в банк " + NAME_COMPANY);


        transactionStatus status = transactionStatus.SUCCESS; // операция прошла успешно
        transactionStatus status1 = transactionStatus.INSUFFICIENT_FIND; // недостаточно средств
        transactionStatus status2 = transactionStatus.INVALID_AMOUNT; // неверное сумма
        transactionStatus status3 = transactionStatus.LIMIT_EXCEEDED; // Превышен лимит на разовое снятие

        while (isActive){
            System.out.println("=== TASHBANK ===");
            String minu = """
                    Введите команду для действия
                    1 Посмотреть баланс
                    2 Пополнить счет
                    3 Снять наличные
                    4 История последний транзакций
                    5 Выход из приложения
                    """;

            System.out.println(minu);
            int input = scanner.nextInt();

            switch (input){
                case 1: // Баланс
                    System.out.println(bank.getBalance());
                    break;
                case 2: // Пополнение
                    System.out.print("Пополнить на  ");
                    double depositAmount = scanner.nextDouble();
                    transactionStatus result = bank.deposit(depositAmount);
                    if(result == transactionStatus.SUCCESS){
                        System.out.println("Баланс успешно пополнен!");
                    }
                    else {
                        System.out.println("Ошибка поплнения: " + result);
                    }
                    break;
                case 3: // Снятие
                    System.out.print("Введите сумму для снятия ");
                    double withdrawAmount = scanner.nextDouble();
                    transactionStatus result1 = bank.withDraw(withdrawAmount);
                    if(result1 == transactionStatus.SUCCESS){
                        System.out.println("Деньги успешно списаны ");
                    }
                    else {
                        System.out.println("Ошибка снятия средств " + result1);
                    }
                    break;
                case 4: // История
                    System.out.println("Всего операций " + bank.historyIndex);
                    for (int i = 0; i < bank.history.length; i++) {
                        System.out.println(bank.history[i]);
                    }
                    break;
                case 5: // Выход
                    isActive = false;
                    break;
                default:
                    System.out.println("неизвестная команда");
                    break;
            }
        }
    }
    private void serBalance(double balance){
        this.balance = balance;
    }
    public double getBalance(){
        return balance;
    }
    public transactionStatus deposit(double amount){
        if(amount <= 0){
            return transactionStatus.INVALID_AMOUNT;
        }
        if (amount > 50_000){
            return transactionStatus.LIMIT_EXCEEDED;
        }

        this.balance += amount;

        this.history[this.historyIndex] = amount;
        this.historyIndex++;
        if(this.historyIndex >= this.history.length){
            this.historyIndex = 0;
        }
        return transactionStatus.SUCCESS;
    }
    public transactionStatus withDraw(double amount){
        if(amount < 0){
            return transactionStatus.INVALID_AMOUNT;
        }
        if(amount > this.balance){
            return transactionStatus.INSUFFICIENT_FIND;
        }

        this.balance -= amount;
        this.history[this.historyIndex] = -amount;
        this.historyIndex++;
        if(this.historyIndex >= this.history.length){
            this.historyIndex = 0;
        }

        return transactionStatus.SUCCESS;
    }
}
