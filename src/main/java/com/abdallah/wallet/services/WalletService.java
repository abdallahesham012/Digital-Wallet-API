package com.abdallah.wallet.services;

import com.abdallah.wallet.dtos.TransferRequest;
import com.abdallah.wallet.dtos.WalletRequest;
import com.abdallah.wallet.entities.Transaction;
import com.abdallah.wallet.entities.TransactionType;
import com.abdallah.wallet.entities.User;
import com.abdallah.wallet.entities.Wallet;
import com.abdallah.wallet.repositories.TransactionRepository;
import com.abdallah.wallet.repositories.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    @Autowired
    public WalletService(WalletRepository walletRepository, TransactionRepository transactionRepository) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    public void createDefaultWallet(User user) {
        Wallet wallet = new Wallet();
        wallet.setUser(user);
        wallet.setBalance(BigDecimal.ZERO);
        wallet.setCurrency("EGP");
        walletRepository.save(wallet);
    }

    public Wallet getWalletDetails(Long walletId) {
        return findWallet(walletId);
    }

    @Transactional
    public Wallet deposit(Long walletId, WalletRequest request) {

        Wallet wallet = findWallet(walletId);

        wallet.setBalance(wallet.getBalance().add(request.amount()));

        createTransaction(wallet, null, request.amount(), TransactionType.DEPOSIT);

        return walletRepository.save(wallet);
    }

    @Transactional
    public Wallet withdraw(Long walletId, WalletRequest request) {
        Wallet wallet = findWallet(walletId);

        if (wallet.getBalance().compareTo(request.amount()) < 0) {
            throw new RuntimeException("Your balance is insufficient for withdraw.");
        }

        wallet.setBalance(wallet.getBalance().subtract(request.amount()));

        createTransaction(wallet, null, request.amount(), TransactionType.WITHDRAW);

        return walletRepository.save(wallet);
    }

    @Transactional
    public void transfer(Long senderId, TransferRequest request) {
        if (senderId.equals(request.toWalletId())) {
            throw new RuntimeException("Cannot transfer to the same wallet");
        }

        Wallet senderWallet = findWallet(senderId);
        Wallet receiverWallet = findWallet(request.toWalletId());

        if (senderWallet.getBalance().compareTo(request.amount()) < 0) {
            throw new RuntimeException("Your balance is insufficient for transfers.");
        }

        senderWallet.setBalance(senderWallet.getBalance().subtract(request.amount()));
        receiverWallet.setBalance(receiverWallet.getBalance().add(request.amount()));

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        createTransaction(senderWallet, receiverWallet, request.amount(), TransactionType.TRANSFER);
    }

    private Wallet findWallet(Long id) {
        return walletRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wallet not found with ID: " + id));
    }

    private void createTransaction(Wallet wallet, Wallet receiver, BigDecimal amount, TransactionType type) {
        Transaction transaction = new Transaction();
        transaction.setWallet(wallet);
        transaction.setReceiverWallet(receiver);
        transaction.setAmount(amount);
        transaction.setType(type);
        transactionRepository.save(transaction);
    }
}