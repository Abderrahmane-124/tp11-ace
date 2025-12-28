package ma.emsi.bankmanagement;

import ma.emsi.bankmanagement.domain.BankAccount;
import ma.emsi.bankmanagement.domain.AccountCategory;
import ma.emsi.bankmanagement.repository.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.Random;

import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import ma.emsi.bankmanagement.domain.Customer;
import ma.emsi.bankmanagement.repository.CustomerRepository;

/**
 * Main entry point for the Bank Management API application.
 * This application provides RESTful endpoints for managing customers and their bank accounts.
 */
@SpringBootApplication
public class BankManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankManagementApplication.class, args);
    }

    /**
     * Initializes the database with sample data on application startup.
     * Also configures REST to expose entity IDs in responses.
     */
    @Bean
    CommandLineRunner initializeDatabase(
            BankAccountRepository accountRepository, 
            CustomerRepository customerRepository, 
            RepositoryRestConfiguration restConfig) {
        
        return args -> {
            // Configure REST to include entity IDs in JSON responses
            restConfig.exposeIdsFor(BankAccount.class);
            restConfig.exposeIdsFor(Customer.class);
            
            // Create sample customers
            Customer firstCustomer = customerRepository.save(
                new Customer(null, "Sarah Johnson", "sarah.johnson@email.com", null));
            Customer secondCustomer = customerRepository.save(
                new Customer(null, "Michael Chen", "m.chen@email.com", null));
            
            // Create sample bank accounts with random balances
            Random random = new Random(42);
            accountRepository.save(new BankAccount(
                null, 
                1000 + random.nextDouble() * 9000, 
                new Date(), 
                AccountCategory.SAVINGS, 
                firstCustomer));
            accountRepository.save(new BankAccount(
                null, 
                500 + random.nextDouble() * 4500, 
                new Date(), 
                AccountCategory.CHECKING, 
                firstCustomer));
            accountRepository.save(new BankAccount(
                null, 
                2000 + random.nextDouble() * 8000, 
                new Date(), 
                AccountCategory.SAVINGS, 
                secondCustomer));

            // Log created accounts to console
            System.out.println("=== Bank Accounts Initialized ===");
            accountRepository.findAll().forEach(account -> {
                System.out.println("Account #" + account.getId() + 
                    " | Balance: $" + String.format("%.2f", account.getCurrentBalance()) +
                    " | Category: " + account.getCategory());
            });
        };
    }
}
