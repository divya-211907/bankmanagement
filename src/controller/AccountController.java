package controller;

import dao.AccountDAO;
import model.Account;
import java.util.List;

public class AccountController {

    AccountDAO dao = new AccountDAO();

    public void createAccount(String name, double balance) {
        Account a = new Account(name, balance);
        dao.addAccount(a);
    }

    public void showAccounts() {
        List<Account> list = dao.getAllAccounts();

        System.out.println("\nID | NAME | BALANCE");
        for (Account a : list) {
            System.out.println(a.getId() + " | " + a.getName() + " | " + a.getBalance());
        }
    }

    public void deposit(int id, double amt) {
        dao.deposit(id, amt);
    }

    public void withdraw(int id, double amt) {
        dao.withdraw(id, amt);
    }

    public void delete(int id) {
        dao.delete(id);
    }
}
