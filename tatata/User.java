package tatata;
public abstract class User {

    protected int id;

    public User(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract void showInfo();

    public abstract String getFullName();

    public abstract String getRole();

    public abstract void setContactInfo(String email, String phone);

    public abstract String getContactInfo();
}
