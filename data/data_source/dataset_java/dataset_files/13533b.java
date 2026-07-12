public class GPTCloneBench  {

private static void createAndShowGUI ()  {
	
    final JFrame frame = new JFrame ();
		
    frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    JTable table = new JTable (new String[][]  {
		  {
			 "1", "One" 
			},  {
			 "2", "Two" 
			} 
		}, new String[]  {
		 "Number", "Word" 
		});
		
    frame.add (new JScrollPane (table));
		
    frame.pack ();
		
    frame.setLocationRelativeTo (null);
		
    frame.setVisible (true);
		

	}


}