package ma.emsi.bankmanagement.projection;

import ma.emsi.bankmanagement.domain.AccountCategory;
import ma.emsi.bankmanagement.domain.BankAccount;
import org.springframework.data.rest.core.config.Projection;

/**
 * Compact view projection for bank accounts.
 * Provides balance and category information, ideal for mobile or summary views.
 */
@Projection(name = "compactView", types = BankAccount.class)
public interface AccountSummaryProjection {
    double getCurrentBalance();
    AccountCategory getCategory();
}
