package ma.emsi.bankmanagement.repository;

import ma.emsi.bankmanagement.domain.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import ma.emsi.bankmanagement.domain.AccountCategory;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import java.util.List;

/**
 * Repository for BankAccount entity operations.
 * Automatically exposed as a REST resource at /v1/bankAccounts
 */
@RepositoryRestResource(collectionResourceRel = "bankAccounts", path = "bankAccounts")
public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    
    /**
     * Find all bank accounts by their category.
     * Exposed at: /v1/bankAccounts/search/byCategory?cat=SAVINGS
     */
    @RestResource(path = "byCategory")
    List<BankAccount> findByCategory(@Param("cat") AccountCategory category);
}
