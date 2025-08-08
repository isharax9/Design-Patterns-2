package prototype;

import java.util.HashMap;
import java.util.Map;

// Step 1: Prototype Interface
interface Document extends Cloneable {
    Document clone();
    void printDetails();
}

// Step 2: Concrete Prototypes
class Invoice implements Document {
    private String invoiceNumber;
    private String customerName;
    private double amount;

    public Invoice(String invoiceNumber, String customerName, double amount) {
        this.invoiceNumber = invoiceNumber;
        this.customerName = customerName;
        this.amount = amount;
    }

    private Invoice(Invoice source) {
        this.invoiceNumber = source.invoiceNumber;
        this.customerName = source.customerName;
        this.amount = source.amount;
    }

    @Override
    public Document clone() {
        return new Invoice(this);
    }

    @Override
    public void printDetails() {
        System.out.println("--- Invoice ---");
        System.out.println("Invoice Number: " + invoiceNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Amount: $" + String.format("%.2f", amount));
        System.out.println("----------------\n");
    }

    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setAmount(double amount) { this.amount = amount; }
}

class Resume implements Document {
    private String name;
    private String experience;
    private String education;

    public Resume(String name, String experience, String education) {
        this.name = name;
        this.experience = experience;
        this.education = education;
    }

    private Resume(Resume source) {
        this.name = source.name;
        this.experience = source.experience;
        this.education = source.education;
    }

    @Override
    public Document clone() {
        return new Resume(this);
    }

    @Override
    public void printDetails() {
        System.out.println("--- Resume ---");
        System.out.println("Name: " + name);
        System.out.println("Experience: " + experience);
        System.out.println("Education: " + education);
        System.out.println("--------------\n");
    }

    public void setName(String name) { this.name = name; }
    public void setExperience(String experience) { this.experience = experience; }
    public void setEducation(String education) { this.education = education; }
}

class Letter implements Document {
    private String recipient;
    private String subject;
    private String body;

    public Letter(String recipient, String subject, String body) {
        this.recipient = recipient;
        this.subject = subject;
        this.body = body;
    }

    private Letter(Letter source) {
        this.recipient = source.recipient;
        this.subject = source.subject;
        this.body = source.body;
    }

    @Override
    public Document clone() {
        return new Letter(this);
    }

    @Override
    public void printDetails() {
        System.out.println("--- Letter ---");
        System.out.println("Recipient: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);
        System.out.println("--------------\n");
    }

    public void setRecipient(String recipient) { this.recipient = recipient; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setBody(String body) { this.body = body; }
}

// Step 3: Registry
class DocumentRegistry {
    Map<String, Document> cache = new HashMap<>();

    public DocumentRegistry() {
        cache.put("invoiceTemplate", new Invoice("INV-000", "Default Customer", 0.00));
        cache.put("resumeTemplate", new Resume("John Doe", "Entry Level", "B.Sc. Computer Science"));
        cache.put("letterTemplate", new Letter("Recipient Name", "General Subject", "Dear Sir/Madam, this is a generic letter template."));
    }

    public void addDocument(String key, Document document) {
        cache.put(key, document);
    }

    public Document getDocument(String key) {
        Document prototype = cache.get(key);
        if (prototype != null) {
            return prototype.clone();
        }
        return null;
    }
}

// Main Class
public class DocumentManagementSystem {
    public static void main(String[] args) {
        DocumentRegistry registry = new DocumentRegistry();

        System.out.println("--- Original Templates ---");
        registry.addDocument("invoiceTemplate", new Invoice("INV-TEMPLATE", "Template Co.", 999.99));
        registry.addDocument("resumeTemplate", new Resume("Template User", "Template Experience", "Template Education"));
        registry.addDocument("letterTemplate", new Letter("Template Recipient", "Template Subject", "This is the body of the letter template."));

        System.out.println("\n--- Creating New Documents by Cloning ---");

        Invoice newInvoice = (Invoice) registry.getDocument("invoiceTemplate");
        if (newInvoice != null) {
            newInvoice.setInvoiceNumber("INV-2025-001");
            newInvoice.setCustomerName("Acme Corp.");
            newInvoice.setAmount(1250.75);
            newInvoice.printDetails();
        }

        Invoice anotherInvoice = (Invoice) registry.getDocument("invoiceTemplate");
        if (anotherInvoice != null) {
            anotherInvoice.setInvoiceNumber("INV-2025-002");
            anotherInvoice.setCustomerName("Globex Inc.");
            anotherInvoice.setAmount(500.00);
            anotherInvoice.printDetails();
        }

        Resume newResume = (Resume) registry.getDocument("resumeTemplate");
        if (newResume != null) {
            newResume.setName("Alice Smith");
            newResume.setExperience("5 years as Software Engineer");
            newResume.setEducation("M.Sc. Computer Science, Stanford University");
            newResume.printDetails();
        }

        Letter newLetter = (Letter) registry.getDocument("letterTemplate");
        if (newLetter != null) {
            newLetter.setRecipient("Dr. Emily White");
            newLetter.setSubject("Regarding Project X");
            newLetter.setBody("Dear Dr. White,\n\nThis letter is to inform you about the progress of Project X. We anticipate completion by end of next quarter.\n\nSincerely,\n[Your Name]");
            newLetter.printDetails();
        }

        System.out.println("\n--- Verifying Original Templates (should remain unchanged) ---");
        ((Invoice)registry.cache.get("invoiceTemplate")).printDetails();
        ((Resume)registry.cache.get("resumeTemplate")).printDetails();
        ((Letter)registry.cache.get("letterTemplate")).printDetails();
    }
}