package ma.emsi.bankmanagement.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

/**
 * Entity representing a bank account.
 * Each account belongs to a customer and has a specific category (CHECKING or SAVINGS).
 */
@Entity
@Table(name = "bank_accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankAccount {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "current_balance")
    private double currentBalance;

    @Temporal(TemporalType.DATE)
    @Column(name = "opening_date")
    private Date openingDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private AccountCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    @ToString.Exclude
    private Customer owner;
}
