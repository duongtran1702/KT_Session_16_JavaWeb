package atmin.service;

import atmin.model.Wallet;
import atmin.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class WalletService {

    private final WalletRepository walletRepository;

    @Transactional(rollbackFor = RuntimeException.class)
    public void transferMoney(Long fromWalletId, Long toWalletId, Double amount) {
        Wallet walletA = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("The sender wallet not found."));

        walletA.setBalance(walletA.getBalance() - amount);
        walletRepository.save(walletA);

        if(true){
            throw new RuntimeException("System error! Rollback in progress...");
        }

        Wallet walletB = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("The receiving wallet not found."));
        walletB.setBalance(walletB.getBalance() + amount);
        walletRepository.save(walletB);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("System logs have been recorded: " + message);
    }
}