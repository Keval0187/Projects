public class Passenger {
    private String passengerId;
    private String passengerName;
    private int age;
    private String gender;

    public Passenger() {
    }

    public Passenger(String passengerId, String passengerName, int age, String gender) {
        this.passengerId = passengerId;
        this.passengerName = passengerName;
        setAge(age);
        this.gender = gender;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be greater than zero.");
        }
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void displayPassengerDetails() {
        System.out.println("Passenger ID: " + passengerId);
        System.out.println("Name: " + passengerName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}
