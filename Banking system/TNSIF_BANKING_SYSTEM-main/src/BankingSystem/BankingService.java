package BankingSystem;



import java.util.List;

public interface BankingService {
    void addCustomer(Customer customer);
    void addAccount(Account account);
    void addTransaction(int accountId, String type, double amount);
    void reverseLastTransaction(int accountId);

    Customer findCustomerById(int id);
    Account findAccountById(int id);

    List<Account> getAccountsByCustomerId(int customerId);
    List<Transaction> getTransactionsByAccountId(int accountId);
}

