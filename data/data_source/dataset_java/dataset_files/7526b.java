public class GPTCloneBench  {

public static void main (String [] args)  {
	
    JFrame frame = new JFrame ("GridBagLayout Demo");
		
    frame.setLayout (new GridBagLayout ());
		
    JLabel label = new JLabel ("Alternate Label 1");
		
    JTextField textField = new JTextField ("Test Text 1");
		
    JComboBox comboBox = new JComboBox (new String []  {
		"alpha", "beta", "gamma"
		});
		
    GridBagConstraints cons = new GridBagConstraints ();
		
    cons.gridx = 0;
		
    cons.gridy = 0;
		
    cons.weightx = 0.5;
		
    cons.weighty = 0.5;
		
    cons.anchor = GridBagConstraints.CENTER;
		
    frame.add (label, cons);
		
    cons.gridy = 1;
		
    frame.add (textField, cons);
		
    cons.gridy = 2;
		
    cons.fill = GridBagConstraints.BOTH;
		
    frame.add (comboBox, cons);
		
    frame.setSize(400, 400);
		
    frame.setVisible (true);
		

	}


}