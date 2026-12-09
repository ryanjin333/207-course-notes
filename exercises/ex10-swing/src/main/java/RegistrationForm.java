import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * Press ▶ on {@code main} to open the window.
 *
 * There is no automated test for this exercise: you check it by running it and
 * comparing with the picture. See "4.5 Testing UI code" for why UI layout is
 * usually verified by eye rather than by a test.
 *
 * Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

  public static JPanel buildForm() {
    JPanel firstNameRow = new JPanel();
    JLabel firstNameLabel = new JLabel("First name:");
    JTextField firstNameField = new JTextField(12);
    firstNameLabel.setLabelFor(firstNameField);
    firstNameRow.add(firstNameLabel);
    firstNameRow.add(firstNameField);

    JPanel lastNameRow = new JPanel();
    JLabel lastNameLabel = new JLabel("Last name:");
    JTextField lastNameField = new JTextField(12);
    lastNameLabel.setLabelFor(lastNameField);
    lastNameRow.add(lastNameLabel);
    lastNameRow.add(lastNameField);

    JPanel buttonRow = new JPanel();
    buttonRow.add(new JButton("Submit"));
    buttonRow.add(new JButton("Cancel"));

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    panel.add(firstNameRow);
    panel.add(lastNameRow);
    panel.add(buttonRow);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
