package stepDefinitions;



import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps {
    @Given("User is on Home Page")
    public void User_is_on_Home_Page() {
        System.out.println("User is on Home Page");

    }

    @When("User Navigate to LogIn Page")
    public void User_Navigate_to_LogIn_Page() {
        System.out.println("User is on LogIn Page");

    }

    @When("User enters username and password")
    public void User_enters_username_and_password() {
        System.out.println("Enter Username and password");

    }
   // @When(“User Click on
    @Then("Message displayed Login Successfully")
    public void Message_displayed_Login_Successfully() {
        System.out.println("Login Successfully");

    }
}

