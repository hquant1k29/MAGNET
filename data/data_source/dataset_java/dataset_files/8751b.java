public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JLabel label = new JLabel("Welcome");
		
    JTextField textField = new JTextField("Example Text");
		
    JComboBox comboBox = new JComboBox(new String[] {
		"one", "two", "three"
		});
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridy = 1;
		
    frame.add(label, cons);
		
    cons.gridy = 2;
		
    frame.add(textField, cons);
		
    cons.gridy = 3;
		
    frame.add(comboBox, cons);
		
    frame.setSize(300, 200);
		
    frame.setVisible(true);
		

	}


}