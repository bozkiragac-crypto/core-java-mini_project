package com.raspel;

import java.util.Scanner;

public class Atm {
  public static void main(String[] args) {
    Account account1 = new Account("Rasim", "Tuzluoğlu", "493258369", 15000.0);
    Account account2 = new Account("Pelin", "Tuzluoğlu", "493258370", 30000.0);
    Account account3 = new Account("Ece", "Durmuş", "493789123", 18000.0);
    Account account4 = new Account("Ali", "Yılmaz", "493456789", 23000.0);

    Scanner inp = new Scanner(System.in);
    System.out.println("Lütfen hesap numaranızı giriniz: ");
    String accountNumber = inp.nextLine();
    Account selectedAccount = null;
    

    if (accountNumber.equals(account1.getAccountNumber())) {
      selectedAccount = account1;
    } else if (accountNumber.equals(account2.getAccountNumber())) {
      selectedAccount = account2;
    } else if (accountNumber.equals(account3.getAccountNumber())) {
      selectedAccount = account3;
    } else if (accountNumber.equals(account4.getAccountNumber())) {
      selectedAccount = account4;
    }

    if (selectedAccount != null) {
      while (true) {
      System.out.println("Yapmak istediğiniz işlemi seçiniz: 1- Para Yatırma, 2- Para Çekme, 3- Çıkış");
      int choice = inp.nextInt();

      if (choice == 1) {
        System.out.println("Yatırmak istediğiniz miktarı giriniz: ");
        double amount = inp.nextDouble();
        selectedAccount.deposit(amount);
        System.out.println("Yeni bakiyeniz: " + selectedAccount.getBalance());
      } else if (choice == 2) {
        System.out.println("Çekmek istediğiniz miktarı giriniz: ");
        double amount = inp.nextDouble();
        selectedAccount.withdraw(amount);
        System.out.println("Yeni bakiyeniz: " + selectedAccount.getBalance());
      } else if (choice == 3) {
        System.out.println("Çıkış yapılıyor...");
        break;
      } else {
        System.out.println("Geçersiz seçim, lütfen tekrar deneyiniz.");
      }
    }
      System.out.println("Hesap numaranız: " + selectedAccount.getAccountNumber());
      System.out.println("Bakiyeniz: " + selectedAccount.getBalance());
    } else {
      System.out.println("Hesap numaranızı yanlış girdiniz.");
    }

  }
}
