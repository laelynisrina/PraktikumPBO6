/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author nisrina
 */
public class Bank {

    class Account {
        String accNo;
        double balance;

        public Account(String accNo, double balance) {
            this.accNo = accNo;
            this.balance = balance;
        }

        void showInfo() {
            System.out.println(accNo + " | Saldo: Rp " + balance);
        }
    }

    class SavingsAccount extends Account {
        double interestRate;

        public SavingsAccount(String accNo, double balance, double interestRate) {
            super(accNo, balance);
            this.interestRate = interestRate;
        }

        void addInterest() {
            balance += balance * interestRate;
        }

        @Override
        void showInfo() {
            System.out.println(accNo + " | Tabungan | Saldo: Rp " + (int) balance + " | Bunga: " + (int)(interestRate * 100) + "%");
        }
    }

    class CheckingAccount extends Account {
        double overdraftLimit;

        public CheckingAccount(String accNo, double balance, double overdraftLimit) {
            super(accNo, balance);
            this.overdraftLimit = overdraftLimit;
        }

        @Override
        void showInfo() {
            System.out.println(accNo + " | Giro     | Saldo: Rp " + (int) balance + "  | Limit: Rp " + (int) overdraftLimit);
        }
    }

    void run() {
        Account[] accounts = {
            new SavingsAccount("SA001", 3000000, 0.05),
            new CheckingAccount("CA001", 500000, 1000000),
            new SavingsAccount("SA002", 1000000, 0.03)
        };

        System.out.println("================ = Data Rekening Nasabah =================");

        for (Account acc : accounts) {
            if (acc instanceof SavingsAccount) {
                SavingsAccount sa = (SavingsAccount) acc;
                sa.addInterest();
            }
            acc.showInfo();
        }

        System.out.println("=========================================================");
    }

    public static void main(String[] args) {
        new Bank().run();
    }
}
