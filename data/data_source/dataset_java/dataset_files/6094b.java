public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    JFrame frame = new JFrame ("GridBagLayout Demo");
		
    frame.setLayout (new GridBagLayout ());
		
    JLabel label = new JLabel ("Demo Label");
		
    JTextField textField = new JTextField ("Demo Text");
		
    JComboBox comboBox = new JComboBox (new String []  {
		"hello", "goodbye", "foo"
		});
		
    GridBagConstraints cons = new GridBagConstraints ();
		
    cons.insets = new Insets (10, 10, 10, 10);
		
    frame.add (label, cons);
		
    cons.gridx = 0;
		
    cons.insets = new Insets (10, 0, 10, 0);
		
    frame.add (textField, cons);
		
    cons.gridx = 1;
		
    frame.add (comboBox, cons);
		
    frame.pack ();
		
    frame.setVisible (true);
		

	}


}