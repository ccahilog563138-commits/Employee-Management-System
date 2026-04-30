package cahilog;

import javax.swing.*;
import javax.swing.table.*;
import java.io.*;
import java.awt.*;


public class Charmel extends JFrame{
	JLabel lblid, lblname, lblage,lbldate,lblnation, lblcontact, lblemail,lbldepart,lbljob, lblstatus, lblgender;
	JTextField txtid, txtname, txtage, txtdate, txtnation, txtcontact, txtemail, txtdepart, txtjob;
	JComboBox<String> cbstatus;
	JRadioButton male, female;
	ButtonGroup bg;
	JButton btnadd;
	JTable table;
	DefaultTableModel model;
	JScrollPane pane;
	
	public Charmel() {
	setTitle("Employee Management System");
	setSize(800,500);
	setLayout(null);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
	lblid = new JLabel ("Employee ID");
	lblid.setBounds(20,20,100,25);
	add(lblid);
	
	txtid = new JTextField();
	txtid.setBounds(20, 42,150,25);
	add(txtid);
	
	lblname = new JLabel("Full name");
	lblname.setBounds(20, 80, 100,25);
	add (lblname);
	
	txtname = new JTextField();
	txtname.setBounds(20, 102 , 150, 25);
	add(txtname);
	
	lblage = new JLabel("Age");
	lblage.setBounds(200,  20, 100, 25);
	add (lblage);
	
	txtage = new JTextField();
	txtage.setBounds(200, 42, 150, 25);
	add (txtage);
	
	lbldate = new JLabel ("Date of Birth");
	lbldate.setBounds(20, 140, 100, 25);
	add(lbldate);
	
	txtdate = new JTextField();
	txtdate.setBounds(20, 162, 150, 25);
	add (txtdate);
	
	lblnation = new JLabel ("Nationality");
	lblnation.setBounds(200, 140, 100, 25);
	add(lblnation);
	
	txtnation = new JTextField ();
	txtnation.setBounds(200, 162, 150,25);
	add (txtnation);
	
	lblcontact = new JLabel ("Contact Number");
	lblcontact.setBounds(380, 80, 100, 25);
	add (lblcontact);
	
	txtcontact = new JTextField();
	txtcontact.setBounds(380, 102, 150, 25);
	add (txtcontact);
	
	lblemail = new JLabel ("Email");
	lblemail.setBounds(380, 140, 100,25);
	add (lblemail);
	
	txtemail = new JTextField();
	txtemail.setBounds(380, 162, 150, 25 );
	add (txtemail);
	
	lbldepart = new JLabel("Department");
	lbldepart.setBounds(560,80, 100, 25);
	add(lbldepart);
	
	txtdepart = new JTextField();
	txtdepart.setBounds(560, 102, 150, 25 );
	add(txtdepart);
	
	lbljob = new JLabel("Job Title/Position");
	lbljob.setBounds(560, 140, 100,25);
	add (lbljob);
	
	txtjob = new JTextField();
	txtjob.setBounds(560,162,150, 25);
	add (txtjob);
	
	lblstatus =new JLabel ("Civil Status");
	lblstatus.setBounds(200, 80, 100, 25);
	add (lblstatus); 
	
	cbstatus = new JComboBox<String>();
	cbstatus.addItem("Single");
	cbstatus.addItem("Married");
	cbstatus.addItem("Widowed");
	cbstatus.addItem("Separated");
	cbstatus.addItem("Divorced");
	
	cbstatus.setBounds(200, 102, 150, 25);
	add (cbstatus);
	
	lblgender = new JLabel ("Gender");
	lblgender.setBounds(380, 20,100, 25 );
	add (lblgender);
	
	male = new JRadioButton("Male");
	male.setBounds(380, 42,70,25);
	add(male);

	female = new JRadioButton("Female");
	female.setBounds(450,42,80,25);
	add(female);

	bg = new ButtonGroup();
	bg.add(male);
	bg.add(female);
	
	btnadd = new JButton("Add Employee");
	btnadd.setBounds(560,220,150,30);
	add(btnadd);
	
	 String[] columns = {
             "Employee ID", "Full Name", "Birth", "Age", "Civil Status",
             "Nationality", "Gender", "Contact", "Email", "Department", "Job Title"};
	
	  model = new DefaultTableModel(columns, 0);
      table = new JTable(model);
      pane = new JScrollPane(table);
      pane.setBounds(20, 270, 740, 170);
      add(pane);

      btnadd.addActionListener(e -> addEmployee());

      
	setVisible(true);
	}

    public void addEmployee() {

        String id = txtid.getText();
        String name = txtname.getText();
        String age = txtage.getText();
        String birth = txtdate.getText();
        String nation = txtnation.getText();
        String contact = txtcontact.getText();
        String email = txtemail.getText();
        String dept = txtdepart.getText();
        String job = txtjob.getText();
        String status = cbstatus.getSelectedItem().toString();

        String gender = "";
        if (male.isSelected()) gender = "Male";
        else if (female.isSelected()) gender = "Female";

        model.addRow(new Object[]{
                id, name, birth, age, status,
                nation, gender, contact, email, dept, job
        });

        try {
            FileWriter fw = new FileWriter("employees.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(id + "#" + name + "#" + birth + "#" + age + "#" + status + "#" +
                    nation + "#" + gender + "#" + contact + "#" + email + "#" + dept + "#" + job);

            bw.newLine();
            bw.close();
            fw.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Charmel();
    }
}