package BankingSystem;



import java.util.*;

public class BankingServiceImpl implements BankingService {

    private Map<Integer, Customer> customers = new HashMap<>();
    private Map<Integer, Account> accounts = new HashMap<>();

    @Override
    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerID(), customer);
    }

    @Override
    public void addAccount(Account account) {
        accounts.put(account.getAccountID(), account);
    }

    @Override
    public void addTransaction(int accountId, String type, double amount) {
        Account acc = accounts.get(accountId);

        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        if (type.equalsIgnoreCase("Deposit")) {
            acc.setBalance(acc.getBalance() + amount);
        } else if (type.equalsIgnoreCase("Withdraw")) {
            acc.setBalance(acc.getBalance() - amount);
        }

        Transaction txn = new Transaction(accountId, type, amount);
        acc.getTransactionStack().push(txn);
        System.out.println("Transaction Successful!");
    }

    @Override
    public void reverseLastTransaction(int accountId) {
        Account acc = accounts.get(accountId);

        if (acc == null || acc.getTransactionStack().isEmpty()) {
            System.out.println("No transaction to reverse!");
            return;
        }

        Transaction last = acc.getTransactionStack().pop();

        if (last.getType().equalsIgnoreCase("Deposit")) {
            acc.setBalance(acc.getBalance() - last.getAmount());
        } else {
            acc.setBalance(acc.getBalance() + last.getAmount());
        }

        System.out.println("Reversed Transaction: " + last);
    }

    @Override
    public Customer findCustomerById(int id) {
        return customers.get(id);
    }

    @Override
    public Account findAccountById(int id) {
        return accounts.get(id);
    }

    @Override
    public List<Account> getAccountsByCustomerId(int customerId) {
        List<Account> list = new ArrayList<>();
        for (Account acc : accounts.values()) {
            if (acc.getCustomerID() == customerId) {
                list.add(acc);
            }
        }
        return list;
    }

    @Override
    public List<Transaction> getTransactionsByAccountId(int accountId) {
        Account acc = accounts.get(accountId);
        if (acc == null) return new ArrayList<>();
        return new ArrayList<>(acc.getTransactionStack());
    }
}


