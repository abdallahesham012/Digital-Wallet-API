package com.abdallah.wallet.repositories;

import com.abdallah.wallet.entities.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {

    @Query("SELECT t FROM Transaction t WHERE t.wallet.id = :walletId OR t.receiverWallet.id = :walletId ORDER BY t.timeStamp DESC")
    Page<Transaction> findWalletHistory(@Param("walletId") Long walletId, Pageable pageable);
}
