import com.codeborne.selenide.*;
import org.junit.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class testWEB {

    @Test
    public void testSelenide() {
        Configuration.timeout = 20000;
        Selenide.open("https://demoblaze.com/");
        $(byText("Nokia lumia 1520")).click();
        $(".btn-success").click();
        Selenide.confirm();
        $("#nava").click();
        $(byText("Iphone 6 32gb")).click();
        $(".btn-success").click();
        Selenide.confirm();
        $("#nava").click();
        $(byText("Sony vaio i7")).click();
        $(".btn-success").click();
        Selenide.confirm();
        $("#cartur").click();

        $("#tbodyid").$(byText("Iphone 6 32gb")).shouldBe(visible);
        $("#tbodyid").$(byText("Nokia lumia 1520")).shouldBe(visible);
        $("#tbodyid").$(byText("Sony vaio i7")).shouldBe(visible);

        ElementsCollection rows = Selenide.elements(By.className("success"));
        rows.shouldHave(CollectionCondition.size(3));

        SelenideElement firstRow = rows.get(0);
        SelenideElement secondRow = rows.get(1);
        SelenideElement thirdRow = rows.get(2);

        SelenideElement firstPrice = firstRow.find(By.xpath("./td[3]"));
        SelenideElement secondPrice = secondRow.find(By.xpath("./td[3]"));
        SelenideElement thirdPrice = thirdRow.find(By.xpath("./td[3]"));

        int price1 = Integer.parseInt(firstPrice.getText());
        int price2 = Integer.parseInt(secondPrice.getText());
        int price3 = Integer.parseInt(thirdPrice.getText());

        int expectedTotal = price1 + price2 + price3;

        $("#totalp").shouldHave(text(String.valueOf(expectedTotal)));

        $(byText("Place Order")).click();

        $("#name").setValue("Anastasia");
        $("#card").setValue("12345");

        $(byText("Purchase")).click();

        $(".sweet-alert p.lead").shouldHave(text("Amount: " + expectedTotal + " USD"));

        String orderDetails = $(".sweet-alert p.lead").getText();
        String orderId = orderDetails.split("\n")[0];
        System.out.println(orderId);

        $(byText("OK")).click();

        $(".sweet-alert").shouldBe(disappear);
    }
}

