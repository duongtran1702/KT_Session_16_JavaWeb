package atmin.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "wallets")
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double balance;

    @OneToMany(mappedBy = "fromWallet", cascade = CascadeType.ALL)
    private List<TransactionHistory> sentTransactions;

    @OneToMany(mappedBy = "toWallet", cascade = CascadeType.ALL)
    private List<TransactionHistory> receivedTransactions;
}
