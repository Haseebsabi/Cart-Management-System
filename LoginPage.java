package YourCart;
import javax.swing.*;
import java.io.*;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.*;
import javax.swing.JPanel;


public class LoginPage {
public static void main(String[] args) {
	
	
	
	JFrame f = new JFrame("Dumbs Store!");
	f.setSize(800,600);
	f.setLayout(null);
	f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
	JLabel yourcart = new JLabel("Welcome to Dumbs Store!");
	yourcart.setBounds(200,20,400,40);
	f.add(yourcart);
	yourcart.setFont(new Font("Georgia", Font.BOLD, 28));
	
	JLabel loginpage = new JLabel("LoginPage");
	loginpage.setBounds(320,80,160,30);
	loginpage.setFont(new Font("Arial", Font.BOLD, 20));
	loginpage.setForeground(Color.RED);
	f.add(loginpage);
	
	JLabel username = new JLabel("Enter Username:");
	username.setBounds(150, 180, 200, 30);
	username.setFont(new Font("Arial", Font.BOLD, 20));
	f.add(username);;
			
	JTextField usernamefield = new JTextField();
	usernamefield.setBounds(380, 180, 180, 30);
	f.add(usernamefield);
	
	JLabel password = new JLabel("Enter Password:");
	password.setBounds(150, 230, 200, 30);
	password.setFont(new Font("Arial",Font.BOLD,20));
	f.add(password);
	JPasswordField passwordfield = new JPasswordField();
	passwordfield.setBounds(380, 230, 180, 30);
	passwordfield.setEchoChar('*');
	f.add(passwordfield);
	
	//REGISTERATION FORM
	
	JFrame register = new JFrame("Registration Form");
	register.setSize(800,600);
	register.setLayout(null);
	
	JLabel registerform = new JLabel("Registeration Form") ;
	registerform.setBounds(250,20,400,40);
	registerform.setFont(new Font("Georgia",Font.BOLD,28));
	registerform.setForeground(Color.RED);
	register.add(registerform);
	
	JLabel entrusername = new JLabel("Enter Username:");
	entrusername.setBounds(120, 150, 200, 30);
	entrusername.setFont(new Font("Bahnschrift SemiBold Condensed", Font.BOLD, 20));
	register.add(entrusername);
	
	JTextField rgstrusernamefield = new JTextField();
	rgstrusernamefield.setBounds(360, 150, 200, 30);
	register.add(rgstrusernamefield);
	
	JLabel entrpassword = new JLabel("Enter Password:");
	entrpassword.setBounds(120, 250, 200, 30);
	entrpassword.setFont(new Font("Bahnschrift SemiBold Condensed", Font.BOLD, 20));
	register.add(entrpassword);
	
	JPasswordField rgstrpasswordfield = new JPasswordField();
	rgstrpasswordfield.setBounds(360, 250, 200, 30);
	register.add(rgstrpasswordfield);
	
	JLabel email = new JLabel("Enter Your Email:");
	email.setBounds(110, 350, 300, 30);
	email.setFont(new Font("Bahnschrift SemiBold Condensed", Font.BOLD, 20));
	register.add(email);
	
	JTextField emailfield = new JTextField();
	emailfield.setBounds(360, 350, 200, 30);
	register.add(emailfield);
	
	JButton submitbtn = new JButton("Submit Details");
	submitbtn.setBounds(325, 450, 150, 35);
	register.add(submitbtn);
	submitbtn.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
		if(rgstrusernamefield.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(register, "Must Enter Username!");
		}
		else if(new String(rgstrpasswordfield.getPassword()).trim().isEmpty()) {
			JOptionPane.showMessageDialog(register, "Must Enter Password!");
		}
		else {
			try{
			FileWriter fw = new FileWriter("src/YourCart/" + rgstrusernamefield.getText() + "_" + new String(rgstrpasswordfield.getPassword())
+ ".txt");	
			{fw.write("Username: " + rgstrusernamefield.getText() + "\n Password:" + new String(rgstrpasswordfield.getPassword()) + "\n Email:" + emailfield.getText());
			fw.close();
			if (JOptionPane.showConfirmDialog(register, "Registered Successfully", "Success", JOptionPane.DEFAULT_OPTION) == 0) 
			{ register.setVisible(false); f.setVisible(true); }

			}
			}
		catch(IOException ex) {
			ex.printStackTrace();
		}}}});
	
	
	
	
	
	//REGISTERATION FORM

	//PRODUCTS PAGE
	JFrame f1 = new JFrame("Product Page");
	f1.setSize(800,600);
	f1.setLayout(null);
	
	JLabel product = new JLabel("Products Available");
	product.setBounds(250, 20, 300, 40);
	product.setFont(new Font("Times New Roman",Font.BOLD,28));
	f1.add(product);
	
	JPanel category = new JPanel();
	category.setBounds(0, 70, 800, 100);
	category.setBackground(Color.gray);
	category.setLayout(null);
	
	JLabel productname = new JLabel("Product Name");
	productname.setBounds(30, 30, 140, 25);
	category.add(productname);
	
	JLabel qty = new JLabel("Quantity");
	qty.setBounds(250, 30, 100, 25);
	category.add(qty);
	
	JLabel desc = new JLabel("Description");
	desc.setBounds(450, 30, 100, 25);
	category.add(desc);
	
	JLabel price = new JLabel("Price");
	price.setBounds(650, 30, 320, 25);
	category.add(price);
	f1.add(category);
	
	JPanel p1 = new JPanel();
	p1.setBounds(0, 170, 800, 100);
	p1.setBackground(Color.gray);
	p1.setLayout(null);
	
	JLabel p1name = new JLabel(" Milk ");
	p1name.setBounds(30, 25, 140, 25);
	p1.add(p1name);
	
	JLabel p1qty = new JLabel(" 1 litre ");
	p1qty.setBounds(250, 25, 100, 25);
	p1.add(p1qty);
	
	JLabel p1desc = new JLabel(" Olpers ");
	p1desc.setBounds(450, 25, 100, 25);
	p1.add(p1desc);
	
	JLabel p1price = new JLabel(" 250 rs ");
	p1price.setBounds(650, 25, 320, 25);
	p1.add(p1price);
	
	JButton addp1 = new JButton("Add Product to cart");
	addp1.setBounds(300,60,150,30);
	p1.add(addp1);
	addp1.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			JOptionPane.showMessageDialog(f1, "Item added to Cart");
			try(FileWriter fw = new FileWriter("src/YourCart/" + usernamefield.getText() + "_" + new String(passwordfield.getPassword()) + ".txt", true);) {
				fw.write("\nProduct Name:" + p1name.getText() + "\t" + p1qty.getText() + "\t" + p1desc.getText() + "\t" + p1price.getText());
				fw.close();
			}
			catch(IOException ey) {
				ey.getMessage();
			}
		}});
	f1.add(p1);
	
	JPanel p2 = new JPanel();
	p2.setLayout(null);
	p2.setBackground(Color.gray);
	p2.setBounds(0,280,800,100);
	
	JLabel p2name = new JLabel(" Bread ");
	p2name.setBounds(30, 25, 140, 25);
	p2.add(p2name);
	
	JLabel p2qty = new JLabel(" 01 ");
	p2qty.setBounds(250, 25, 100, 25);
	p2.add(p2qty);
	
	JLabel p2desc = new JLabel(" large ");
	p2desc.setBounds(450, 25, 100, 25);
	p2.add(p2desc);
	
	JLabel p2price = new JLabel(" 150 rs ");
	p2price.setBounds(650, 25, 320, 25);
	p2.add(p2price);
	
	JButton addp2 = new JButton("Add Product to cart");
	addp2.setBounds(300,60,150,30);
	p2.add(addp2);
	addp2.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			JOptionPane.showMessageDialog(f1, "Item added to Cart");
			try(FileWriter fw = new FileWriter("src/YourCart/" + usernamefield.getText() + "_" + new String(passwordfield.getPassword()) + ".txt", true);) {
				fw.write("\nProduct Name:" + p2name.getText() + "\t" + p2qty.getText() + "\t" + p2desc.getText() + "\t" + p2price.getText());
				fw.close();
			}
			catch(IOException ey) {
				ey.getMessage();
			}
		}});
	f1.add(p2);
	
	JPanel p3 = new JPanel();
	p3.setBounds(0, 390, 800, 100);
	p3.setBackground(Color.GRAY);
	p3.setLayout(null);
	
	JLabel p3name = new JLabel(" Soda ");
	p3name.setBounds(30, 25, 140, 25);
	p3.add(p3name);
	
	JLabel p3qty = new JLabel(" 1 ");
	p3qty.setBounds(250, 25, 100, 25);
	p3.add(p3qty);
	
	JLabel p3desc = new JLabel(" black ");
	p3desc.setBounds(450, 25, 100, 25);
	p3.add(p3desc);
	
	JLabel p3price = new JLabel(" 120 rs ");
	p3price.setBounds(650, 25, 320, 25);
	p3.add(p3price);
	
	JButton addp3 = new JButton("Add Product to cart");
	addp3.setBounds(300, 60, 150, 30);
	p3.add(addp3);
	addp3.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			JOptionPane.showMessageDialog(f1, "Item added to Cart");
			try(FileWriter fw = new FileWriter("src/YourCart/" + usernamefield.getText() + "_" + new String(passwordfield.getPassword()) + ".txt", true);) {
				fw.write("\nProduct Name:" + p3name.getText() + "\t" + p3qty.getText() + "\t" + p3desc.getText() + "\t" + p3price.getText());
				fw.close();
			}
			catch(IOException ey) {
				ey.getMessage();
			}
		}});
	f1.add(p3);
	
	
	JFrame cart = new JFrame("Your Cart");
	cart.setSize(800,600);
	cart.setLayout(null);
	cart.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
	JButton viewbtn = new JButton("View Cart");
	viewbtn.setBounds(300,500,150,30);
	viewbtn.setBackground(Color.black);
	viewbtn.setForeground(Color.white);
	f1.add(viewbtn);
	viewbtn.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			
			//CART PAGE
			
			
			
			JLabel dumb = new JLabel("Dumbs Store!");
			dumb.setBounds(300,20,350,30);
			dumb.setFont(new Font("Impact",Font.BOLD,30));
			dumb.setForeground(Color.black);
			cart.add(dumb);
			
			JLabel checkout = new JLabel("Checkout Page");
			checkout.setBounds(300,50,350,30);
			checkout.setFont(new Font("Times New Roman",Font.BOLD,28));
			checkout.setForeground(Color.RED);
			cart.add(checkout);
			
			JLabel chkusername = new JLabel( usernamefield.getText() + " has added:\n");
			chkusername.setBounds(10,70,150,40);
			chkusername.setForeground(Color.black);
			cart.add(chkusername);
			try {
			BufferedReader br = new BufferedReader(new FileReader("src/YourCart/" + usernamefield.getText() + "_" + new String(passwordfield.getPassword()) + ".txt"));

			for (int i = 0; i < 3; i++)
			{ br.readLine(); }

			String line = br.readLine();

			if (line == null || line.trim().isEmpty()) {
			    JLabel noItem = new JLabel("No item added");
			    noItem.setBounds(10, 150, 200, 25);
			    cart.add(noItem);
			} else {
			    int y = 120;
			    do {
			        JLabel item = new JLabel(line);
			        item.setBounds(10, y, 760, 25);
			        cart.add(item);
			        y += 30;
			    } while ((line = br.readLine()) != null);
			}

			br.close();
			}
			catch(IOException ez) {
				ez.getMessage();
			}
			
			cart.setVisible(true);
			f1.setVisible(false);
			
		}});
	
	JButton checkoutbtn = new JButton("Checkout");
	checkoutbtn.setBounds(200,400,100,100);
	checkoutbtn.setBackground(Color.green);
	checkoutbtn.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) { 
			JOptionPane.showMessageDialog(cart, "Thank you for shopping with us");
			cart.setVisible(false);
			f.setVisible(true);
		}});
	cart.add(checkoutbtn);
	JButton back = new JButton("Back to Products");
	back.setBounds(300,400,200,100);
	back.setBackground(Color.green);
	back.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) { 
			cart.setVisible(false);
			f1.setVisible(true);
		}});
	
	cart.add(back);
	f1.add(product);
	f1.setVisible(false);
	
	//PRODUCTS PAGE
	
	
	
	JButton submit = new JButton("Submit");
	submit.setBounds(325, 300, 150, 35);
	submit.setForeground(Color.green);
	submit.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			if(usernamefield.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog(f, "Must Enter Username!");
			}
			else if(new String(passwordfield.getPassword()).trim().isEmpty()) {
				JOptionPane.showMessageDialog(f, "Must Enter Password!");
			}
			else {
			File userFile = new File("src/YourCart/" + usernamefield.getText() + "_" + new String(passwordfield.getPassword()) + ".txt");
			if (userFile.exists() && JOptionPane.showConfirmDialog(f, "Login Successful", "Success", JOptionPane.DEFAULT_OPTION) == 0) { f.setVisible(false); f1.setVisible(true); }

			else {  
			if( JOptionPane.showOptionDialog(f, "Invalid Credentials", "Login Failed", JOptionPane.DEFAULT_OPTION, JOptionPane.ERROR_MESSAGE, null, new Object[]{"OK", "Register"}, "OK")==1) 
			{
				register.setVisible(true);
			}

			}
			}
			}
	});
	f.add(submit);
	f.setVisible(true);
	
	
	
	
}
}
 