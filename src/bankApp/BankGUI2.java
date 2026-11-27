package bankApp;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class BankGUI2 extends JFrame implements ActionListener {
	private static final String ACCOUNTS_FILE = "DB\\accounts.txt";
	private static final String TRANSACTIONS_FILE = "DB\\transactions.txt";

	private ArrayList<Account> accounts = new ArrayList<>();

	private JButton bt_openAccount;
	private JButton bt_closeAccount;
	private JButton bt_deposit;
	private JButton bt_withdraw;
	private JButton bt_transfer;
	private JButton bt_queryBalance;
	private JButton bt_queryTransactions;
	private JLabel labelCopyRights;

	public BankGUI2() {
		this.setTitle("Bank Account Management System");
		this.setSize(800, 600);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLayout(new GridLayout(8, 1));

		bt_openAccount = new JButton("Open Account");
		bt_closeAccount = new JButton("Close Account");
		bt_deposit = new JButton("Deposit");
		bt_withdraw = new JButton("Withdraw");
		bt_transfer = new JButton("Transfer");
		bt_queryBalance = new JButton("Query Balance");
		bt_queryTransactions = new JButton("Query Transactions");

		labelCopyRights = new JLabel(
				"======================================All Rights reserved to @PATRÍCIA & @KAOUTAR======================================");
		labelCopyRights.setForeground(Color.BLUE);

		bt_openAccount.addActionListener(this);
		bt_closeAccount.addActionListener(this);
		bt_deposit.addActionListener(this);
		bt_withdraw.addActionListener(this);
		bt_transfer.addActionListener(this);
		bt_queryBalance.addActionListener(this);
		bt_queryTransactions.addActionListener(this);

		this.add(bt_openAccount);
		this.add(bt_closeAccount);
		this.add(bt_deposit);
		this.add(bt_withdraw);
		this.add(bt_transfer);
		this.add(bt_queryBalance);
		this.add(bt_queryTransactions);
		this.add(labelCopyRights);

		// Carregar contas do arquivo ao inicializar
		loadAccounts();

		this.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == bt_openAccount) {
			openAccountGUI();
		} else if (e.getSource() == bt_closeAccount) {
			closeAccountGUI();
		} else if (e.getSource() == bt_deposit) {
			depositGUI();
		} else if (e.getSource() == bt_withdraw) {
			withdrawGUI();
		} else if (e.getSource() == bt_transfer) {
			transferGUI();
		} else if (e.getSource() == bt_queryBalance) {
			queryBalanceGUI();
		} else if (e.getSource() == bt_queryTransactions) {
			queryTransactionsGUI();
		}
	}

	/*
	 * 
	 * OTHERS GUI START
	 * 
	 */
	private void openAccountGUI() {
		JFrame frame = new JFrame("Open Account");

		// declaration
		JLabel lb_name;
		JTextField tf_name;
		JLabel lb_accountNumber;
		JTextField tf_accountNumber;
		JButton bt_submit;

		frame.setSize(400, 300);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new GridLayout(4, 2));

		// initialization
		lb_name = new JLabel("Name:");
		tf_name = new JTextField();
		lb_accountNumber = new JLabel("Account Number:");
		tf_accountNumber = new JTextField();
		bt_submit = new JButton("Submit");

		bt_submit.addActionListener(e -> {
			String name = tf_name.getText();
			String accountNumber = tf_accountNumber.getText();
			openAccount(accountNumber, name);
			frame.dispose();
		});

		frame.add(lb_name);
		frame.add(tf_name);
		frame.add(lb_accountNumber);
		frame.add(tf_accountNumber);
		frame.add(new JLabel());
		frame.add(bt_submit);

		frame.setVisible(true);
	}

	private void closeAccountGUI() {
		JFrame frame = new JFrame("Close Account");
		JLabel lb_accountNumber = new JLabel("Account Number:");
		JTextField tf_accountNumber = new JTextField();
		JButton bt_submit = new JButton("Submit");

		frame.setSize(400, 200);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new GridLayout(3, 2));

		bt_submit.addActionListener(e -> {
			String accountNumber = tf_accountNumber.getText();
			closeAccount(accountNumber);
			frame.dispose();
		});

		frame.add(lb_accountNumber);
		frame.add(tf_accountNumber);
		frame.add(new JLabel());
		frame.add(bt_submit);

		frame.setVisible(true);
	}

	private void depositGUI() {
		JFrame frame = new JFrame("Deposit");
		JLabel lb_accountNumber = new JLabel("Account number:");
		JTextField tf_accountNumber = new JTextField();
		JLabel lb_amount = new JLabel("Amount:");
		JTextField tf_amount = new JTextField();
		JButton bt_submit = new JButton("Submit");

		frame.setSize(400, 300);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new GridLayout(4, 2));

		bt_submit.addActionListener(e -> {
			String accountNumber = tf_accountNumber.getText();
			double amount = Double.parseDouble(tf_amount.getText());
			deposit(accountNumber, amount);
			frame.dispose();
		});

		frame.add(lb_accountNumber);
		frame.add(tf_accountNumber);
		frame.add(lb_amount);
		frame.add(tf_amount);
		frame.add(new JLabel());
		frame.add(bt_submit);

		frame.setVisible(true);
	}

	private void withdrawGUI() {
		JFrame frame = new JFrame("Withdraw");
		JLabel lb_accountNumber = new JLabel("Account Number:");
		JTextField tf_accountNumber = new JTextField();
		JLabel lb_amount = new JLabel("Amount:");
		JTextField tf_amount = new JTextField();
		JButton bt_submit = new JButton("Submit");

		frame.setSize(400, 300);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new GridLayout(4, 2));

		bt_submit.addActionListener(e -> {
			String accountNumber = tf_accountNumber.getText();
			double amount = Double.parseDouble(tf_amount.getText());
			withdraw(accountNumber, amount);
			frame.dispose();
		});

		frame.add(lb_accountNumber);
		frame.add(tf_accountNumber);
		frame.add(lb_amount);
		frame.add(tf_amount);
		frame.add(new JLabel());
		frame.add(bt_submit);

		frame.setVisible(true);
	}

	private void transferGUI() {
		JFrame frame = new JFrame("Transfer");
		JLabel lb_fromAccount = new JLabel("From Account:");
		JTextField tf_fromAccount = new JTextField();
		JLabel lb_toAccount = new JLabel("To Account:");
		JTextField tf_toAccount = new JTextField();
		JLabel lb_amount = new JLabel("Amount:");
		JTextField tf_amount = new JTextField();
		JButton bt_submit = new JButton("Submit");

		frame.setSize(400, 300);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new GridLayout(5, 2));

		bt_submit.addActionListener(e -> {
			String fromAccount = tf_fromAccount.getText();
			String toAccount = tf_toAccount.getText();
			double amount = Double.parseDouble(tf_amount.getText());
			transfer(fromAccount, toAccount, amount);
			frame.dispose();
		});

		frame.add(lb_fromAccount);
		frame.add(tf_fromAccount);
		frame.add(lb_toAccount);
		frame.add(tf_toAccount);
		frame.add(lb_amount);
		frame.add(tf_amount);
		frame.add(new JLabel());
		frame.add(bt_submit);

		frame.setVisible(true);
	}

	private void queryBalanceGUI() {
		JFrame frame = new JFrame("Query Balance");
		JLabel lb_accountNumber = new JLabel("Account Number:");
		JTextField tf_accountNumber = new JTextField();
		JButton bt_submit = new JButton("Submit");

		frame.setSize(400, 200);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new GridLayout(3, 2));

		bt_submit.addActionListener(e -> {
			String accountNumber = tf_accountNumber.getText();
			queryBalance(accountNumber);
			frame.dispose();
		});

		frame.add(lb_accountNumber);
		frame.add(tf_accountNumber);
		frame.add(new JLabel());
		frame.add(bt_submit);

		frame.setVisible(true);
	}

	private void queryTransactionsGUI() {
		JFrame frame = new JFrame("Query Transactions");
		JLabel lb_accountNumber = new JLabel("Account Number:");
		JTextField tf_accountNumber = new JTextField();
		JButton bt_submit = new JButton("Submit");

		frame.setSize(400, 200);
		frame.setLocationRelativeTo(null);
		frame.setLayout(new GridLayout(3, 2));

		bt_submit.addActionListener(e -> {
			String accountNumber = tf_accountNumber.getText();
			queryTransactions(accountNumber);
			frame.dispose();
		});

		frame.add(lb_accountNumber);
		frame.add(tf_accountNumber);
		frame.add(new JLabel());
		frame.add(bt_submit);

		frame.setVisible(true);
	}

	/*
	 * 
	 * OTHERS GUI END
	 * 
	 */

	/*
	 * 
	 * METHODS THAT WILL READ & WRITE DATA FROM THE FILES
	 * 
	 */

	// Método para carregar contas do arquivo
	private void loadAccounts() {
		try (BufferedReader reader = new BufferedReader(new FileReader(ACCOUNTS_FILE))) {
			String line;
			while ((line = reader.readLine()) != null) {
				String[] parts = line.split(",");
				if (parts.length == 3) { // Verificar se a linha é válida
					String accountNumber = parts[0];
					String name = parts[1];
					double balance = Double.parseDouble(parts[2]);
					Account account = new Account(accountNumber, name, balance);
					accounts.add(account);
				}
			}
			// Ordenar as contas pelo número da conta
			Collections.sort(accounts);
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error loading accounts!");
		}
	}

	private void openAccount(String accountNumber, String name) {
		// Verifica se a conta já existe
		int index = binarySearch(accountNumber);
		if (index != -1) {
			JOptionPane.showMessageDialog(null, "Account already exists!");
			return;
		}

		// Se não existe, adiciona a nova conta ao arquivo e ao ArrayList
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(ACCOUNTS_FILE, true))) {
			writer.write(accountNumber + "," + name + ",0.0");
			writer.newLine();
			JOptionPane.showMessageDialog(null, "Account opened successfully!");
			// Adicionar nova conta ao ArrayList e reordenar
			Account newAccount = new Account(accountNumber, name, 0.0);
			accounts.add(newAccount);
			Collections.sort(accounts); // Reordena a lista após adicionar
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error opening account!");
		}
	}

	private void closeAccount(String accountNumber) {
		// Utiliza pesquisa binária para encontrar a conta
		int index = binarySearch(accountNumber);
		if (index != -1) {
			// Remove a conta do arquivo e do ArrayList
			File tempFile = new File("temp_accounts.txt");
			try (BufferedReader reader = new BufferedReader(new FileReader(ACCOUNTS_FILE));
					BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
				String line;
				boolean found = false;
				while ((line = reader.readLine()) != null) {
					String[] parts = line.split(",");
					if (parts[0].equals(accountNumber)) {
						found = true;
						continue;
					}
					writer.write(line);
					writer.newLine();
				}
				if (found) {
					JOptionPane.showMessageDialog(null, "Account closed successfully!");
					// Remover conta do ArrayList
					accounts.remove(index);
				} else {
					JOptionPane.showMessageDialog(null, "Account not found!");
				}
			} catch (IOException e) {
				e.printStackTrace();
				JOptionPane.showMessageDialog(null, "Error closing account!");
			}
			tempFile.renameTo(new File(ACCOUNTS_FILE));
		} else {
			JOptionPane.showMessageDialog(null, "Account not found!");
		}
	}

	private void deposit(String accountNumber, double amount) {
		int index = binarySearch(accountNumber);
		if (index != -1) {
			Account account = accounts.get(index);
			account.deposit(amount); // Atualiza o saldo no ArrayList
			saveAccounts(); // Grava todas as contas de volta no arquivo
			recordTransaction(accountNumber, "Deposit", amount);
			JOptionPane.showMessageDialog(null, "Deposit successful!");
		} else {
			JOptionPane.showMessageDialog(null, "Account not found!");
		}
	}

	private void saveAccounts() {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(ACCOUNTS_FILE))) {
			for (Account account : accounts) {
				writer.write(account.getAccountNumber() + "," + account.getName() + "," + account.getBalance());
				writer.newLine();
			}
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error saving accounts!");
		}
	}

	private void withdraw(String accountNumber, double amount) {
		int index = binarySearch(accountNumber);
		if (index != -1) {
			Account account = accounts.get(index);
			if (account.getBalance() >= amount) {
				account.withdraw(amount); // Atualiza o saldo no ArrayList
				saveAccounts(); // Grava todas as contas de volta no arquivo
				recordTransaction(accountNumber, "Withdrawal", amount);
				JOptionPane.showMessageDialog(null, "Withdrawal successful!");
			} else {
				JOptionPane.showMessageDialog(null, "Insufficient balance!");
			}
		} else {
			JOptionPane.showMessageDialog(null, "Account not found!");
		}
	}

	private void transfer(String fromAccount, String toAccount, double amount) {
		int fromIndex = binarySearch(fromAccount);
		int toIndex = binarySearch(toAccount);
		if (fromIndex != -1 && toIndex != -1) {
			Account fromAcc = accounts.get(fromIndex);
			Account toAcc = accounts.get(toIndex);

			if (fromAcc.getBalance() >= amount) {
				fromAcc.withdraw(amount); // Atualiza o saldo da conta de origem no ArrayList
				toAcc.deposit(amount); // Atualiza o saldo da conta de destino no ArrayList
				saveAccounts(); // Grava todas as contas de volta no arquivo
				recordTransaction(fromAccount, "Transfer Out", amount);
				recordTransaction(toAccount, "Transfer In", amount);
				JOptionPane.showMessageDialog(null, "Transfer successful!");
			} else {
				JOptionPane.showMessageDialog(null, "Insufficient balance in source account!");
			}
		} else {
			if (fromIndex == -1) {
				JOptionPane.showMessageDialog(null, "Source account not found!");
			}
			if (toIndex == -1) {
				JOptionPane.showMessageDialog(null, "Destination account not found!");
			}
		}
	}

	private void queryBalance(String accountNumber) {
		// Utiliza pesquisa binária para encontrar a conta
		int index = binarySearch(accountNumber);
		if (index != -1) {
			Account account = accounts.get(index);
			JOptionPane.showMessageDialog(null, "Balance: " + account.getBalance());
		} else {
			JOptionPane.showMessageDialog(null, "Account not found!");
		}
	}

	private void queryTransactions(String accountNumber) {
		try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTIONS_FILE))) {
			String line;
			StringBuilder transactions = new StringBuilder();
			while ((line = reader.readLine()) != null) {
				String[] parts = line.split(",");
				if (parts[0].equals(accountNumber)) {
					transactions.append(line).append("\n");
				}
			}
			JOptionPane.showMessageDialog(null,
					transactions.length() > 0 ? transactions.toString() : "No transactions found!");
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error querying transactions!");
		}
	}

	private void recordTransaction(String accountNumber, String type, double amount) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
			writer.write(accountNumber + "," + type + "," + amount + "," + new Date().toString());
			writer.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Implementação da pesquisa binária
	private int binarySearch(String accountNumber) {
		int low = 0;
		int high = accounts.size() - 1;
		while (low <= high) {
			int mid = (low + high) / 2;
			String midAccountNumber = accounts.get(mid).getAccountNumber();
			int compare = midAccountNumber.compareTo(accountNumber);
			if (compare == 0) {
				return mid; // Encontrou a conta
			} else if (compare < 0) {
				low = mid + 1; // Busca na metade superior
			} else {
				high = mid - 1; // Busca na metade inferior
			}
		}
		return -1; // Não encontrou a conta
	}

	// Classe interna para representar uma conta
	private static class Account implements Comparable<Account> {
		private String accountNumber;
		private String name;
		private double balance;

		public Account(String accountNumber, String name, double balance) {
			this.accountNumber = accountNumber;
			this.name = name;
			this.balance = balance;
		}

		public String getName() {
			return name;
		}

		public String getAccountNumber() {
			return accountNumber;
		}

		public double getBalance() {
			return balance;
		}

		public void deposit(double amount) {
			balance += amount;
		}

		public void withdraw(double amount) {
			balance -= amount;
		}

		@Override
		public int compareTo(Account o) {
			return this.accountNumber.compareTo(o.accountNumber);
		}
	}


}
