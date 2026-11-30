import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;

/**
 * Swing GUI that lets the user pick a directory with a JFileChooser
 * and then recursively lists every file in that directory and its sub-directories.
 */
public class RecursiveListerFrame extends JFrame
{
    private final JTextArea fileArea;
    private final JLabel statusLabel;
    private int fileCount;

    public RecursiveListerFrame()
    {
        super("Recursive File Lister");

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
        mainPanel.setBackground(new Color(245, 247, 250));

        // Title
        JLabel titleLabel = new JLabel("Recursive File Lister", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(new Color(40, 60, 110));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // File display area
        fileArea = new JTextArea(22, 60);
        fileArea.setEditable(false);
        fileArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(fileArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Files"));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons and status
        JButton startButton = new JButton("Start");
        JButton quitButton = new JButton("Quit");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        startButton.addActionListener(e -> chooseDirectory());
        quitButton.addActionListener(e -> System.exit(0));

        statusLabel = new JLabel("Click Start to choose a directory.");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        buttonPanel.setOpaque(false);
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);
        bottomPanel.add(statusLabel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    /** Shows a JFileChooser that only allows directories, then lists the chosen one. */
    private void chooseDirectory()
    {
        JFileChooser chooser = new JFileChooser(new File(System.getProperty("user.dir")));
        chooser.setDialogTitle("Choose a directory to list");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
        {
            listDirectory(chooser.getSelectedFile());
        }
    }

    /** Clears the display and starts the recursive listing at the given directory. */
    public void listDirectory(File directory)
    {
        fileArea.setText("Listing: " + directory.getAbsolutePath() + "\n\n");
        fileCount = 0;
        listFiles(directory, "");
        fileArea.setCaretPosition(0);
        statusLabel.setText("Found " + fileCount + " files in " + directory.getName()
                + " and its sub-directories.");
    }

    /**
     * Recursive method: displays every file in the folder and recurses on each sub-folder.
     * The terminal condition is reaching a plain file, which is simply displayed.
     */
    private void listFiles(File folder, String indent)
    {
        File[] entries = folder.listFiles();
        if (entries == null)
        {
            return; // folder could not be read
        }

        for (File entry : entries)
        {
            if (entry.isDirectory())
            {
                fileArea.append(indent + "[" + entry.getName() + "]\n");
                listFiles(entry, indent + "    ");   // recursive call on the sub-folder
            }
            else
            {
                fileArea.append(indent + entry.getName() + "\n");   // terminal condition
                fileCount++;
            }
        }
    }
}
