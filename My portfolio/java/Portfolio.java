public class Portfolio {
    private final String name = "Dirk";
    private final String role = "3rd Year Aspiring Web Developer";
    private final String email = "dirkdwyanemalvarosa@gmail.com";

    public String getName() { return name; }
    public String getRole() { return role; }
    public String getEmail() { return email; }

    public static void main(String[] args) {
        Portfolio profile = new Portfolio();
        System.out.println("Developer: " + profile.getName());
        System.out.println("Role: " + profile.getRole());
        System.out.println("Email: " + profile.getEmail());
    }
}
