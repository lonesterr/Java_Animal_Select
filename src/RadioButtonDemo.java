import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RadioButtonDemo extends JFrame implements ActionListener
{

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private ButtonGroup group;
    private JLabel imageLabel;

    public RadioButtonDemo()
    {
        setTitle("RadioButtonDemo");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Splits window into Left (West) and Center

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
        radioPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        updateImage("pig.png");
        pigButton.setSelected(true);

        add(radioPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        setLocationRelativeTo(null);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        String selection = "";

        if (e.getSource() == birdButton)
        {
            selection = "Bird";
            updateImage("bird.png");
        }
        else if (e.getSource() == catButton)
        {
            selection = "Cat";
            updateImage("cat.png");
        }
        else if (e.getSource() == dogButton)
        {
            selection = "Dog";
            updateImage("dog.png");
        }
        else if (e.getSource() == rabbitButton)
        {
            selection = "Rabbit";
            updateImage("rabbit.png");
        }
        else if (e.getSource() == pigButton)
        {
            selection = "Pig";
            updateImage("pig.png");
        }

        JOptionPane.showMessageDialog(this, "You selected: " + selection);
    }

    private void updateImage(String imageName)
    {
        try {
            ImageIcon icon = new ImageIcon(imageName);
            Image img = icon.getImage().getScaledInstance(200, 180, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(img));
        } catch (Exception ex) {
            imageLabel.setText("Image not found: " + imageName);
        }
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            new RadioButtonDemo().setVisible(true);
        });
    }
}
