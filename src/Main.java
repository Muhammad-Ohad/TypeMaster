import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
class GUI implements ActionListener {
    JLabel email;
    JLabel password;
    JTextField emailT1;
    JTextField passwordT2;
    JButton confirm;
    JButton clear;
    JFrame loginPage;

    JFrame homepage;
    JLabel selectYourLevel;
    JButton Easy;
    JButton Medium;
    JButton Hard;

    JFrame EasyMode;
    Timer timerEasy;
    JFrame MediumMode;

    JFrame HardMode;

    JFrame signupPage;
    JTextField nameS;
    JTextField phoneS;
    JTextField emailS;
    JTextField passwordS;
    JLabel userName;
    JLabel timerLabel;
    int timeLeft;


    GUI(){
        email=new JLabel("E-mail");
        password=new JLabel("Password");
        emailT1=new JTextField();
        passwordT2=new JTextField();
        confirm=new JButton("Confirm");
        clear=new JButton("Clear");
        loginPage=new JFrame("login");
        loginPage.setLayout(new GridLayout(5,2));
        loginPage.add(email);
        loginPage.add(emailT1);
        loginPage.add(password);
        loginPage.add(passwordT2);
        loginPage.add(confirm);
        loginPage.add(clear);
        loginPage.setSize(600,600);
        loginPage.setVisible(true);
        confirm.addActionListener(this);
        clear.addActionListener(this);

        homepage=new JFrame("Welcome To Type Master");
        selectYourLevel=new JLabel("Select Your Level");
        Easy=new JButton("EASY");
        Medium=new JButton("MEDIUM");
        Hard=new JButton("HARD");
        homepage.setLayout(new GridLayout(3,2));
        homepage.add(selectYourLevel);
        homepage.add(Easy);
        homepage.add(Medium);
        homepage.add(Hard);
        homepage.setSize(700,800);
        Easy.addActionListener(this);
        Medium.addActionListener(this);
        Hard.addActionListener(this);

        EasyMode=new JFrame("Easy Level");
        timerEasy=new Timer();

        MediumMode=new JFrame("Medium Level");

        HardMode=new JFrame("Hard Level");

        addNewFeatures();
    }
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==confirm) {
            if (emailT1.getText().equals("ohad@123") && passwordT2.getText().equals("12345")) {
                JOptionPane.showMessageDialog(loginPage, "Login Successful");

                loginPage.setVisible(false);
                homepage.setVisible(true);


            } else {
                JOptionPane.showMessageDialog(loginPage, "Unsuccessful enter again");
            }
        }
        if (e.getSource()==clear){
            emailT1.setText("");
            passwordT2.setText("");
        }

        if (e.getSource()==Easy){
            homepage.setVisible(false);
            EasyMode.setVisible(true);
        }
        if (e.getSource()==Medium){
            homepage.setVisible(false);
            MediumMode.setVisible(true);
        }
        if (e.getSource()==Hard){
            homepage.setVisible(false);
            HardMode.setVisible(true);
        }

    }

    void addNewFeatures(){
        signupPage=new JFrame("Signup");
        signupPage.setLayout(new GridLayout(5,2));
        nameS=new JTextField();
        phoneS=new JTextField();
        emailS=new JTextField();
        passwordS=new JTextField();
        JButton signup=new JButton("Sign Up");
        JButton goLogin=new JButton("Login");
        Component[] items={new JLabel("Name"), nameS, new JLabel("Phone No"), phoneS,
                new JLabel("E-mail"), emailS, new JLabel("Password"), passwordS, signup, goLogin};
        for (Component c : items) signupPage.add(c);
        signupPage.setSize(600,600);
        signup.addActionListener(e -> register());
        goLogin.addActionListener(e -> open(signupPage, loginPage));

        loginPage.setVisible(false);
        confirm.removeActionListener(this);
        confirm.addActionListener(e -> login());
        JButton backLogin=new JButton("Back");
        loginPage.add(backLogin);
        backLogin.addActionListener(e -> open(loginPage, signupPage));

        userName=new JLabel();
        JButton extreme=new JButton("EXTREME");
        JLabel welcome=new JLabel("Welcome To Typing Master", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 28));
        selectYourLevel.setHorizontalAlignment(SwingConstants.CENTER);
        homepage.getContentPane().removeAll();
        homepage.setLayout(new GridLayout(7,1,10,10));
        Component[] homeItems={welcome, userName, selectYourLevel, Easy, Medium, Hard, extreme};
        for (Component c : homeItems) homepage.add(c);
        extreme.addActionListener(e -> JOptionPane.showMessageDialog(homepage, "Ye level abhi ban raha hai"));

        EasyMode.setSize(700,600);
        timerLabel=new JLabel("", SwingConstants.RIGHT);
        JButton backEasy=new JButton("Back");
        JPanel top=new JPanel(new GridLayout(1,3));
        top.add(backEasy);
        top.add(new JLabel("Easy Level", SwingConstants.CENTER));
        top.add(timerLabel);
        EasyMode.add(top, BorderLayout.NORTH);

        timerEasy.addActionListener(e -> {
            timeLeft--;
            showTime();
            if (timeLeft==0) {
                timerEasy.stop();
                JOptionPane.showMessageDialog(EasyMode, "Time Up!");
            }
        });
        Easy.addActionListener(e -> {
            timeLeft=120;
            showTime();
            timerEasy.restart();
        });
        backEasy.addActionListener(e -> {
            timerEasy.stop();
            open(EasyMode, homepage);
        });

        JFrame[] frames={signupPage, loginPage, homepage, EasyMode, MediumMode, HardMode};
        for (JFrame f : frames) f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MediumMode.setSize(700,600);
        HardMode.setSize(700,600);
        signupPage.setVisible(true);
    }

    void showTime(){
        timerLabel.setText("Time: "+timeLeft);
        timerLabel.setForeground(timeLeft<=10 ? Color.RED : Color.BLACK);
    }

    void open(JFrame from, JFrame to){
        from.setVisible(false);
        to.setVisible(true);
    }

    String[] findUser(String mail) throws IOException {
        Path file=Paths.get("users.txt");
        if (!Files.exists(file)) return null;
        List<String> lines=Files.readAllLines(file, StandardCharsets.UTF_8);
        for (String line : lines) {
            String[] data=line.split("\t");
            if (data.length==4 && data[0].equalsIgnoreCase(mail)) return data;
        }
        return null;
    }

    void register(){
        String name=nameS.getText().trim(), phone=phoneS.getText().trim();
        String mail=emailS.getText().trim(), pass=passwordS.getText();
        if (name.isEmpty() || phone.isEmpty() || mail.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(signupPage, "Please finish your signup");
            return;
        }
        try {
            if (findUser(mail)!=null) {
                JOptionPane.showMessageDialog(signupPage, "Email already registered");
                return;
            }
            String line=String.join("\t", mail, pass, name, phone)+System.lineSeparator();
            Files.write(Paths.get("users.txt"), line.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            JOptionPane.showMessageDialog(signupPage, "Signup Successful");
            open(signupPage, loginPage);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(signupPage, "File error: "+ex.getMessage());
        }
    }

    void login(){
        try {
            String[] user=findUser(emailT1.getText().trim());
            if (user!=null && user[1].equals(passwordT2.getText())) {
                userName.setText("  User: "+user[2]);
                open(loginPage, homepage);
            } else {
                JOptionPane.showMessageDialog(loginPage, "Email or password not found");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(loginPage, "File error: "+ex.getMessage());
        }
    }
}
public class Main {
    public static void main(String[] args){
        new GUI();
    }
}