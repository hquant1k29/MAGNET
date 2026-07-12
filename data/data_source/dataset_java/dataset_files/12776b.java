public class GPTCloneBench  {

private static void createAndShowGUI ()  {
	
    final JFrame frame = new JFrame ();
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    frame.setLayout (new BoxLayout (frame.getContentPane (), BoxLayout.Y_AXIS));
		
    JButton button = new JButton ("Exit");
		
    button.addActionListener (e -> System.exit (0));
		
    frame.add (button);
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}