package DecoraterAssigment;

import java.util.*;

// Permission Enum for Type Safety
enum Permission {
    PRESCRIBE_MEDICATION("prescribe_medication"),
    UPDATE_PATIENT_VITALS("update_patient_vitals"),
    VIEW_MEDICAL_HISTORY("view_medical_history"),
    ADMIN_ACCESS("admin_access"),
    SCHEDULE_SURGERY("schedule_surgery"),
    VIEW_REPORTS("view_reports");

    private final String value;

    Permission(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

// Component Interface
interface IUser {
    String getUsername();
    boolean hasPermission(String permission);
    Set<String> getRoles();
}

// Concrete Component
class BaseUser implements IUser {
    private String username;

    public BaseUser(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        this.username = username;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean hasPermission(String permission) {
        // Base users have no permissions by default
        return false;
    }

    @Override
    public Set<String> getRoles() {
        return new HashSet<>(Arrays.asList("Base User"));
    }

    @Override
    public String toString() {
        return String.format("%s [Roles: %s]", getUsername(), getRoles());
    }
}

// Decorator Abstract Class
abstract class UserRoleDecorator implements IUser {
    protected IUser decoratedUser;
    protected String roleName;

    public UserRoleDecorator(IUser decoratedUser, String roleName) {
        if (decoratedUser == null) {
            throw new IllegalArgumentException("Decorated user cannot be null");
        }
        if (roleName == null || roleName.trim().isEmpty()) {
            throw new IllegalArgumentException("Role name cannot be null or empty");
        }
        this.decoratedUser = decoratedUser;
        this.roleName = roleName;
    }

    @Override
    public String getUsername() {
        return decoratedUser.getUsername();
    }

    @Override
    public Set<String> getRoles() {
        Set<String> roles = new LinkedHashSet<>(decoratedUser.getRoles());
        roles.add(this.roleName);
        return roles;
    }

    @Override
    public String toString() {
        return String.format("%s [Roles: %s]", getUsername(), getRoles());
    }
}

// Concrete Decorators
class DoctorRole extends UserRoleDecorator {
    private static final Set<Permission> DOCTOR_PERMISSIONS = Set.of(
            Permission.PRESCRIBE_MEDICATION,
            Permission.VIEW_MEDICAL_HISTORY,
            Permission.SCHEDULE_SURGERY,
            Permission.VIEW_REPORTS
    );

    public DoctorRole(IUser decoratedUser) {
        super(decoratedUser, "Doctor");
    }

    @Override
    public boolean hasPermission(String permission) {
        return DOCTOR_PERMISSIONS.stream()
                .anyMatch(p -> p.getValue().equals(permission)) ||
                decoratedUser.hasPermission(permission);
    }
}

class NurseRole extends UserRoleDecorator {
    private static final Set<Permission> NURSE_PERMISSIONS = Set.of(
            Permission.UPDATE_PATIENT_VITALS,
            Permission.VIEW_MEDICAL_HISTORY
    );

    public NurseRole(IUser decoratedUser) {
        super(decoratedUser, "Nurse");
    }

    @Override
    public boolean hasPermission(String permission) {
        return NURSE_PERMISSIONS.stream()
                .anyMatch(p -> p.getValue().equals(permission)) ||
                decoratedUser.hasPermission(permission);
    }
}

class AdminRole extends UserRoleDecorator {
    public AdminRole(IUser decoratedUser) {
        super(decoratedUser, "Administrator");
    }

    @Override
    public boolean hasPermission(String permission) {
        // Admins have ALL permissions
        return true;
    }
}

class SupervisorRole extends UserRoleDecorator {
    private static final Set<Permission> SUPERVISOR_PERMISSIONS = Set.of(
            Permission.VIEW_MEDICAL_HISTORY,
            Permission.UPDATE_PATIENT_VITALS,
            Permission.VIEW_REPORTS
    );

    public SupervisorRole(IUser decoratedUser) {
        super(decoratedUser, "Supervisor");
    }

    @Override
    public boolean hasPermission(String permission) {
        return SUPERVISOR_PERMISSIONS.stream()
                .anyMatch(p -> p.getValue().equals(permission)) ||
                decoratedUser.hasPermission(permission);
    }
}

// Client Code - Enhanced Demo
public class EnhancedRoleManagementDemo {
    public static void main(String[] args) {
        System.out.println("=== Healthcare Role Management System ===");
        System.out.println("Demonstrating Decorator Design Pattern\n");

        // Basic roles
        demonstrateBasicRoles();

        // Role stacking (The real power of Decorator!)
        demonstrateRoleStacking();

        // Permission hierarchy
        demonstratePermissionHierarchy();

        // Edge cases
        demonstrateEdgeCases();
    }

    private static void demonstrateBasicRoles() {
        System.out.println("1. BASIC ROLE DEMONSTRATION:");
        System.out.println("─".repeat(40));

        IUser doctor = new DoctorRole(new BaseUser("Dr. Smith"));
        printUserInfo(doctor);

        IUser nurse = new NurseRole(new BaseUser("Nurse Joy"));
        printUserInfo(nurse);

        System.out.println();
    }

    private static void demonstrateRoleStacking() {
        System.out.println("2. ROLE STACKING (Multiple Decorators):");
        System.out.println("─".repeat(40));

        // A doctor who also has administrative duties
        IUser doctorAdmin = new AdminRole(new DoctorRole(new BaseUser("Dr. House")));
        System.out.println("🏥 Doctor + Admin:");
        printUserInfo(doctorAdmin);

        // A nurse who also supervises
        IUser supervisorNurse = new SupervisorRole(new NurseRole(new BaseUser("Head Nurse Mary")));
        System.out.println("👩‍⚕️ Nurse + Supervisor:");
        printUserInfo(supervisorNurse);

        // Triple role stacking!
        IUser superUser = new AdminRole(new SupervisorRole(new DoctorRole(new BaseUser("Chief Medical Officer"))));
        System.out.println("⭐ Doctor + Supervisor + Admin:");
        printUserInfo(superUser);

        System.out.println();
    }

    private static void demonstratePermissionHierarchy() {
        System.out.println("3. PERMISSION HIERARCHY COMPARISON:");
        System.out.println("─".repeat(40));

        String[] testPermissions = {
                "prescribe_medication",
                "update_patient_vitals",
                "view_medical_history",
                "admin_access",
                "schedule_surgery",
                "view_reports"
        };

        IUser baseUser = new BaseUser("John Doe");
        IUser nurse = new NurseRole(new BaseUser("Nurse Alice"));
        IUser doctor = new DoctorRole(new BaseUser("Dr. Bob"));
        IUser admin = new AdminRole(new BaseUser("System Admin"));

        System.out.printf("%-25s %-12s %-12s %-12s %-12s%n",
                "Permission", "Base User", "Nurse", "Doctor", "Admin");
        System.out.println("─".repeat(75));

        for (String permission : testPermissions) {
            System.out.printf("%-25s %-12s %-12s %-12s %-12s%n",
                    permission,
                    baseUser.hasPermission(permission) ? "✓" : "✗",
                    nurse.hasPermission(permission) ? "✓" : "✗",
                    doctor.hasPermission(permission) ? "✓" : "✗",
                    admin.hasPermission(permission) ? "✓" : "✗"
            );
        }

        System.out.println();
    }

    private static void demonstrateEdgeCases() {
        System.out.println("4. EDGE CASES & VALIDATION:");
        System.out.println("─".repeat(40));

        // Test unknown permission
        IUser doctor = new DoctorRole(new BaseUser("Dr. Test"));
        System.out.println("Testing unknown permission 'delete_hospital':");
        System.out.println("Doctor has permission: " + doctor.hasPermission("delete_hospital"));

        // Show role accumulation
        System.out.println("\nRole accumulation example:");
        IUser multiRole = new SupervisorRole(new NurseRole(new BaseUser("Multi Role User")));
        System.out.println("User: " + multiRole.getUsername());
        System.out.println("Accumulated roles: " + multiRole.getRoles());

        System.out.println();
    }

    private static void printUserInfo(IUser user) {
        System.out.println("👤 User: " + user.getUsername());
        System.out.println("🏷️  Roles: " + user.getRoles());
        System.out.println("🔑 Key Permissions:");

        String[] keyPermissions = {
                "prescribe_medication",
                "update_patient_vitals",
                "view_medical_history",
                "admin_access"
        };

        for (String permission : keyPermissions) {
            String status = user.hasPermission(permission) ? "✅" : "❌";
            System.out.println("   " + status + " " + permission.replace("_", " "));
        }
        System.out.println();
    }
}
