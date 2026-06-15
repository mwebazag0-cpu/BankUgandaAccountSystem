import ui.AccountOpeningForm;

public class Main {

    public static void main(String[] args) {

        javax.swing.SwingUtilities.invokeLater(() -> {

            AccountOpeningForm form =
                    new AccountOpeningForm();

            form.setVisible(true);

        });
    }
}