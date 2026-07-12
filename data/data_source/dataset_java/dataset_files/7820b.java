public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JCheckBox checkBox = new JCheckBox("Check Me");
		
    JLabel label = new JLabel("Message");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 1;
		
    cons.gridy = 1;
		
    frame.add(checkBox, cons);
		
    cons.gridy = 2;
		
    frame.add(label, cons);
		
    frame.setSize(200, 150);
		
    frame.setVisible(true);
		

	}


}