package com.abdallah.wallet.controllers;

import com.abdallah.wallet.dtos.TransferRequest;
import com.abdallah.wallet.dtos.WalletRequest;
import com.abdallah.wallet.entities.User;
import com.abdallah.wallet.entities.Wallet;
import com.abdallah.wallet.services.TransactionService;
import com.abdallah.wallet.services.UserService;
import com.abdallah.wallet.services.WalletService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/wallets")
@Tag(name = "Wallet Controller", description = "Endpoints for managing wallet operations like deposit, withdraw, and transfers")
public class WalletController {

    private final WalletService walletService;
    private final UserService userService;
    private final TransactionService transactionService;

    @Autowired
    public WalletController(WalletService walletService,UserService userService,TransactionService transactionService) {
        this.walletService = walletService;
        this.userService=userService;
        this.transactionService=transactionService;
    }

    @GetMapping("/{id}/balance")
    @Operation(summary = "Get wallet balance", description = "Retrieves the current balance of a specific wallet using its ID")
    public ResponseEntity<?> getBalance(@PathVariable Long id) {
        Wallet wallet = walletService.getWalletDetails(id);
        User user = userService.findUserById(id);
        return ResponseEntity.ok(Map.of(
                "userName", user.getUserName(),
                "walletId", id,
                "balance", wallet.getBalance(),
                "currency", "EGP"
        ));
    }

    @GetMapping("/{walletId}/history")
    @Operation(summary = "Get transaction history", description = "Retrieves all transactions associated with a specific wallet")
    public ResponseEntity<Page<?>> getWalletHistory(
            @PathVariable Long walletId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<?> history = transactionService.getWalletHistory(walletId, page, size);

        return ResponseEntity.ok(history);
    }

    @PostMapping("/{id}/deposit")
    @Operation(summary = "Deposit money", description = "Adds a specific amount to the wallet balance")
    public ResponseEntity<?> deposit(@PathVariable Long id, @Valid @RequestBody WalletRequest request) {
        walletService.deposit(id, request);
        return ResponseEntity.ok(Map.of("status", "Success", "message", "Amount deposited successfully"));
    }

    @PostMapping("/{id}/withdraw")
    @Operation(summary = "Withdraw money", description = "Deducts a specific amount from the wallet balance")
    public ResponseEntity<?> withdraw(@PathVariable Long id, @Valid @RequestBody WalletRequest request) {
        walletService.withdraw(id, request);
        return ResponseEntity.ok(Map.of("status", "Success", "message", "Amount withdrawn successfully"));
    }

    @PostMapping("/{fromId}/transfer")
    @Operation(summary = "Transfer money", description = "Transfer money from one wallet to another")
    public ResponseEntity<?> transfer(@PathVariable Long fromId, @Valid @RequestBody TransferRequest request) {
        walletService.transfer(fromId, request);
        return ResponseEntity.ok(Map.of("status", "Success", "message", "Transfer completed"));
    }
}