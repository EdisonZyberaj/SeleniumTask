package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;
import utils.TealiumMomentsPopup;

public class ShoppingCartTest extends BaseTest {

    @BeforeMethod
    public void setupTest() {
        navigateTo("https://ecommerce.tealiumdemo.com/");
        homePage.navigateToLogin().login("edisonzyberaj1@gmail.com", "Edi12345");
        Assert.assertTrue(new SignInPage(driver).isLoginSuccessful(), "Failed to login!");

        ProductListingPage productListingPage = homePage.navigateToWomenCategory();
        new TealiumMomentsPopup(driver).handleIfPresent();
        productListingPage.sortByPrice();
        productListingPage.addProductToWishlist(0);
        driver.navigate().back();
        productListingPage = homePage.navigateToWomenCategory();
        productListingPage.sortByPrice();
        productListingPage.addProductToWishlist(2);

        WishlistPage wishlistPage = homePage.navigateToWishlist();
        Assert.assertTrue(wishlistPage.isOnWishlistPage(), "Not on wishlist page");
        ProductDetailsPage productDetailsPage = wishlistPage.addItemToCart();
        productDetailsPage.addProductToCart();
        wishlistPage = homePage.navigateToWishlist();
        productDetailsPage = wishlistPage.addItemToCart();
        ShoppingCartPage cartPage = productDetailsPage.addProductToCart();
        System.out.println("Items added to cart: " + cartPage.getCartItemCount());
    }

    @Test
    public void testEmptyShoppingCart() {
        ShoppingCartPage cartPage = homePage.navigateToCart();

        while (cartPage.getCartRowCount() > 0) {
            int currentCount = cartPage.getCartRowCount();
            cartPage.removeFirstItem();
            if (currentCount > 1) {
                int newCount = cartPage.getCartRowCount();
                Assert.assertEquals(newCount, currentCount - 1,
                        "item should be removed from cart");
            }
        }
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty with message displayed");
    }
}
