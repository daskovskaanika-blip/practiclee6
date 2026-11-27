package tatata;
public class Admin extends User {

    private String fullName;
    private String login;
    private String role;

    public Admin(int id, String fullName, String login, String role) {
        super(id);

        this.fullName = fullName;
        this.login = login;
        this.role = role;
    }

    @Override
    public void showInfo() {
        System.out.println("aдміністратор: " + fullName);
        System.out.println("логін: " + login);
        System.out.println("роль: " + role);
    }

    @Override
    public String getFullName() {
        return fullName;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public void setContactInfo(String email, String phone) {
        System.out.println("контакти адміністратора не змінюються.");
    }

    @Override
    public String getContactInfo() {
        return "контактні дані відсутні";
    }

    public void viewEmployeeInfo(User employee) {
        System.out.println("адміністратор переглядає працівника:");
        employee.showInfo();
    }

    public void viewTimeRecord(TimeRecord record) {
        System.out.println("адміністратор переглядає запис:");
        record.processRecord();
    }

    @Override
    public String toString() {
        return "Admin{id=" + id +
                ", name='" + fullName +
                "', role='" + role + "'}";
    }
}
