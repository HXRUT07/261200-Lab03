public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Lab 3.2: valid patient with blood group and phone number
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println();

        // Invalid blood group and phone number -> default "Unknown"
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "X", "abc");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", invalidPt.getBMI());
        System.out.println();

        // Lab 3.1 constructor still works (chains to the new one)
        Patient oldStyle = new Patient(1003, "Jai Foofong", 2006, 170.0, 55.0);
        System.out.println(oldStyle.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", oldStyle.getBMI());
        System.out.println();

        // No-argument constructor
        Patient unknown = new Patient();
        System.out.println(unknown.getDetails(currentYear));
    }
}
