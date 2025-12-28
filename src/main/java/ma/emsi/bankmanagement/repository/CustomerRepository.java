package ma.emsi.bankmanagement.repository;

import ma.emsi.bankmanagement.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * Repository for Customer entity operations.
 * Automatically exposed as a REST resource at /v1/customers
 */
@RepositoryRestResource(collectionResourceRel = "customers", path = "customers")
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
