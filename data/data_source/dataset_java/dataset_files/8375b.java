public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JLabel label = new JLabel("Example Label");
		
    JButton button = new JButton("Click");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 1;
		
    cons.gridy = 1;
		
    frame.add(label, cons);
		
    cons.gridy = 2;
		
    frame.add(button, cons);
		
    frame.setSize(200, 150);
		
    frame.setVisible(true);
		

	}


}