import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PasswordCheckerTest {
    @Test
    void shouldReturnHelpfulMessageWithEmptyPassword() {
        // arrange
        PasswordChecker checker = new PasswordChecker("");

        // act
        String result = checker.validatePassword(checker.password);
        String expected = "Password not provided.";

        // assert
        assertEquals(expected,result);
    }

    @Test
    void shouldReturnHelpfulMessageWithPasswordLessThan8Characters() {
        // arrange
        PasswordChecker checker = new PasswordChecker("Pass");

        // act
        String result = checker.validatePassword(checker.password);
        String expected = "Password too short.";


        // assert
        assertEquals(expected,result);
    }



    @Test
    void shouldReturnHelpfulMessageWithPasswordWithNoNumbers() {
        // arrange
        PasswordChecker checker = new PasswordChecker("password");

        // act
        String result = checker.validatePassword(checker.password);
        String expected = "Password doesn't contain a number.";

        // assert
        assertEquals(expected,result);
    }

    @Test
    void shouldReturnHelpfulMessageWithPasswordWithNoLetters() {
        // arrange
        PasswordChecker checker = new PasswordChecker("11111111");

        // act
        String result = checker.validatePassword(checker.password);
        String expected = "Password doesn't contain a letter.";

        // assert
        assertEquals(expected,result);
    }

    @Test
    void shouldReturnHelpfulMessageWithPasswordThatFollowsRules() {
        // arrange
        PasswordChecker checker = new PasswordChecker("Password1");

        // act
        String result = checker.validatePassword(checker.password);
        String expected = "Password is fine.";

        // assert
        assertEquals(expected,result);
    }
}