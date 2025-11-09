package edu.utsa.cs3443.bankmanagementsystemfx.model;

public class Teller extends Person {

    private String username;
    private String password;
    private int permission;

    public enum Permissions {
        //In binary: (-1): 111111...111
        //In binary: (1): 0001
        //0011
        //In binary: (2): 0010
        //In binary: (4): 0100

        pAll(-1),
        pListMembers(1),
        pAddNewMember(2),
        pDeleteMember(4),
        pUpdateMember(8),
        pFindMember(16);

        private int value;
        Permissions(int value) {
            this.value = -1;
        }

        public int getValue() {
            return this.value;
        }
    }

    public Teller(String firstName, String lastName, String email, String phoneNumber, String username, String password, int permission) {
        super(firstName, lastName, email, phoneNumber);
        this.username = username;
        this.password = password;
        this.permission = permission;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getPermission() {
        return permission;
    }

    public void setPermission(int permission) {
        this.permission = permission;
    }

    public boolean hasPermission(Permissions permissions) {
        //We want to check if the current Teller has the permission equal to the input argument
        //If the input permission = pAll
        if (this.permission == Permissions.pAll.getValue()) {
            return true;

        } else {
            return ((this.permission & permissions.getValue()) == permissions.getValue());
        }
    }

        public String toString() {
            // String superValue = super.toString();
            return String.format("%s, with userName: %s ", super.toString(), this.username);
    }
}
