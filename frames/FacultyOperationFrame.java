package frames;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entities.*;
import repositories.*;

public class FacultyOperationFrame extends JFrame implements ActionListener
{
	private JLabel userIdLabel,nameLabel, emailLabel, phoneNoLabel, genderLabel, ageLabel, addressLabel, securityQuesLabel, securityAnsLabel, passLabel, facultyTypeLabel;
	private JTextField userTF, nameTF, emailTF, phoneNoTF, ageTF, addressTF, securityAnsTF;
	private JPasswordField passPF;
	private JRadioButton maleRB, femaleRB;
	private ButtonGroup bg;
	private JComboBox facultyTypeCMB;
	private JButton addBtn, removeBtn, updateBtn, resetBtn,searchBtn, backBtn;
	private JTable facultyTable;
	private JScrollPane facultyTableSP;
	private Color myColor;
	private JPanel panel;
	private User u;
	
	
	
	public FacultyOperationFrame()
	{
		super("Faculty Operation Frame");
		this.setSize(800,600);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.myColor=new Color(173, 216, 230);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		this.panel.setBackground(new Color(66, 245, 191));
		
		this.userIdLabel=new JLabel("User Id:");
		this.userIdLabel.setBounds(50,50,60,30);
		this.panel.add(userIdLabel);
		
		this.userTF=new JTextField();
		this.userTF.setBounds(120,50,100,30);
		this.panel.add(userTF);
		
		this.nameLabel=new JLabel("Name:");
		this.nameLabel.setBounds(50,100,60,30);
		this.panel.add(nameLabel);
		
		this.nameTF=new JTextField();
		this.nameTF.setBounds(120,100,100,30);
		this.panel.add(nameTF);
		
		this.emailLabel=new JLabel("email:");
		this.emailLabel.setBounds(50,150,60,30);
		this.panel.add(emailLabel);
		
		this.emailTF=new JTextField();
		this.emailTF.setBounds(120,150,100,30);
		this.panel.add(emailTF);
		
		this.phoneNoLabel=new JLabel("phone No:");
		this.phoneNoLabel.setBounds(50,200,60,30);
		this.panel.add(phoneNoLabel);
		
		this.phoneNoTF=new JTextField();
		this.phoneNoTF.setBounds(120,200,100,30);
		this.panel.add(phoneNoTF);
		
		this.genderLabel=new JLabel("Gender:");
		this.genderLabel.setBounds(50,250,60,30);
		this.panel.add(genderLabel);
		
		this.maleRB=new JRadioButton("Male");
		this.maleRB.setBounds(120,250,60,30);
		this.panel.add(maleRB);
		
		this.femaleRB=new JRadioButton("Female");
		this.femaleRB.setBounds(190,250,80,30);
		this.panel.add(femaleRB);
		
		this.bg=new ButtonGroup();
		bg.add(maleRB);
		bg.add(femaleRB);
		
		this.ageLabel=new JLabel("Age:");
		this.ageLabel.setBounds(50,300,60,30);
		this.panel.add(ageLabel);
		
		this.ageTF=new JTextField();
		this.ageTF.setBounds(120,300,100,30);
		this.panel.add(ageTF);
		
		this.addressLabel=new JLabel("Address:");
		this.addressLabel.setBounds(280,50,60,30);
		this.panel.add(addressLabel);
		
		this.addressTF=new JTextField();
		this.addressTF.setBounds(350,50,100,30);
		this.panel.add(addressTF);
		
		this.securityQuesLabel=new JLabel("Security Ques: What is your pet name?:");
		this.securityQuesLabel.setBounds(280,100,300,30);
		this.panel.add(securityQuesLabel);
		
		this.securityAnsLabel=new JLabel("Security Ans:");
		this.securityAnsLabel.setBounds(280,150,100,30);
		this.panel.add(securityAnsLabel);
		
		this.securityAnsTF=new JTextField();
		this.securityAnsTF.setBounds(390,150,100,30);
		this.panel.add(securityAnsTF);
		
		this.passLabel=new JLabel("Password:");
		this.passLabel.setBounds(280,200,100,30);
		this.panel.add(passLabel);
		
		this.passPF=new JPasswordField();
		this.passPF.setBounds(390,200,100,30);
		this.panel.add(passPF);
		
		this.facultyTypeLabel=new JLabel("Faculty Type:");
		this.facultyTypeLabel.setBounds(280,250,100,30);
		this.panel.add(facultyTypeLabel);
		
		String[] item={"Science Faculty", "Arts Faculty", "Engineering Faculty", "Medicine Faculty", "English Faculty"};
		this.facultyTypeCMB=new JComboBox(item);
		this.facultyTypeCMB.setBounds(390,250,200,30);
		this.panel.add(facultyTypeCMB);
		
		this.addBtn=new JButton("Add Faculty");
		this.addBtn.setBounds(50,350,100,30);
		this.addBtn.setBackground(myColor);
		this.addBtn.addActionListener(this);
		this.panel.add(addBtn);
		
		this.updateBtn=new JButton("update Faculty");
		this.updateBtn.setBounds(160,350,120,30);
		this.updateBtn.setBackground(myColor);
		this.updateBtn.addActionListener(this);
		this.panel.add(updateBtn);
		
		this.removeBtn=new JButton("remove Faculty");
		this.removeBtn.setBounds(290,350,120,30);
		this.removeBtn.setBackground(myColor);
		this.removeBtn.addActionListener(this);
		this.panel.add(removeBtn);
		
		this.searchBtn=new JButton("search Faculty");
		this.searchBtn.setBounds(420,350,120,30);
		this.searchBtn.setBackground(myColor);
		this.searchBtn.addActionListener(this);
		this.panel.add(searchBtn);
		
		this.resetBtn=new JButton("Reset");
		this.resetBtn.setBounds(550,350,100,30);
		this.resetBtn.setBackground(myColor);
		this.resetBtn.addActionListener(this);
		this.panel.add(resetBtn);
		
		this.backBtn=new JButton("back");
		this.backBtn.setBounds(660,350,100,30);
		this.backBtn.setBackground(myColor);
		this.backBtn.addActionListener(this);
		this.panel.add(backBtn);
		
		FacultyRepo frp=new FacultyRepo();
		Faculty[] facultyList=frp.getAllFaculty();
		
		String facultyData1[][]=new String[facultyList.length][8];
		for(int i=0;i<facultyList.length;i++)
		{
		
			if(facultyList[i]!=null)
			{
				System.out.println(facultyList[i].toStringFaculty());
				facultyData1[i][0]=facultyList[i].getUserId();
				facultyData1[i][1]=facultyList[i].getName();
				facultyData1[i][2]=facultyList[i].getEmail();
				facultyData1[i][3]=facultyList[i].getPhoneNo();
				facultyData1[i][4]=facultyList[i].getGender();
				facultyData1[i][5]=String.valueOf(facultyList[i].getAge());
				facultyData1[i][6]=facultyList[i].getAddress();
				facultyData1[i][7]=facultyList[i].getFacultyType();
			}
			
			
			
		}
		
		String head1[]={"Id","Name","Email","PhoneNo","Gender","Age","Adress","FacultyType"};
		
		this.facultyTable=new JTable(facultyData1,head1);
		this.facultyTableSP=new JScrollPane(facultyTable);
		this.facultyTableSP.setBounds(50,380,700,200);
		this.facultyTable.setEnabled(false);
		this.panel.add(facultyTableSP);
		
		this.panel.revalidate();
		this.panel.repaint();
		
		this.add(panel);
		
		this.u=u;
		
		
		
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		String command=ae.getActionCommand();
		
		if(command.equals(addBtn.getText()))
		{
			String userId,name,email,phoneNo,gender,address,securityAns,pass,facultyType;
			int age;
			
			if((!userTF.getText().isEmpty()) && (!nameTF.getText().isEmpty()) && (!emailTF.getText().isEmpty()) && (!phoneNoTF.getText().isEmpty()) &&((maleRB.isSelected()) || (femaleRB.isSelected())) && (!ageTF.getText().isEmpty()) && (!addressTF.getText().isEmpty())&& (!securityAnsTF.getText().isEmpty()) && (!passPF.getText().isEmpty()))
			{
				
				userId=userTF.getText();
				UserRepo urp=new UserRepo();
				User user=urp.searchUser(userId);
				
				if(user==null)
				{
					
					try
					{
						
						name=nameTF.getText();
						email=emailTF.getText();
						phoneNo=phoneNoTF.getText();
						
						if(maleRB.isSelected())
						{
							gender=maleRB.getText();
						}
				
						else if(femaleRB.isSelected())
						{
							gender=femaleRB.getText();
						}
				
						else
						{
							gender=maleRB.getText();
						}
						
						age=Integer.parseInt(ageTF.getText());
						address=addressTF.getText();
						
						int role=1;
						
						securityAns=securityAnsTF.getText();
						pass=passPF.getText();
						
						facultyType=facultyTypeCMB.getSelectedItem().toString();
						
						Faculty f=new Faculty(userId,name,email,phoneNo,gender,age,address,role,securityAns,pass,facultyType);
						urp.addUser(f);
						FacultyRepo frp=new FacultyRepo();
						frp.addFaculty(f);
						
						JOptionPane.showMessageDialog(this,"admin added Successfully");
					}
					catch(Exception e)
					{
						JOptionPane.showMessageDialog(this,"provide valid age");
					}
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"User Id already exists.");
				}
		
			}
			else
			{
				JOptionPane.showMessageDialog(this,"please fill up all the field properly");
			}
			
		}
		
