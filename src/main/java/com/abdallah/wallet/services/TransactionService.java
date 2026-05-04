package com.abdallah.wallet.services;

import com.abdallah.wallet.entities.Transaction;
import com.abdallah.wallet.exceptions.ResourceNotFoundException;
import com.abdallah.wallet.repositories.TransactionRepository;
import com.abdallah.wallet.repositories.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final WalletRepository walletRepository;

    @Autowired
    public TransactionService(TransactionRepository transactionRepository, WalletRepository walletRepository) {
        this.transactionRepository = transactionRepository;
        this.walletRepository = walletRepository;
    }

    public Page<Transaction> getWalletHistory(Long walletId, int page, int size) {
        if (!walletRepository.existsById(walletId)) {
            throw new ResourceNotFoundException("Wallet not found with id: " + walletId);
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        return transactionRepository.findWalletHistory(walletId, pageable);
    }
}