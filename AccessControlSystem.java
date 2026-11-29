import java.util.Scanner;

interface AccessControl {
    String getRole();
    int getAccessLevel();
    boolean canAccess(int requiredLevel);
}

class Developer implements AccessControl {
    private final int accessLevel = 1;

    @Override
    public String getRole() {
        return "Developer";
    }

    @Override
    public int getAccessLevel() {
        return accessLevel;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return accessLevel >= requiredLevel;
    }
}

class Manager implements AccessControl {
    private final int accessLevel = 2;

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public int getAccessLevel() {
        return accessLevel;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return accessLevel >= requiredLevel;
    }
}

class Administrator implements AccessControl {
    private final int accessLevel = 3;

    @Override
    public String getRole() {
        return "Administrator";
    }

    @Override
    public int getAccessLevel() {
        return accessLevel;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return accessLevel >= requiredLevel;
    }
}

public class AccessControlSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roleType = sc.nextInt();
        int requiredLevel = sc.nextInt();

        AccessControl user; // interface reference -> runtime polymorphism

        if (roleType == 1) {
            user = new Developer();
        } else if (roleType == 2) {
            user = new Manager();
        } else {
            user = new Administrator();
        }

        System.out.println("Role: " + user.getRole());
        System.out.println("Access Level: " + user.getAccessLevel());
        System.out.println("Can Access: " + user.canAccess(requiredLevel));

        sc.close();
    }
}