		if(command.equals(updateBtn.getText()))
		{
			
			String userId,name,email,phoneNo,gender,address,facultyType;
			int age;
			
			if((!userTF.getText().isEmpty()) && (!nameTF.getText().isEmpty()) && (!emailTF.getText().isEmpty()) && (!phoneNoTF.getText().isEmpty()) &&((maleRB.isSelected()) || (femaleRB.isSelected())) && (!ageTF.getText().isEmpty()) && (!addressTF.getText().isEmpty()))
			{
				
				userId=userTF.getText();
				FacultyRepo frp=new FacultyRepo();
				Faculty f=frp.searchFaculty(userId);
				
				if(f!=null)
				{
					
					try
					{
						
						name=nameTF.getText();
						email=emailTF.getText();
						phoneNo=phoneNoTF.getText();
						
						if(maleRB.isSelected())
						{
							gender=maleRB.getText();
						}
				
						else if(femaleRB.isSelected())
						{
							gender=femaleRB.getText();
						}
				
						else
						{
							gender=maleRB.getText();
						}
						
						age=Integer.parseInt(ageTF.getText());
						address=addressTF.getText();
						facultyType=facultyTypeCMB.getSelectedItem().toString();
					
						
						f.setName(name);
						f.setEmail(email);
						f.setPhoneNo(phoneNo);
						f.setGender(gender);
						f.setAge(age);
						f.setAddress(address);
						f.setFacultyType(facultyType);
						
						frp.updateFaculty(f);
						
						JOptionPane.showMessageDialog(this,"faculty updated Successfully");
					}
					catch(Exception e)
					{
						JOptionPane.showMessageDialog(this,"provide valid age");
					}
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"provide Valid user ID");
				}
		
			}
			else
			{
				JOptionPane.showMessageDialog(this,"please fill up all the field properly");
			}
		}
		
		if(command.equals(removeBtn.getText()))
		{
			String userId;
			
			if(!userTF.getText().isEmpty()) 
			{
				
				userId=userTF.getText();
				FacultyRepo frp=new FacultyRepo();
				Faculty f=frp.searchFaculty(userId);
				
				if(f!=null)
				{
					
					UserRepo urp=new UserRepo();
					urp.deleteUser(userId);
                    frp.deleteFaculty(userId);
					
					JOptionPane.showMessageDialog(this,"Faculty removed Successfully");
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"provide Valid user ID");
				}
		
			}
			else
			{
				JOptionPane.showMessageDialog(this,"please Provide a valid userId");
			}
		}
		
		if(command.equals(searchBtn.getText()))
		{
			String userId;
			
			if(!userTF.getText().isEmpty())
			{
				
				userId=userTF.getText();
				
				FacultyRepo urp=new FacultyRepo();
				Faculty f=urp.searchFaculty(userId);
				
				if(f!=null)
				{
					
					userTF.setEditable(false);
					nameTF.setText(f.getName());
					emailTF.setText(f.getEmail());
					phoneNoTF.setText(f.getPhoneNo());
					 
					if(f.getGender().equals("Male"))
					{
						maleRB.setSelected(true);
					}
					
					else
					{
						femaleRB.setSelected(true);
					}
					
					if(f.getFacultyType().equals("Hr Faculty"))
					{
						facultyTypeCMB.setSelectedItem("Hr Faculty");
					}
					else
					{
						facultyTypeCMB.setSelectedItem("Academic Faculty");
					}
					
					ageTF.setText(String.valueOf(f.getAge()));
					addressTF.setText(f.getAddress());
					
					JOptionPane.showMessageDialog(this,"faculty found");
				}
				
				else
				{
					JOptionPane.showMessageDialog(this,"faculty not found");
				}
			}
			
			else
			{
				JOptionPane.showMessageDialog(this,"Please provide userId to search faculty.");
			}
			
		}
		
		if(command.equals(resetBtn.getText()))
		{
			
			userTF.setEditable(true);
			userTF.setText("");
			nameTF.setText("");
			emailTF.setText("");
			phoneNoTF.setText("");
			ageTF.setText("");
			addressTF.setText("");
			securityAnsTF.setText("");
			passPF.setText("");
			JOptionPane.showMessageDialog(this,"reset successfully");
		}
		
		if(command.equals(backBtn.getText()))
		{
			
			FacultyHomeFrame fhf=new FacultyHomeFrame();
			this.setVisible(false);
			fhf.setVisible(true);
		}
	}
	
}