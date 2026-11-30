import javax.swing.*;

/** Starts the Recursive File Lister GUI. */
public class RecursiveListerRunner
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new RecursiveListerFrame().setVisible(true));
    }
}
