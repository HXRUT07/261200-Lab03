//680610769 Piyarat Thammachaisu
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group: A, B, AB or O
    private String phoneNumber; // patient's phone number, e.g. 123-456-7890

    // Main constructor: every other constructor chains to this one.
    // Invalid input is replaced by a default value (see each comment).
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;
        if (1900 <= birthYear && birthYear <= 2026)  //born 1900-2026, no future child
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;          //assume that default birthyear is 2000
        if (30 <= height && height <= 300)  //Thai height range  30-300 cm
            this.height = height;
        else
            this.height = 160;              //average Thai height
        if (0.5 <= weight && weight <= 500) //Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;               // average Thai weight
        if (isValidBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown";    // blood group not tested yet
        if (isValidPhoneNumber(phoneNumber))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";   // no phone number on record
    }

    // Lab 3.1 constructor: blood group and phone number are not known yet
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    public Patient(){
        //if nothing is provided, id = 999 , name is "Unknown" , yob = 2026 , use default height and weight
        this(999,"Unknown",2026,160,60);
    }

    // Blood group must be A, B, AB or O (upper or lower case)
    private boolean isValidBloodGroup(String group) {
        if (group == null)
            return false;
        String upper = group.toUpperCase();
        return upper.equals("A") || upper.equals("B") || upper.equals("AB") || upper.equals("O");
    }

    // Phone number must contain only digits and dashes, with 9-10 digits
    private boolean isValidPhoneNumber(String phone) {
        if (phone == null || !phone.matches("[0-9-]+"))
            return false;
        int digitCount = phone.replace("-", "").length();
        return digitCount >= 9 && digitCount <= 10;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getBirthYear() {
        return birthYear;
    }
    public double getHeight() {
        return height;
    }
    public double getWeight() {
        return weight;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge(int currentYear){
        if (currentYear >= 2000)//assumption is that the system is used after  2000
            return currentYear - birthYear;
        return -1;//neg 1 is our flag
    }

    // BMI = weight (kg) / (height (m))^2
    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber;
    }
}
