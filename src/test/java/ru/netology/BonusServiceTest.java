package ru.netology;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class BonusServiceTest {

    @Test
    public void shouldCalculateForRegisteredAndUnderLimit() {
        BonusService service = new BonusService();

        int amount = 1000;
        boolean registered = true;
        int expected = 30;

        int actual = service.calculate(amount, registered);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateForRegisteredAndOverLimit() {
        BonusService service = new BonusService();

        int amount = 1_000_000;
        boolean registered = true;
        int expected = 500;

        int actual = service.calculate(amount, registered);

        Assertions.assertEquals(expected, actual);
    }
}
