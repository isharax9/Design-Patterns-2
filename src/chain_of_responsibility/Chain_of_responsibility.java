package chain_of_responsibility;

class HelpDesk {
    public void Handler(String issueType) {
        if (issueType.equals("basic")) {
            System.out.println("Handled by level 01");
        } else if (issueType.equals("intermediate")) {
            System.out.println("Handled by level 02");
        } else if (issueType.equals("advance")) {
            System.out.println("Handled by level 03");
        } else {
            System.out.println("Can't Handle the request");
        }
    }
}

public class Chain_of_responsibility {
    public static void main(String[] args) {
        HelpDesk h = new HelpDesk();
        h.Handler("advance");
    }
}