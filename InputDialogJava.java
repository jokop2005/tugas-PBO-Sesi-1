import javax.swing.JOptionPane;

public class InputDialogJava {
    public static void main(String[] args) {
        // Menampilkan Input Dialog
        String pelajaran = JOptionPane.showInputDialog(null, "Anda sedang belajar apa?");

        if (pelajaran != null) {
            JOptionPane.showMessageDialog(null, "Belajar " + pelajaran + " sangat mudah");
        }
    }
}