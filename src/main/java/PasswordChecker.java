public class PasswordChecker {
    String password;

    public PasswordChecker (String password){
        this.password = password;
    }

    public String validatePassword(String password) {
        boolean passwordOkay = false;
        if (password.isEmpty()) {
            return "Password not provided.";
        }

        else if (password.length() >= 8 && password.length() <= 16) {
            if (password.matches(".*\\d.*")){
                if (password.matches(".*[a-zA-z].*")){
                    passwordOkay = true;
                }
                else{
                    return "Password doesn't contain a letter.";
                }
            }
            else {
                return "Password doesn't contain a number.";
            }
        }
        else {
            return "Password too short.";
        }
        return passwordOkay ? "Password is fine." : "Try again.";
    }
}
