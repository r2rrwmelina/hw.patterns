package ru.netology.cardDelivery;

import com.codeborne.selenide.Condition;
import com.github.javafaker.Faker;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.data.DataGenerator;

import java.time.Duration;
import java.util.Locale;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class CardOrderFormTest {

    @Test
    public void shouldDisplayAlertAboutReschedulingAndChangeDate() {
        open("http://localhost:9999/");

        Faker faker = new Faker(new Locale("ru"));
        var city = DataGenerator.generateCity(faker);
        var name = DataGenerator.generateName(faker);
        var phone = DataGenerator.generatePhone(faker);
        var data = DataGenerator.generateData(3, "dd.MM.yyyy");
        var data1 = DataGenerator.generateData(5, "dd.MM.yyyy");

        $("[data-test-id='city'] input").setValue(city);
        $("[data-test-id='name'] input").setValue(name);
        $("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE)
                .setValue(data);
        $("[data-test-id='phone'] input").setValue(phone);
        $("[data-test-id='agreement'] .checkbox__box").click();
        $(".button").click();
        $("[data-test-id='success-notification']")
                .should(Condition.visible, Duration.ofSeconds(15))
                .shouldHave(Condition.text("Встреча успешно запланирована на " + data));
        $("[data-test-id='date'] input")
                .press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE)
                .setValue(data1);
        $(".button").click();
        $("[data-test-id='replan-notification']").should(Condition.visible);
        $("[data-test-id='replan-notification'] .button").click();
        $("[data-test-id='success-notification']")
                .should(Condition.visible)
                .shouldHave(Condition.text("Встреча успешно запланирована на " + data1));
    }
}
