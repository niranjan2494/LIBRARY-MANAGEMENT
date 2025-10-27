import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Book {
    String title, author;
    boolean isIssued;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    @Override
    public String toString() {
        return title + " by " + author + (isIssued ? " (Issued)" : "");
    }
}

public class LibraryManagement extends JFrame implements ActionListener {
    private JTextField titleField, authorField;
    private JTextArea displayArea;
    private ArrayList<Book> books = new ArrayList<>();

    public LibraryManagement() {
        setTitle("Library Management System");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel titleLabel = new JLabel("Book Title:");
        titleLabel.setBounds(30, 30, 100, 30);
        add(titleLabel);

        titleField = new JTextField();
        titleField.setBounds(120, 30, 200, 30);
        add(titleField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(30, 70, 100, 30);
        add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(120, 70, 200, 30);
        add(authorField);

        JButton addButton = new JButton("Add Book");
        addButton.setBounds(350, 30, 100, 30);
        addButton.addActionListener(this);
        add(addButton);

        JButton issueButton = new JButton("Issue Book");
        issueButton.setBounds(350, 70, 100, 30);
        issueButton.addActionListener(this);
        add(issueButton);

        JButton returnButton = new JButton("Return Book");
        returnButton.setBounds(350, 110, 100, 30);
        returnButton.addActionListener(this);
        add(returnButton);

        JButton viewButton = new JButton("View All");
        viewButton.setBounds(350, 150, 100, 30);
        viewButton.addActionListener(this);
        add(viewButton);

        displayArea = new JTextArea();
        displayArea.setBounds(30, 200, 420, 230);
        displayArea.setEditable(false);
        add(displayArea);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        switch (command) {
            case "Add Book":
                if (!title.isEmpty() && !author.isEmpty()) {
                    books.add(new Book(title, author));
                    displayArea.setText("Book added successfully!\n");
                    titleField.setText("");
                    authorField.setText("");
                } else {
                    displayArea.setText("Please enter book details.");
                }
                break;

            case "Issue Book":
                issueOrReturnBook(title, true);
                break;

            case "Return Book":
                issueOrReturnBook(title, false);
                break;

            case "View All":
                displayBooks();
                break;
        }
    }

    private void issueOrReturnBook(String title, boolean issue) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                if (issue && !book.isIssued) {
                    book.isIssued = true;
                    displayArea.setText("Book issued successfully!");
                    return;
                } else if (!issue && book.isIssued) {
                    book.isIssued = false;
                    displayArea.setText("Book returned successfully!");
                    return;
                } else {
                    displayArea.setText("Invalid operation on this book!");
                    return;
                }
            }
        }
        displayArea.setText("Book not found!");
    }

    private void displayBooks() {
        if (books.isEmpty()) {
            displayArea.setText("No books available in the library.");
            return;
        }

        StringBuilder sb = new StringBuilder("Books in Library:\n\n");
        for (Book b : books) {
            sb.append(b.toString()).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        new LibraryManagement();
    }
}
