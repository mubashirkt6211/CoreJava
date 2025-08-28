package alka;



import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Demo implements ActionListener {
	JTextField textfield;
	JButton[] button_num = new JButton[10];
	JButton[] button_fun = new JButton[8];
	JButton addButton, subButton,mulButton,divButton,equButton,delButton,clrButton,decButton;
	JPanel panel;
	
	//Font myfont = new Font("Ink Free", Font.BOLD,30);
	String txt;
	double num1=0, num2=0,result=0;
	char operator;
	
    Demo()
    {
       JFrame j = new JFrame();
       j.setSize(450, 550);
       j.setTitle("Calculator");
       j.setLayout(null);
       j.setDefaultCloseOperation(3);
       textfield = new JTextField();
       textfield.setBounds(20, 20, 400, 50);
       textfield.setEditable(false);
       
       addButton = new JButton("+");
       subButton = new JButton("-");
       mulButton = new JButton("*");
       divButton = new JButton("/");
       delButton = new JButton("delete");
       clrButton = new JButton("C");
       equButton = new JButton("=");
       decButton = new JButton(".");
       
       button_fun[0] = addButton;
       button_fun[1] = subButton;
       button_fun[2] = mulButton;
       button_fun[3] = divButton;
       button_fun[4] = equButton;
       button_fun[5] = delButton;
       button_fun[6] = clrButton;
       button_fun[7] = decButton;
       
       for(int i=0;i<8;i++)
       {
    	   button_fun[i].addActionListener(this);
       }
       
       for(int i=0;i<10;i++)
       {   
    	   button_num[i] = new JButton(String.valueOf(i));
    	   button_num[i].addActionListener(this);
    	   
       }
       delButton.setBounds(30, 420, 165, 50);
       clrButton.setBounds(220,420, 165,50);
       
       panel = new JPanel();
       panel.setBounds(30, 100, 360, 300);
       panel.setLayout(new GridLayout(4,4,10,10));//rows columns 10pxl space on each side
       panel.setBackground(Color.GRAY);
       panel.add(button_num[1]);
       panel.add(button_num[2]);
       panel.add(button_num[3]);
       panel.add(addButton);
       panel.add(button_num[4]);
       panel.add(button_num[5]);
       panel.add(button_num[6]);
       panel.add(subButton);
       panel.add(button_num[7]);
       panel.add(button_num[8]);
       panel.add(button_num[9]);
       panel.add(mulButton);
       panel.add(decButton);
       panel.add(button_num[0]);
       panel.add(divButton);
       panel.add(equButton);
       
       
       
       j.add(panel);
       j.add(delButton);
       j.add(clrButton);
       j.add(textfield);
       j.setVisible(true);
       
    }
	public static void main(String[] args) {
		var c = new Demo();

	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		for(int i=0;i<10;i++)
		{
			if(e.getSource() == button_num[i])
			{
				
				textfield.setText(textfield.getText().concat(String.valueOf(i)));
				txt=textfield.getText();
				//txt = String.valueOf(i);
				
			}
			//txt = textfield.getText();
		}
		
		if(e.getSource() == decButton)
		{
			textfield.setText(textfield.getText().concat("."));
			txt=textfield.getText();
			//txt = textfield.getText().concat(".");
		}
		if(e.getSource() == addButton)
		{
			num1 = Double.parseDouble(textfield.getText());
			operator = '+';
			//textfield.setText("");
			txt = "";
			textfield.setText(textfield.getText().concat("+"));
			
		}
		if(e.getSource() == subButton)
		{
			num1 = Double.parseDouble(textfield.getText());
			operator = '-';
			txt = "";
			textfield.setText(textfield.getText().concat("-"));
			
		}
		if(e.getSource() == mulButton)
		{
			num1 = Double.parseDouble(textfield.getText());
			operator = '*';
			txt = "";
			textfield.setText(textfield.getText().concat("*"));
			
		}
		if(e.getSource() == divButton)
		{
			num1 = Double.parseDouble(textfield.getText());
			operator = '/';
			txt = "";
			textfield.setText(textfield.getText().concat("/"));
			
		}
		//textfield.setText(textfield.getText().concat("/"));
		//txt = textfield.getText();
		
		
		if(e.getSource() == equButton)
		{
			//num2 = Double.parseDouble(textfield.getText());
			
			//num2 = Integer.parseInt(txt);
			switch(operator)
			{
			case '+':
				txt = txt.replace("+", " ");
				//System.out.println(txt);
				String[] r = txt.split(" ");
				//System.out.println(r[1]);
				num2 = Integer.parseInt(r[1]);
				result = num1+num2;
				break;
			
			case '-':
				txt = txt.replace("-", " ");
				String[] r1 = txt.split(" ");
				num2 = Integer.parseInt(r1[1]);
				result = num1-num2;
				break;
			case '*':
				txt = txt.replace("*", " ");
				String[] r2 = txt.split(" ");
				num2 = Integer.parseInt(r2[1]);
				result = num1* num2;
				break;
			case '/':
				txt = txt.replace("/", " ");
				String[] r3 = txt.split(" ");
				num2 = Integer.parseInt(r3[1]);
				result = num1/num2;
				break;
			}
			textfield.setText(String.valueOf(result));
			num1 = result;
			
		}
		
		if(e.getSource() == clrButton)
		{
			textfield.setText("");
			
		}
		
		if(e.getSource() == delButton)
		{
			String str = textfield.getText();
			textfield.setText("");
			for(int i=0;i<str.length()-1;i++)
			{
				textfield.setText(textfield.getText()+str.charAt(i));
			}
			
		}
		
	}

}
