package ma.emsi.bankmanagement.projection;

import ma.emsi.bankmanagement.domain.Customer;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection for displaying customer summary information.
 * Used when only basic customer details are needed in the response.
 */
@Projection(name = "customerSummary", types = Customer.class)
public interface CustomerInfoProjection {
    String getFullName();
    String getEmailAddress();
}
