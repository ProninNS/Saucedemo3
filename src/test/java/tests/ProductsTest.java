package tests;

import org.testng.annotations.Test;
import user.UserFactory;

import java.util.List;

import static enums.TitleNaming.PRODUCTS;
import static org.testng.Assert.assertEquals;
import static user.UserFactory.withAdminPermission;

public class ProductsTest extends BaseTest {

    @Test()
    public void checkGoodsAdded() {
        List<String> goodsList =
                List.of(
                        "Sauce Labs Bolt T-Shirt",
                        "Sauce Labs Bike Light",
                        "Sauce Labs Fleece Jacket");

        loginPage
                .open()
                .login(withAdminPermission());

        assertEquals(productsPage.getTitle(), PRODUCTS.getDisplayName());

        productsPage.addGoodsToCart(5);

        for (String goods : goodsList) {
            productsPage.addGoodsToCart(goods);
        }

        assertEquals(productsPage.chekCounterColor(), "rgba(226, 35, 26, 1)");
        assertEquals(productsPage.chekGoodsCount(), "4");
    }
}
