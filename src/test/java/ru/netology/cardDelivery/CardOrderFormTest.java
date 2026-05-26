package ru.netology.cardDelivery;

import com.codeborne.selenide.logevents.SelenideLogger;
import com.github.javafaker.Faker;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataGenerator;
import ru.netology.data.page.DeliveryFormPage;

import java.util.Locale;

import static com.codeborne.selenide.Selenide.open;

public class CardOrderFormTest {

    @BeforeAll
    static void setUpAll() {
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @AfterAll
    static void setDownAll() {
        SelenideLogger.removeListener("allure");
    }

    Faker faker = new Faker(new Locale("ru"));

    @Test
    public void shouldDisplayAlertAboutReschedulingAndChangeDate() {
        open("http://localhost:9999/");

        var city = DataGenerator.generateCity(faker);
        var name = DataGenerator.generateName(faker);
        var phone = DataGenerator.generatePhone(faker);
        var date = DataGenerator.generateDate(3, "dd.MM.yyyy");
        var date1 = DataGenerator.generateDate(5, "dd.MM.yyyy");
        var message = "Встреча успешно запланирована на ";

        var deliveryCardForm = new DeliveryFormPage();
        deliveryCardForm.firstRequest(city, date, name, phone, message);
        deliveryCardForm.rescheduleRequest(date1, message);
    }
}
