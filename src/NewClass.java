import javax.swing.*;

public class NewClass {
    public static void main(String[] args) {
        String name = "Caroline";     // Change to your real name
        String surname = "Olga";      // Change to your real surname
        
        JOptionPane.showMessageDialog(null, 
            "Name: " + name + "\nSurname: " + surname,
            "Student Details", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}
