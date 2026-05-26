package ru.netology.data.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;

public class DeliveryFormPage {
    private final SelenideElement cityField = $("[data-test-id='city'] input");
    private final SelenideElement dateField = $("[data-test-id='date'] input");
    private final SelenideElement nameField = $("[data-test-id='name'] input");
    private final SelenideElement phoneField = $("[data-test-id='phone'] input");
    private final SelenideElement checkboxButton = $("[data-test-id='agreement'] .checkbox__box");
    private final SelenideElement button = $(".button");
    private final SelenideElement successNotification = $("[data-test-id='success-notification']");
    private final SelenideElement replanNotification = $("[data-test-id='replan-notification']");
    private final SelenideElement replanButton = $("[data-test-id='replan-notification'] .button");

    @Step
    public void firstRequest(String city, String date, String name, String phone, String message) {
        Allure.step("Пользователь впервые заполняет анкету");
        cityField.setValue(city);
        dateField.press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE).setValue(date);
        nameField.setValue(name);
        phoneField.setValue(phone);
        checkboxButton.click();
        button.click();
        successNotification.should(Condition.visible, Duration.ofSeconds(15)).should(Condition.text(message + date));
    }

    @Step
    public void rescheduleRequest(String date, String message) {
        Allure.step("Пользователь меняет дату встречи после отправки формы");
        dateField.press(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE).setValue(date);
        button.click();
        replanNotification.should(Condition.visible);
        replanButton.click();
        successNotification.should(Condition.visible).should(Condition.text(message + date));
    }
}