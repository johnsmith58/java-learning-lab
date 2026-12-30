package exception;

import java.math.BigDecimal;

public class BankAccount {
    private BigDecimal balance;

    public BankAccount(BigDecimal balance) {
        if(balance == null || balance.signum() < 0)
        {
            throw new InvalidAmountException(
                    "Invalid balance cannot be null or negative"
            );
        }
        this.balance = balance;
    }

    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        validateAmount(amount);

        if(amount.compareTo(balance) > 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance"
            );
        }

        balance = balance.subtract(amount);
    }

    private void validateAmount(BigDecimal amount) {
        if(amount == null || amount.signum() <= 0) {
            throw  new InvalidAmountException(
                    "Amount must be greater than zero"
            );
        }
    }

    public BigDecimal getBalance() {
        return balance;
    }

}


//BankAccount bankAccount = new BankAccount(new BigDecimal("20000.00"));
//
//        try{
//                bankAccount.deposit(new BigDecimal("10000.00"));
//        bankAccount.withdraw(new BigDecimal("10000.00"));
//        bankAccount.withdraw(new BigDecimal("400000.00"));
//        } catch (InvalidAmountException | InsufficientBalanceException e) {
//        System.out.println(e.getMessage());
//        } catch (RuntimeException e) {
//        System.out.println("Unexpected error");
//        } finally {
//                System.out.println("Balance: " + bankAccount.getBalance());
//        }
