package calculator;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class Demo extends JFrame{
//	  static String first;
//		static	String second;
		static String txt;
//			static String operator;
//			 static String ans;
			 static double num1=0;
static double num2=0;
static double result=0;

				static char operator;
			 static String s;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d=new Demo();
		d.setSize(400,400);
		d.setVisible(true);
		d.setLayout(null);
		
		
		
		JTextField per=new JTextField();
		per.setBounds(30,45,280,30);
		d.add(per);
		JButton one=new JButton("1");
		one.setBounds(40,100,50,40);
		d.add(one);
		JButton two=new JButton("2");
		two.setBounds(110,100,50,40);
		d.add(two);
		JButton three=new JButton("3");
		three.setBounds(180,100,50,40);
		d.add(three);
		JButton add=new JButton("+");
		add.setBounds(250,100,50,40);
		d.add(add);
		
		
		JButton four=new JButton("4");
		four.setBounds(40,170,50,40);
		d.add(four);
		JButton five=new JButton("5");
		five.setBounds(110,170,50,40);
		d.add(five);
		JButton six=new JButton("6");
		six.setBounds(180,170,50,40);
		d.add(six);
		JButton minus=new JButton("-");
		minus.setBounds(250,170,50,40);
		d.add(minus);
		
		JButton seven=new JButton("7");
		seven.setBounds(40,240,50,40);
		d.add(seven);
		JButton eight=new JButton("8");
		eight.setBounds(110,240,50,40);
		d.add(eight);
		JButton nine=new JButton("9");
		nine.setBounds(180,240,50,40);
		d.add(nine);
		JButton mul=new JButton("*");
		mul.setBounds(250,240,50,40);
		d.add(mul);
		
		JButton point=new JButton(".");
		point.setBounds(40,310,50,40);
		d.add(point);
		JButton zero=new JButton("0");
		zero.setBounds(110,310,50,40);
		d.add(zero);
		JButton equal=new JButton("=");
		equal.setBounds(180,310,50,40);
		d.add(equal);
		JButton div=new JButton("/");
		div.setBounds(250,310,50,40);
		d.add(div);
		
		JButton clear=new JButton("Clear");
		clear.setBounds(40,380,100,40);
		d.add(clear);
		JButton del=new JButton("Delete");
		del.setBounds(170,380,100,40);
		d.add(del);
		
		one.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				if(e.getSource()==one) {
					per.setText(per.getText().concat("1"));
					s=one.getText();
					
				}
				
			}
		});
		two.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				if(e.getSource()==two) {
					per.setText(per.getText().concat("2"));
					s=two.getText();
				}
			}
		});
three.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				if(e.getSource()==three) {
					per.setText(per.getText().concat("3"));
					s = three.getText();
				}
			}
		});

four.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==four) {
			per.setText(per.getText().concat("4"));
			s = four.getText();
		}
	}
});


five.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==five) {
			per.setText(per.getText().concat("5"));
			s = five.getText();
		}
	}
});


six.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==six) {
			per.setText(per.getText().concat("6"));
			s = six.getText();
		}
	}
});
seven.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==seven) {
			per.setText(per.getText().concat("7"));
			s = seven.getText()
;		}
	}
});
		
eight.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==eight) {
			per.setText(per.getText().concat("8"));
			s = eight.getText();
		}
	}
});

nine.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==nine) {
			per.setText(per.getText().concat("9"));
			s = nine.getText();
		}
	}
});

zero.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==zero) {
			per.setText(per.getText().concat("0"));
			s = zero.getText();
		}
	}
});
point.addActionListener(new ActionListener() {
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==point) {
			per.setText(per.getText().concat("."));
			s = per.getText();
		}
	}
});

	add.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			num1 = Double.parseDouble(per.getText());
			operator = '+';
			//textfield.setText("");
			txt = "";
			per.setText(per.getText().concat("+"));
			
		}
	});
	

	minus.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			
			num1 = Double.parseDouble(per.getText());
			operator = '-';
			//textfield.setText("");
			txt = "";
			per.setText(per.getText().concat("-"));
			
		}
	});

	mul.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			// TODO Auto-generated method stub
			num1 = Double.parseDouble(per.getText());
			operator = '*';
			//textfield.setText("");
			txt = "";
			per.setText(per.getText().concat("*"));
		}
	});

		div.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				num1 = Double.parseDouble(per.getText());
				operator = '/';
				//textfield.setText("");
				txt = "";
				per.setText(per.getText().concat("/"));
			}
		});
		clear.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
