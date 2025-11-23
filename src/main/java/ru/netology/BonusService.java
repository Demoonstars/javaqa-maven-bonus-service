package ru.netology;

public class BonusService {
    public int calculate(int amount, boolean registered) {
        int Percent = registered ? 3 : 1;
        int bonus = amount * Percent / 100;

        if (bonus > 500) {
            bonus = 500;
        }

        return bonus;
    }
}
