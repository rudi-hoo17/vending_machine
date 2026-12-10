package model;

import java.util.Scanner;

public class CardAcceptor implements PaymentAcceptor{
    private int amount;

    public CardAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
        }


    @Override
    public void acceptPayment() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите номер карты. Внимание! Номер карты должен составлять ровно 16 чисел.");
        String cardNumber = scanner.nextLine();

        System.out.println("Введите одноразовый пароль. Внимание! Пароль не может быть меньшк нуля.");
        String password = scanner.nextLine();


        if (cardNumber.length() == 16 && password.length() > 0) {
            amount += 10;
            System.out.println("Оплата картой прошла успешно. Баланс пополнен на 10.");
        } else {
            System.out.println("Ошибка данных карты.");
        }
    }
    }

