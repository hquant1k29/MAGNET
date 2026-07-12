public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JToggleButton toggleButton = new JToggleButton("Toggle");
		
    JLabel label = new JLabel("Status");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 0;
		
    cons.gridy = 0;
		
    frame.add(toggleButton, cons);
		
    cons.gridy = 1;
		
    frame.add(label, cons);
		
    frame.setSize(300, 200);
		
    frame.setVisible(true);
		

	}


}