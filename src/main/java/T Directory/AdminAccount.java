package Tema8;

public class AdminAccount extends Tema8.Account {
    public void deleteUser (String userToDelete) {
        System.out.println("Admin " + getusername() + " a sters userul: " + userToDelete);
    }
}
