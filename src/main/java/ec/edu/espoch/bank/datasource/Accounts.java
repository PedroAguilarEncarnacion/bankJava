package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.objects.Account;

public class Accounts {

    public boolean deposit(Account account, float value) {
        float newBalance = account.getBalance() + value;
        account.setBalance(newBalance);
        return true;
    }

    public boolean withdraw(Account account, float value) {
        boolean resp = false;
        if (account.getBalance() > value) {
            float newBalance = account.getBalance() - value;
            account.setBalance(newBalance);
            resp = true;
        }
        return resp;
    }

    private float calculateInterest() {
        return 0.0F;
    }

    public boolean monthlyStatement() {

        return true;
    }

    public void print(Account account) {

        System.out.println("Saldo" + account.getBalance());
        System.out.println("Número Depositos:" + account.getNumberDeposits());
        System.out.println("Número de Retiros"+account.getNumberWithdrawals());
        System.out.println("Interes anual:"+account.getAnnualInterestRate());
        System.out.println("Tarifa Mensual"+account.getMonthlyFee());

    }
}
