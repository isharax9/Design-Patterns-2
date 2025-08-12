package visitor;

// InsuranceCompanyApp.java

/**
 * Interface representing the "Visitable" or "Element" in the Visitor pattern.
 * All client types (Business, Individual) will implement this.
 */
interface Client {
    /**
     * Accepts a visitor and allows it to perform an operation on this client.
     * @param visitor The visitor performing the operation.
     */
    void accept(InsuranceOperationVisitor visitor);
}

/**
 * Concrete client class representing a Business.
 * Implements the Client interface.
 */
class Business implements Client {
    private double annualRevenue;
    private int employeeCount;

    public Business(double annualRevenue, int employeeCount) {
        this.annualRevenue = annualRevenue;
        this.employeeCount = employeeCount;
    }

    public double getAnnualRevenue() {
        return annualRevenue;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    /**
     * Implements the accept method to allow a visitor to operate on this Business object.
     * It calls the appropriate visit method on the visitor, passing itself.
     */
    @Override
    public void accept(InsuranceOperationVisitor visitor) {
        visitor.visit(this);
    }
}

/**
 * Concrete client class representing an Individual.
 * Implements the Client interface.
 */
class Individual implements Client {
    private String name;
    private int age;

    public Individual(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /**
     * Implements the accept method to allow a visitor to operate on this Individual object.
     * It calls the appropriate visit method on the visitor, passing itself.
     */
    @Override
    public void accept(InsuranceOperationVisitor visitor) {
        visitor.visit(this);
    }
}

/**
 * Interface representing the "Visitor" in the Visitor pattern.
 * Defines a visit method for each concrete type of client.
 */
interface InsuranceOperationVisitor {
    /**
     * Defines the operation to be performed when visiting a Business client.
     * @param business The Business client being visited.
     */
    void visit(Business business);

    /**
     * Defines the operation to be performed when visiting an Individual client.
     * @param individual The Individual client being visited.
     */
    void visit(Individual individual);
}

/**
 * Concrete visitor class responsible for calculating insurance premiums.
 * Implements the InsuranceOperationVisitor interface.
 */
class PremiumCalculatorVisitor implements InsuranceOperationVisitor {
    private double calculatedPremium; // Stores the premium calculated for the last visited client.

    public double getCalculatedPremium() {
        return calculatedPremium;
    }

    /**
     * Calculates the premium for a Business client based on its revenue and employee count.
     * This is a sample calculation.
     * @param business The Business client.
     */
    @Override
    public void visit(Business business) {
        // Example premium calculation: base + (revenue * factor) + (employees * cost_per_employee)
        this.calculatedPremium = 1000 + (business.getAnnualRevenue() * 0.005) + (business.getEmployeeCount() * 50);
        System.out.println("Calculated premium for Business (Revenue: " + String.format("%,.2f", business.getAnnualRevenue()) +
                ", Employees: " + business.getEmployeeCount() + "): $" + String.format("%,.2f", calculatedPremium));
    }

    /**
     * Calculates the premium for an Individual client based on their age.
     * This is a sample calculation.
     * @param individual The Individual client.
     */
    @Override
    public void visit(Individual individual) {
        // Example premium calculation: base + (age * factor)
        this.calculatedPremium = 500 + (individual.getAge() * 20);
        System.out.println("Calculated premium for Individual (Name: " + individual.getName() +
                ", Age: " + individual.getAge() + "): $" + String.format("%,.2f", calculatedPremium));
    }
}

/**
 * Concrete visitor class responsible for generating customer reports.
 * Implements the InsuranceOperationVisitor interface.
 */
class ReportGeneratorVisitor implements InsuranceOperationVisitor {

    /**
     * Generates a report for a Business client, displaying its details.
     * @param business The Business client.
     */
    @Override
    public void visit(Business business) {
        StringBuilder reportContent = new StringBuilder();
        reportContent.append("--- Business Client Report ---\n");
        reportContent.append("Type: Business\n");
        reportContent.append("Annual Revenue: $").append(String.format("%,.2f", business.getAnnualRevenue())).append("\n");
        reportContent.append("Employee Count: ").append(business.getEmployeeCount()).append("\n");
        reportContent.append("----------------------------\n");
        System.out.println(reportContent.toString());
    }

    /**
     * Generates a report for an Individual client, displaying their personal details.
     * @param individual The Individual client.
     */
    @Override
    public void visit(Individual individual) {
        StringBuilder reportContent = new StringBuilder();
        reportContent.append("--- Individual Client Report ---\n");
        reportContent.append("Type: Individual\n");
        reportContent.append("Name: ").append(individual.getName()).append("\n");
        reportContent.append("Age: ").append(individual.getAge()).append("\n");
        reportContent.append("------------------------------\n");
        System.out.println(reportContent.toString());
    }
}

/**
 * Main application class to demonstrate the usage of the Visitor pattern.
 */
public class InsuranceCompanyApp {
    public static void main(String[] args) {
        // Create a list of different client types
        Client[] clients = new Client[]{
                new Business(1500000.00, 50),
                new Individual("Alice Smith", 35),
                new Business(500000.00, 10),
                new Individual("Bob Johnson", 62),
                new Business(3000000.00, 120)
        };

        // Create instances of concrete visitors
        PremiumCalculatorVisitor premiumCalculator = new PremiumCalculatorVisitor();
        ReportGeneratorVisitor reportGenerator = new ReportGeneratorVisitor();

        System.out.println("=== Calculating Premiums for Clients ===");
        for (Client client : clients) {
            client.accept(premiumCalculator); // Each client accepts the premium calculator
        }

        System.out.println("\n=== Generating Reports for Clients ===");
        for (Client client : clients) {
            client.accept(reportGenerator); // Each client accepts the report generator
        }

        // --- Demonstrating extensibility: Adding a new operation (e.g., Audit) ---
        // A new visitor class can be added without modifying existing Client classes.
        System.out.println("\n=== Performing Audit on Clients (New Operation) ===");
        class AuditVisitor implements InsuranceOperationVisitor {
            @Override
            public void visit(Business business) {
                System.out.println("Auditing Business Client: Checking financials for revenue $" +
                        String.format("%,.2f", business.getAnnualRevenue()) + " and " +
                        business.getEmployeeCount() + " employees.");
                // Add specific audit logic for businesses here
            }

            @Override
            public void visit(Individual individual) {
                System.out.println("Auditing Individual Client: Verifying personal data for " +
                        individual.getName() + " (Age: " + individual.getAge() + ").");
                // Add specific audit logic for individuals here
            }
        }

        AuditVisitor auditVisitor = new AuditVisitor();
        for (Client client : clients) {
            client.accept(auditVisitor); // Each client accepts the new audit visitor
        }
    }
}