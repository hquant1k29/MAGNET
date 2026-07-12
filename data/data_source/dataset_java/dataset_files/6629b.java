public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JRadioButton radioButton = new JRadioButton("Option 1");
		
    JLabel label = new JLabel("Selected");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 0;
		
    cons.gridy = 1;
		
    frame.add(radioButton, cons);
		
    cons.gridy = 2;
		
    frame.add(label, cons);
		
    frame.setSize(300, 150);
		
    frame.setVisible(true);
		

	}


}