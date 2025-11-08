package frames;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entities.*;
import repositories.*;


public class FacultyHomeFrame extends JFrame implements ActionListener
{
	
	private JButton studentBtn, facultyInfoBtn, studentSectionBtn, doRegistrationBtn, profileBtn, passBtn;
	private JPanel panel;
	private User u;
	private Color myColor;
	
	public FacultyHomeFrame()
	{
		super("Faculty Home Frame");
		this.setSize(800,400);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.myColor=new Color(173, 216, 230);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		this.panel.setBackground(new Color(66, 185, 245));
		
		
		this.studentBtn=new JButton("Student operation");
		this.studentBtn.setBounds(50,50,150,30);
		this.studentBtn.setBackground(myColor);
		this.studentBtn.addActionListener(this);
		this.panel.add(studentBtn);
		
		
		this.facultyInfoBtn=new JButton("Faculty Info");
		this.facultyInfoBtn.setBounds(220,50,150,30);
		this.facultyInfoBtn.setBackground(myColor);
		this.facultyInfoBtn.addActionListener(this);
		this.panel.add(facultyInfoBtn);
		
		
		this.studentSectionBtn=new JButton("Student-Section");
		this.studentSectionBtn.setBounds(390,50,150,30);
		this.studentSectionBtn.setBackground(myColor);
		this.studentSectionBtn.addActionListener(this);
		this.panel.add(studentSectionBtn);
		
	
		
		this.doRegistrationBtn=new JButton("Do Registration");
		this.doRegistrationBtn.setBounds(50,100,200,30);
		this.doRegistrationBtn.setBackground(myColor);
		this.doRegistrationBtn.addActionListener(this);
		this.panel.add(doRegistrationBtn);
		
		
		this.profileBtn=new JButton("Update Profile");
		this.profileBtn.setBounds(270,100,150,30);
		this.profileBtn.setBackground(myColor);
		this.profileBtn.addActionListener(this);
		this.panel.add(profileBtn);
		
		this.passBtn=new JButton("Update Password");
		this.passBtn.setBounds(440,100,130,30);
		this.passBtn.setBackground(myColor);
		this.passBtn.addActionListener(this);
		this.panel.add(passBtn);
		
		
		
		
		
		this.add(panel);
		
		this.u=u;
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		
		if(command.equals(facultyInfoBtn.getText()))
		{
			FacultyOperationFrame fof=new FacultyOperationFrame();
			this.setVisible(false);
			fof.setVisible(true);
		}
		
		
		
		
		
		
		
		
	}
	
}
