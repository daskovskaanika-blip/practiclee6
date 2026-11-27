package tatata;
public class Employee extends User {

    private String firstName;
    private String lastName;
    private String position;

    private String email;
    private String phone;

    public Employee(int id, String firstName, String lastName, String position) {
        super(id);

        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
    }

    @Override
    public void showInfo() {
        System.out.println("працівник: " + getFullName());
        System.out.println("посада: " + position);
    }

    @Override
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String getRole() {
        return "працівник";
    }

    @Override
    public void setContactInfo(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }

    @Override
    public String getContactInfo() {
        return "Email: " + email + ", телефон: " + phone;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id +
                ", name='" + getFullName() +
                "', position='" + position + "'}";
    }
}
