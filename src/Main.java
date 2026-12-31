import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
class GUI implements ActionListener {
    JLabel email;
    JLabel password;
    JTextField emailT1;
    JTextField passwordT2;
    JButton confirm;
    JButton clear;
    JFrame loginPage;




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
    }
    public void actionPerformed(ActionEvent e){
        if (e.getSource()==confirm){
            if (emailT1.getText().equals("ohad@123")&&passwordT2.getText().equals("12345")){
                JOptionPane.showMessageDialog(loginPage,"Login Successful");
            }
            else{
                JOptionPane.showMessageDialog(loginPage,"Unsuccessful enter again");
            }
        }
        if (e.getSource()==clear){
            emailT1.setText("");
            passwordT2.setText("");
        }
    }




}
public class Main {
    public static void main(String[] args){
        new GUI();
    }
}
