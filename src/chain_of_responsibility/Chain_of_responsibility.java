package chain_of_responsibility;

// 1. The Request Class
class ApprovalRequest {
    private double amount;
    private String description;

    public ApprovalRequest(double amount, String description) {
        this.amount = amount;
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Request [Description: '" + description + "', Amount: $" + amount + "]";
    }
}

// 2. Abstract Handler
abstract class Approver {
    protected Approver nextApprover;

    /**
     * Sets the next approver in the chain.
     * @param nextApprover The next handler in the chain.
     */
    public void setNextApprover(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    /**
     * Abstract method to process the request.
     * Concrete handlers will implement this.
     * @param request The request to be processed.
     */
    public abstract void processRequest(ApprovalRequest request);
}

// 3. Concrete Handlers
class ManagerApprover extends Approver {
    private static final double MAX_AMOUNT_CAN_APPROVE = 1000;

    @Override
    public void processRequest(ApprovalRequest request) {
        if (request.getAmount() <= MAX_AMOUNT_CAN_APPROVE) {
            System.out.println("Manager approves " + request + ".");
        } else if (nextApprover != null) {
            System.out.println("Manager cannot approve " + request + ". Passing to Director.");
            nextApprover.processRequest(request);
        } else {
            System.out.println("Request for " + request + " cannot be approved by any current approver (Manager is last).");
        }
    }
}

class DirectorApprover extends Approver {
    private static final double MAX_AMOUNT_CAN_APPROVE = 5000;

    @Override
    public void processRequest(ApprovalRequest request) {
        if (request.getAmount() <= MAX_AMOUNT_CAN_APPROVE) {
            System.out.println("Director approves " + request + ".");
        } else if (nextApprover != null) {
            System.out.println("Director cannot approve " + request + ". Passing to VP.");
            nextApprover.processRequest(request);
        } else {
            System.out.println("Request for " + request + " cannot be approved by any current approver (Director is last).");
        }
    }
}

class VPApprover extends Approver {
    private static final double MAX_AMOUNT_CAN_APPROVE = 20000; // VP has a higher approval limit

    @Override
    public void processRequest(ApprovalRequest request) {
        if (request.getAmount() <= MAX_AMOUNT_CAN_APPROVE) {
            System.out.println("VP approves " + request + ".");
        } else if (nextApprover != null) {
            // In this specific scenario, VP is the highest authority shown.
            // If there was a higher authority (e.g., CEO), it would be passed here.
            System.out.println("VP cannot approve " + request + ". Passing to next (if any).");
            nextApprover.processRequest(request);
        } else {
            System.out.println("Request for " + request + " is too high and cannot be approved by any current approver (VP is last).");
        }
    }
}

// 4. Main Client Class
public class Chain_of_responsibility {
    public static void main(String[] args) {
        // 1. Create the chain of approvers
        Approver manager = new ManagerApprover();
        Approver director = new DirectorApprover();
        Approver vp = new VPApprover();

        // 2. Set up the chain order: Manager -> Director -> VP
        manager.setNextApprover(director);
        director.setNextApprover(vp);
        // VP does not have a next approver, so its 'nextApprover' remains null.

        // 3. Create various expense requests
        ApprovalRequest req1_officeSupplies = new ApprovalRequest(450, "Office Supplies Purchase");
        ApprovalRequest req2_softwareLicense = new ApprovalRequest(3200, "New Software License");
        ApprovalRequest req3_serverUpgrade = new ApprovalRequest(9500, "Server Hardware Upgrade");
        ApprovalRequest req4_buildingRenovation = new ApprovalRequest(25000, "Office Building Renovation"); // Exceeds all limits

        System.out.println("--- Processing Request 1 (Manager level) ---");
        manager.processRequest(req1_officeSupplies);
        System.out.println("\n--------------------------------------------\n");

        System.out.println("--- Processing Request 2 (Director level) ---");
        manager.processRequest(req2_softwareLicense);
        System.out.println("\n--------------------------------------------\n");

        System.out.println("--- Processing Request 3 (VP level) ---");
        manager.processRequest(req3_serverUpgrade);
        System.out.println("\n--------------------------------------------\n");

        System.out.println("--- Processing Request 4 (Exceeds all limits) ---");
        manager.processRequest(req4_buildingRenovation);
        System.out.println("\n--------------------------------------------\n");
    }
}