
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.awt.event.ActionListener;

/**
 *
 * @author kevin
 */
public class RadioButtonDemo extends JFrame implements ActionListener {

    private JRadioButton birdBtn, catBtn, dogBtn, rabbitBtn, pigBtn;
    private JLabel imageLabel;
    private ButtonGroup group;

    public RadioButtonDemo() {
        setTitle("RadioButtonDemo");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        birdBtn = new JRadioButton("Bird");
        catBtn = new JRadioButton("Cat");
        dogBtn = new JRadioButton("Dog");
        rabbitBtn = new JRadioButton("Rabbit");
        pigBtn = new JRadioButton("Pig");

        group = new ButtonGroup();
        group.add(birdBtn);
        group.add(catBtn);
        group.add(dogBtn);
        group.add(rabbitBtn);
        group.add(pigBtn);

        birdBtn.addActionListener(this);
        catBtn.addActionListener(this);
        dogBtn.addActionListener(this);
        rabbitBtn.addActionListener(this);
        pigBtn.addActionListener(this);

        JPanel radioPanel = new JPanel(new GridLayout(5, 1));
        radioPanel.add(birdBtn);
        radioPanel.add(catBtn);
        radioPanel.add(dogBtn);
        radioPanel.add(rabbitBtn);
        radioPanel.add(pigBtn);

        imageLabel = new JLabel("Select a pet", SwingConstants.CENTER);

        add(radioPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionperformed(ActionEvent e) {
        String petName = "";
        if (e.getSource() == birdBtn) {
            petName = "Bird";
        } else if (e.getSource() == catBtn) {
            petName = "Cat";
        } else if (e.getSource() == dogBtn) {
            petName = "Dog";
        } else if (e.getSource() == rabbitBtn) {
            petName = "Rabbit";
        } else if (e.getSource() == pigBtn) {
            petName = "Pig";
        }

        JOptionPane.showMessageDialog(this, "You selected:" + petName);

        imageLabel.setText("Displaying image of:" + petName);
    }

    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}
