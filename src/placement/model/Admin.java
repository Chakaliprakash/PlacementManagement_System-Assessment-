package placement.model;

public class Admin extends User {

    public Admin(int id, String firstName, String lastName) {
        super(id, firstName, lastName);
    }

    @Override
    public void showProfile() {
        System.out.println("\n========== ADMIN PROFILE ==========");
        System.out.println("ID   : " + getId());
        System.out.println("Role : Administrator");
        System.out.println("Name : " + getFirstName() + " " + getLastName());
        System.out.println("===================================");
    }
}
