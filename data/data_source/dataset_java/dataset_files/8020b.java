public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Create Dialog");
		
    JDialog dialog = new JDialog ();
		
    dialog.setLayout (new BorderLayout ());
		
    for (int i = 0;
		 i < 200;
		 i ++)  {
		
        dialog.add (new JTextField ("some text"), BorderLayout.CENTER);
			
    
		}
    dialog.setTitle ("Dialog " + count ++);
		
    dialog.pack();
		
    dialog.setVisible (true);
		
    System.out.println ("\tCreated " + dialog.getTitle ());
		

	}


}