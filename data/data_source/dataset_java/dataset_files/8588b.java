public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JButton button = new JButton("Click Me");
		
    JTextField textField = new JTextField("Type Here");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 0;
		
    cons.gridy = 0;
		
    frame.add(button, cons);
		
    cons.gridy = 1;
		
    frame.add(textField, cons);
		
    frame.setSize(300, 150);
		
    frame.setVisible(true);
		

	}


}