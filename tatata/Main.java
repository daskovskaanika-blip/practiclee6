package tatata;
public class Main {

    public static void main(String[] args) {

        TimeRecord.systemInfo();

        System.out.println();

        User employee = ObjectFactory.createEmployee(
                1, "Вероніка", "Дашковська", "програміст"
        );

        employee.setContactInfo(
                "veronika@company.com",
                "+380501234567"
        );

        User admin = ObjectFactory.createAdmin(
                1, "головний Адмін", "admin", "SUPER_ADMIN"
        );

        TimeRecord workDay = ObjectFactory.createWorkDay(
                1, 1, "29.09.26", "09:00", "18:00", 8.0
        );

        TimeRecord remoteDay = ObjectFactory.createRemoteWorkDay(
                2, 1, "30.09.26", "10:00", "18:00", 7.0
        );

        System.out.println("=== інформація про працівника ===");
        employee.showInfo();

        System.out.println("контакти: " + employee.getContactInfo());

        System.out.println();

        System.out.println("=== інформація про адміністратора ===");
        admin.showInfo();

        System.out.println();

        System.out.println("=== робочий час ===");

        workDay.startWork();
        workDay.endWork();

        System.out.println();

        remoteDay.startWork();
        remoteDay.endWork();

        System.out.println();

        System.out.println("=== перегляд записів адміністратором ===");

        Admin administrator = (Admin) admin;

        administrator.viewEmployeeInfo(employee);
        administrator.viewTimeRecord(workDay);
        administrator.viewTimeRecord(remoteDay);

        System.out.println();

        DatabaseStorage.showAllStorageData();
    }
}
