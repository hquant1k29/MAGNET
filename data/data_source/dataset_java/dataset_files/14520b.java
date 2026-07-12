public class GPTCloneBench  {

private static void createAndShowGUI ()  {
	
    final JFrame frame = new JFrame ();
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    JComboBox<String> comboBox = new JComboBox<> (new String[]  {
		 "Item 1", "Item 2", "Item 3" 
		});
		
    frame.add (comboBox);
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}