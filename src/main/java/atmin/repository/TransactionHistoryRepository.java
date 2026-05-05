package atmin.repository;

import atmin.model.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@SuppressWarnings("unused")
public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {

    Page<TransactionHistory> findByFromWalletIdOrToWalletId(Long fromId, Long toId, Pageable pageable);

    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :minAmount")
    List<TransactionHistory> findLargeTransactions(@Param("minAmount") Double minAmount);
}