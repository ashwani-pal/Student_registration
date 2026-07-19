import javax.swing.*;
        import java.awt.*;
        import java.awt.event.*;

public class StudentRegistrationForm{

    StudentRegistrationForm() {

        JFrame frame = new JFrame("Student Registration Form");

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(250, 249, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
        Font font = new Font("Segoe UI", Font.PLAIN, 16);

        JLabel title = new JLabel("Student Registration Form");
        title.setFont(titleFont);
        title.setForeground(new Color(33,150,243));

        JLabel nameLabel = new JLabel("Full Name");
        JLabel emailLabel = new JLabel("Email");
        JLabel phoneLabel = new JLabel("Mobile");
        JLabel genderLabel = new JLabel("Gender");
        JLabel courseLabel = new JLabel("Course");
        JLabel skillsLabel = new JLabel("Skills");
        JLabel addressLabel = new JLabel("Address");

        nameLabel.setFont(font);
        emailLabel.setFont(font);
        phoneLabel.setFont(font);
        genderLabel.setFont(font);
        courseLabel.setFont(font);
        skillsLabel.setFont(font);
        addressLabel.setFont(font);

        JTextField nameField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        JTextField phoneField = new JTextField(20);

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        JRadioButton other=new JRadioButton("Other");

        male.setBackground(panel.getBackground());
        female.setBackground(panel.getBackground());
        other.setBackground(panel.getBackground());

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);
        bg.add(other);

        String []courses={
                "Select Course",
                "Java",
                "Python",
                "C++",
                "AI/ML",
                "Data Science"
        };

        JComboBox<String> combo = new JComboBox<>(courses);

        JCheckBox java = new JCheckBox("Java");
        JCheckBox python = new JCheckBox("Python");
        JCheckBox sql = new JCheckBox("SQL");

        java.setBackground(panel.getBackground());
        python.setBackground(panel.getBackground());
        sql.setBackground(panel.getBackground());

        JTextArea address = new JTextArea(4,20);
        JScrollPane sp = new JScrollPane(address);

        JButton submit = new JButton("Submit");
        JButton reset = new JButton("Reset");

        submit.setBackground(new Color(33,150,243));
        submit.setForeground(Color.WHITE);

        reset.setBackground(new Color(244,67,54));
        reset.setForeground(Color.WHITE);

        gbc.gridx=0;
        gbc.gridy=0;
        gbc.gridwidth=2;
        panel.add(title,gbc);

        gbc.gridwidth=1;

        gbc.gridx=0;
        gbc.gridy=1;
        panel.add(nameLabel,gbc);

        gbc.gridx=1;
        panel.add(nameField,gbc);

        gbc.gridx=0;
        gbc.gridy=2;
        panel.add(emailLabel,gbc);

        gbc.gridx=1;
        panel.add(emailField,gbc);

        gbc.gridx=0;
        gbc.gridy=3;
        panel.add(phoneLabel,gbc);

        gbc.gridx=1;
        panel.add(phoneField,gbc);

        gbc.gridx=0;
        gbc.gridy=4;
        panel.add(genderLabel,gbc);

        JPanel genderPanel=new JPanel();
        genderPanel.setBackground(panel.getBackground());
        genderPanel.add(male);
        genderPanel.add(female);
        genderPanel.add(other);

        gbc.gridx=1;
        panel.add(genderPanel,gbc);

        gbc.gridx=0;
        gbc.gridy=5;
        panel.add(courseLabel,gbc);

        gbc.gridx=1;
        panel.add(combo,gbc);

        gbc.gridx=0;
        gbc.gridy=6;
        panel.add(skillsLabel,gbc);

        JPanel skillPanel=new JPanel();
        skillPanel.setBackground(panel.getBackground());
        skillPanel.add(java);
        skillPanel.add(python);
        skillPanel.add(sql);

        gbc.gridx=1;
        panel.add(skillPanel,gbc);

        gbc.gridx=0;
        gbc.gridy=7;
        panel.add(addressLabel,gbc);

        gbc.gridx=1;
        panel.add(sp,gbc);

        JPanel btnPanel=new JPanel();
        btnPanel.setBackground(panel.getBackground());
        btnPanel.add(submit);
        btnPanel.add(reset);

        gbc.gridx=0;
        gbc.gridy=8;
        gbc.gridwidth=2;
        panel.add(btnPanel,gbc);

        submit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if(nameField.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(frame,"Enter Name");
                    return;
                }

                if(emailField.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(frame,"Enter Email");
                    return;
                }

                if(phoneField.getText().trim().length()!=10){
                    JOptionPane.showMessageDialog(frame,"Enter Valid Mobile Number");
                    return;
                }
                if (!male.isSelected() && !female.isSelected() && !other.isSelected()) {
                    JOptionPane.showMessageDialog(frame, "Please Select Gender");
                    return;
                }
                if(!java.isSelected() && !python.isSelected() && !sql.isSelected()){
                    JOptionPane.showMessageDialog(frame,"Please select course");
                    return;
                }
                if(combo.getSelectedIndex()==0){
                    JOptionPane.showMessageDialog(frame,"Please select Skill");
                }

                JOptionPane.showMessageDialog(frame,
                        "Registration Successful\n\n"+
                                "Name : "+nameField.getText()+
                                "\nEmail : "+emailField.getText()+
                                "\nCourse : "+combo.getSelectedItem());

            }
        });

        reset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                nameField.setText("");
                emailField.setText("");
                phoneField.setText("");
                address.setText("");

                combo.setSelectedIndex(0);

                bg.clearSelection();

                java.setSelected(false);
                python.setSelected(false);
                sql.setSelected(false);
            }
        });

        frame.add(panel);

        frame.setSize(650,650);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        StudentRegistrationForm s=new StudentRegistrationForm();
    }
}
