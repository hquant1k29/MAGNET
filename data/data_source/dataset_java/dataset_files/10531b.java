public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JPasswordField passwordField = new JPasswordField(20);
		
    JLabel label = new JLabel("Enter Password");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 1;
		
    cons.gridy = 1;
		
    frame.add(passwordField, cons);
		
    cons.gridy = 2;
		
    frame.add(label, cons);
		
    frame.setSize(300, 150);
		
    frame.setVisible(true);
		

	}


}