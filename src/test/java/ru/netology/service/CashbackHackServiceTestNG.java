package ru.netology.service;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CashbackHackServiceTestNG {

    private CashbackHackService service;

    @BeforeMethod
    public void setUp() {
        service = new CashbackHackService();
    }

    @Test
    public void shouldReturn100WhenAmount900() {
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для суммы 900 рублей нужно докупить 100");
    }

    @Test
    public void shouldReturn500WhenAmount500() {
        int amount = 500;
        int expected = 500;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для суммы 500 рублей нужно докупить 500");
    }

    @Test
    public void shouldReturn1WhenAmount999() {
        int amount = 999;
        int expected = 1;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для суммы 999 рублей нужно докупить 1");
    }

    @Test
    public void shouldReturn999WhenAmount1() {
        int amount = 1;
        int expected = 999;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для суммы 1 рубль нужно докупить 999");
    }

    @Test
    public void shouldReturn0WhenAmount1000() {
        int amount = 1000;
        int expected = 0;
        int actual = service.remain(amount);
        // Ожидаем, что тест упадёт, так как сервис возвращает 1000 вместо 0
        Assert.assertEquals(actual, expected, "Для суммы 1000 рублей не нужно ничего докупать");
    }

    @Test
    public void shouldReturn200WhenAmount1800() {
        int amount = 1800;
        int expected = 200;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Для суммы 1800 рублей нужно докупить 200");
    }

    @Test
    public void shouldReturn0WhenAmount2000() {
        int amount = 2000;
        int expected = 0;
        int actual = service.remain(amount);
        // Ожидаем, что тест упадёт, так как сервис возвращает 1000 вместо 0
        Assert.assertEquals(actual, expected, "Для суммы 2000 рублей не нужно ничего докупать");
    }
}

