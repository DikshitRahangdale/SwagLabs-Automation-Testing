package utilities;
import org.testng.annotations.DataProvider;
public class DataProviders {

   @DataProvider (name="LoginData")
    public Object[][] loginDat()
    {
        return new Object[][] {
                // Username, Password, Expected Result

                // Valid credentials
                {"standard_user", "secret_sauce", true},

                // Invalid username
                {"invalid_user", "secret_sauce", false},

                // Invalid password
                {"standard_user", "invalid_password", false},

                // Both invalid
                {"invalid_user", "invalid_password", false},

                // Locked user
                {"locked_out_user", "secret_sauce", false}

        };
    }
}
