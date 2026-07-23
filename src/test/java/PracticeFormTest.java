import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class PracticeFormTest {

    @BeforeAll
    static void beforeAll() {
        Configuration.browserSize = "2020x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    void practiceFormTest() {
        open("/automation-practice-form");

        //name-email
        $("#firstName").setValue("Anton");
        $("#lastName").setValue("Test");
        $("#userEmail").setValue("anton@tests.test");


        //gender
        $("#genterWrapper").$(byText("Male")).click();

        //Number
        $("#userNumber").setValue("89175555758");

        //Date of Birth
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("February");
        $(".react-datepicker__year-select").selectOption("1997");
        $(".react-datepicker__month").$(byText("14")).click();

        //Subjects/Hobbies
        $("#hobbiesWrapper").$(byText("Sports")).click();
        $("#subjectsInput").setValue("English").pressEnter();


        //Picture
        $("#submit").scrollIntoView(true);
        $("#uploadPicture").uploadFromClasspath("Screenshot_1.png");

        //Address
        $("#currentAddress").setValue("1234");
        $("#state").click();
        $("#stateCity-wrapper").$(byText("Uttar Pradesh")).click();
        $("#city").click();
        $("#stateCity-wrapper").$(byText("Agra")).click();


        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        //form-reg
        $(".table-responsive")
                .shouldHave(text("Anton Test"))
                .shouldHave(text("anton@tests.test"))
                .shouldHave(text("Male"))
                .shouldHave(text("8917555575"))
                .shouldHave(text("14 February,1997"))
                .shouldHave(text("English"))
                .shouldHave(text("Sports"))
                .shouldHave(text("Screenshot_1.png"))
                .shouldHave(text("1234"))
                .shouldHave(text("Uttar Pradesh Agra"));
    }

    @Test
    void onlyRequiredFieldsFillTest() {
        open("/automation-practice-form");

        $("#firstName").setValue("Anton");
        $("#lastName").setValue("Test");
        $("#genterWrapper").$(byText("Male")).click();
        $("#userNumber").setValue("89175555758");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("February");
        $(".react-datepicker__year-select").selectOption("1997");
        $(".react-datepicker__month").$(byText("14")).click();
        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $(".table-responsive")
                .shouldHave(text("Anton Test"))
                .shouldHave(text("Male"))
                .shouldHave(text("8917555575"))
                .shouldHave(text("14 February,1997"));
    }

    @Test
    void firstNameValidationTest() {

        open("/automation-practice-form");

        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $("#firstName").shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
    }

    @Test
    void lastNameValidationTest() {
        open("/automation-practice-form");

        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $("#lastName").shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
    }

    @Test
    void userNumberValidationTest() {
        open("/automation-practice-form");

        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $("#userNumber").shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
    }
}
