package ma.emsi.bankmanagement.projection;

import ma.emsi.bankmanagement.domain.BankAccount;
import org.springframework.data.rest.core.config.Projection;

/**
 * Minimal projection showing only the account balance.
 * Useful for quick balance checks without full account details.
 */
@Projection(name = "balanceOnly", types = BankAccount.class)
public interface BalanceProjection {
    double getCurrentBalance();
}
