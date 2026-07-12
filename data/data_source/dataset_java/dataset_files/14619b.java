public class GPTCloneBench  {

private static void createAndShowGUI ()  {
	
    final JFrame frame = new JFrame ();
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    JTextArea textArea = new JTextArea (5, 30);
		
    frame.add (new JScrollPane (textArea));
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}