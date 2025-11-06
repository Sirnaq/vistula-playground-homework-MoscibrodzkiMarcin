package steps;

import base.TestBase;
import cucumber.api.PendingException;
import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.support.PageFactory;
import pages.LoginPage;

public class LoginSteps extends TestBase{
    private TestBase base;

    public LoginSteps (TestBase base){
        this.base = base;

    }

    @And("^I enter password \"([^\"]*)\"$")
    public void iEnterPassword(String arg0) throws Throwable {
       base.loginPage.setPassword("sumXQQ72$L");
    }

    @Given("^I open login page$")
    public void iOpenLoginPage() throws Throwable {
        base.loginPage.open();
    }

    @When("^I enter login \"([^\"]*)\"$")
    public void iEnterLogin(String arg0) throws Throwable {
        base.loginPage.setEmail("administrator@testarena.pl");
    }

    @And("^I click login button$")
    public void iClickLoginButton() throws Throwable {
        base.loginPage.clickLoginButton();
    }

    @Then("^I am logged in$")
    public void iAmLoggedIn() throws Throwable {


            Assert.assertTrue(base.kokpitPage.isLogoutButtonVisible());

    }

    @And("^I wait (\\d+) seconds$")
    public void iWaitSeconds(int arg0) throws Throwable {
        Thread.sleep(arg0*1000);
    }

    @Then("^I am not logged in$")
    public void iAmNotLogedIn() throws Throwable {
       Assert.assertTrue(base.loginPage.isLoginButtonVisible());
    }
}