//				per.setText("");
				per.setText("");
				
				
			}
		});
		
		del.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				per.setText("");
			}
		});
		equal.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				 String s=per.getText();
				switch(operator)
				{
				case '+':
					s=s.replace("+", " ");
//					System.out.println(s);
					String[] split = s.split(" ");
//					for(String i:split) {
//						System.out.println(i);
					num1=Integer.parseInt(split[0]);
					num2=Integer.parseInt(split[1]);
					result=num1+num2;
//					}
//					
					break;
				
				case '-':
					s=s.replace("-", " ");
//					System.out.println(s);
					String[] split1 = s.split(" ");
//					for(String i:split) {
//						System.out.println(i);
					num1=Integer.parseInt(split1[0]);
					num2=Integer.parseInt(split1[1]);
					result=num1-num2;
					break;
				case '*':
					s=s.replace("*", " ");
//					System.out.println(s);
					String[] split2 = s.split(" ");
//					for(String i:split) {
//						System.out.println(i);
					num1=Integer.parseInt(split2[0]);
					num2=Integer.parseInt(split2[1]);
					result=num1*num2;
					break;
				case '/':
					s=s.replace("/", " ");
//					System.out.println(s);
					String[] split3 = s.split(" ");
//					for(String i:split) {
//						System.out.println(i);
					num1=Integer.parseInt(split3[0]);
					num2=Integer.parseInt(split3[1]);
					result=num1/num2;
					break;
					}
				per.setText(String.valueOf(result));
				num1 = result;
			}
		});
	}
}
		
//		equal.addActionListener(new ActionListener() {
//			
//			@Override
//			public void actionPerformed(ActionEvent e) {
//			
//			}
				// TODO Auto-generated method stub
//				String result;
//				second=per.getText();
//				String[] split = second.split(" ");
////				for(String i:split) {
////					System.out.println(i);
////				}
//				String firstnum = split[0];
//				int num1=Integer.parseInt(firstnum);
////				System.out.println(num1);
//				String oper=split[2];
////				System.out.println(oper);
////				int op=Integer.parseInt(oper);
//				String secondnum=split[4];
//				
//				int num2=Integer.parseInt(secondnum);
////				System.out.println(num2);
//				if(oper.equals("+")) {
//					  String res=firstnum+secondnum;
//					  result=res;
//					  per.setText(res);
//				}
				 
				 
//int result;
//				if(operation=="+")
//				{
//				first=first.replace("+", " ");
//				System.out.println(first);
//				String[] split = first.split(" ");
//				System.out.println(split[1]);
////				num2=Integer.parseInt(split[1]);
////				result=first+num2;
////					int num2 = Integer.parseInt(s);
////					int num1 = Integer.parseInt(first);
////					int r = num2+num1;
////					result = r+"";
////					per.setText(result);
////					}
////				}
//				if(operation=="-") {
////					result=first-second;
//					ans=String.valueOf(result);
//					per.setText(ans);
//					int a1=Integer.parseInt(first);
//				int b1=Integer.parseInt(s);
//				 int r1=a1-b1;
////				 result=r1+"";
////				 per.setText(result);
//			}
//				if(operation=="*") {
////					result=first*second;
//					ans=String.valueOf(result);
//				//per.setText(ans);
//				int num2 = Integer.parseInt(s);
//					int num1 = Integer.parseInt(first);
//				int r = num2*num1;
////				result = r+"";
////					per.setText(result);
//			}
//			if(operation=="/") {
//				int num2 = Integer.parseInt(s);
//				int num1 = Integer.parseInt(first);
//				int r = num2/num1;
////					result = r+"";
////				per.setText(result);
//			}
//		}
//	});
//
//}
//	}


