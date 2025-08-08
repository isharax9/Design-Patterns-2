package prototype;

import java.util.HashMap;
import java.util.Map;

/**
 * Single-file demo of the Prototype Design Pattern for a Document Management System.
 *
 * - Abstract prototype: DocumentPrototype (implements clone with deep copy of mutable fields)
 * - Concrete prototypes: InvoiceTemplate, ResumeTemplate, LetterTemplate
 * - PrototypeRegistry: register prototypes and create clones by name
 *
 * Usage: PrototypeDemo.main demonstrates cloning and customizing clones.
 */
public class PrototypeDemo {
    public static void main(String[] args) {
        // 1) Create and register base templates
        PrototypeRegistry registry = new PrototypeRegistry();
        registry.register("invoice", new InvoiceTemplate());
        registry.register("resume", new ResumeTemplate());
        registry.register("letter", new LetterTemplate());

        // 2) Clone templates to create new documents (like duplicating templates in an editor)
        DocumentPrototype invoice1 = registry.create("invoice");
        invoice1.setField("InvoiceNumber", "INV-1001");
        invoice1.setField("BillTo", "Acme Corp");
        invoice1.setField("Amount", "$4,200.00");

        DocumentPrototype invoice2 = registry.create("invoice");
        invoice2.setField("InvoiceNumber", "INV-1002");
        invoice2.setField("BillTo", "Beta LLC");
        invoice2.setField("Amount", "$1,250.00");

        DocumentPrototype resume1 = registry.create("resume");
        resume1.setField("Name", "Alice Johnson");
        resume1.setField("Title", "Senior Cloud Engineer");
        resume1.setField("Summary", "10+ years building resilient systems.");

        DocumentPrototype letter1 = registry.create("letter");
        letter1.setField("To", "Hiring Manager");
        letter1.setField("Body", "I am writing to apply for the advertised position...");

        // 3) Render documents (simulate showing to user)
        System.out.println("--- Invoice 1 ---");
        System.out.println(invoice1.render());

        System.out.println("--- Invoice 2 ---");
        System.out.println(invoice2.render());

        System.out.println("--- Resume 1 ---");
        System.out.println(resume1.render());

        System.out.println("--- Letter 1 ---");
        System.out.println(letter1.render());

        // 4) Demonstrate that modifying a clone does not affect prototype or other clones
        System.out.println("--- Sanity Check (prototype isolation) ---");
        DocumentPrototype invoice3 = registry.create("invoice"); // fresh clone
        System.out.println("Invoice3 (should be template defaults):\n" + invoice3.render());
    }
}

/**
 * Abstract prototype for documents.
 * Implements Cloneable and provides a clone method that does a shallow clone + deep copy of mutable fields.
 */
abstract class DocumentPrototype implements Cloneable {
    protected String title;
    protected Map<String, String> fields = new HashMap<>();

    protected DocumentPrototype(String title) {
        this.title = title;
    }

    /**
     * Clone with defensive copy of mutable members.
     */
    @Override
    public DocumentPrototype clone() {
        try {
            DocumentPrototype copy = (DocumentPrototype) super.clone();
            // Deep copy the mutable map so clones don't share same map instance
            copy.fields = new HashMap<>(this.fields);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Clone not supported", e);
        }
    }

    /**
     * Convenience wrapper: concrete classes should implement clonePrototype to return their specific type.
     */
    public abstract DocumentPrototype clonePrototype();

    public void setField(String key, String value) {
        fields.put(key, value);
    }

    public String getField(String key) {
        return fields.get(key);
    }

    /**
     * Simulated rendering of document content — combines template default fields plus custom ones.
     */
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append("Title: ").append(title).append("\n");
        for (Map.Entry<String, String> e : fields.entrySet()) {
            sb.append(e.getKey()).append(": ").append(e.getValue()).append("\n");
        }
        return sb.toString();
    }
}

/**
 * Concrete Prototype: Invoice
 */
class InvoiceTemplate extends DocumentPrototype {
    public InvoiceTemplate() {
        super("Invoice Template");
        // default placeholders
        fields.put("InvoiceNumber", "<invoice_number>");
        fields.put("Date", "<date>");
        fields.put("BillTo", "<bill_to>");
        fields.put("Amount", "<amount>");
        fields.put("Notes", "Thank you for your business.");
    }

    @Override
    public DocumentPrototype clonePrototype() {
        return (InvoiceTemplate) this.clone();
    }
}

/**
 * Concrete Prototype: Resume
 */
class ResumeTemplate extends DocumentPrototype {
    public ResumeTemplate() {
        super("Resume Template");
        fields.put("Name", "<your_name>");
        fields.put("Title", "<profession>");
        fields.put("Summary", "<summary>");
        fields.put("Experience", "<experience_list>");
        fields.put("Education", "<education_list>");
    }

    @Override
    public DocumentPrototype clonePrototype() {
        return (ResumeTemplate) this.clone();
    }
}

/**
 * Concrete Prototype: Letter
 */
class LetterTemplate extends DocumentPrototype {
    public LetterTemplate() {
        super("Letter Template");
        fields.put("From", "<sender_name>");
        fields.put("To", "<recipient>");
        fields.put("Date", "<date>");
        fields.put("Subject", "<subject>");
        fields.put("Body", "<body>");
        fields.put("Signature", "<signature>");
    }

    @Override
    public DocumentPrototype clonePrototype() {
        return (LetterTemplate) this.clone();
    }
}

/**
 * Registry that stores named prototypes and creates clones on demand.
 */
class PrototypeRegistry {
    private final Map<String, DocumentPrototype> prototypes = new HashMap<>();

    public void register(String name, DocumentPrototype prototype) {
        prototypes.put(name.toLowerCase(), prototype);
    }

    /**
     * Return a clone of the named prototype. Returns null if not found.
     */
    public DocumentPrototype create(String name) {
        DocumentPrototype prototype = prototypes.get(name.toLowerCase());
        if (prototype == null) return null;
        return prototype.clonePrototype();
    }
}
