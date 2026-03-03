package com.lpu;

import OneToManyBidirectional.Bank;

import java.util.List;

import OneToManyBidirectional.Account;

public interface BankAccountCRUD {
	void saveBank (Bank bank);
	
	void updateBank(int id);
	
	Bank findBankByID (int id);
	
	Bank findBankByName (String name);
	
	void assignAccountToBank (int bankId, Account newAccount);
	
	void assignAccountToBank (int bankId, List<Account> accounts);
	
	List<Account> findAllAccountsInBank (int bankId);
}
