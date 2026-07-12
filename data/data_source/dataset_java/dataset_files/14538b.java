public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
		
    JLabel label = new JLabel("Number Spinner");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 1;
		
    cons.gridy = 1;
		
    frame.add(spinner, cons);
		
    cons.gridy = 2;
		
    frame.add(label, cons);
		
    frame.setSize(200, 150);
		
    frame.setVisible(true);
		

	}


}