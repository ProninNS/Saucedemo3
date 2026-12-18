package tests;

import org.testng.annotations.Test;

import java.util.List;

import static enums.TitleNaming.CART;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static user.UserFactory.withAdminPermission;

public class BasketTest extends BaseTest {

    @Test
    public void pageIsOpen() {
        loginPage
                .open()
                .login(withAdminPermission());
        productsPage.navigationPanel.switchToCart();

        assertTrue(basketPage.titleIsDisplayed());
        assertEquals(basketPage.getTitle(), CART.getDisplayName());
    }

    @Test
    public void chekGoodsAddedToBasket() {
        List<String> goodsList =
                List.of(
                        "Sauce Labs Bolt T-Shirt",
                        "Sauce Labs Bike Light",
                        "Sauce Labs Fleece Jacket");

        loginPage
                .open()
                .login(withAdminPermission());

        for (String goods : goodsList) {
            productsPage.addGoodsToCart(goods);
        }

        productsPage.navigationPanel.switchToCart();
        assertTrue(basketPage.getProductsNames().equals(goodsList));
        assertTrue(basketPage.getProductsNames().contains("Sauce Labs Bike Light"));
    }
}
