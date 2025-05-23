package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;
import utils.TealiumMomentsPopup;

public class CheckoutTest extends BaseTest {

    @BeforeMethod
    public void setupTest() {
        navigateTo("https://ecommerce.tealiumdemo.com/");

        homePage.navigateToLogin().login("edisonzyberaj111@gmail.com", "Test@123");
        Assert.assertTrue(new SignInPage(driver).isLoginSuccessful(), "Failed to login!");
        ProductListingPage productListingPage = homePage.navigateToWomenCategory();
        new TealiumMomentsPopup(driver).handleIfPresent();

        productListingPage.sortByPrice();
        productListingPage.addProductToWishlist(0);

        WishlistPage wishlistPage = homePage.navigateToWishlist();
        Assert.assertTrue(wishlistPage.isOnWishlistPage(), "Not on wishlist page");
        wishlistPage.addItemToCart();
        ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
        productDetailsPage.addProductToCart();

        System.out.println("Precondition completed - item added to cart");
    }

    @Test
    public void testCompleteCheckoutProcess() {
        CheckoutPage cp = new CheckoutPage(driver);
        driver.get("https://ecommerce.tealiumdemo.com/checkout/onepage/");

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.completeCheckout();

        Assert.assertTrue(checkoutPage.isOrderSuccessful(), "Order should be completed successfully!");
    }
}