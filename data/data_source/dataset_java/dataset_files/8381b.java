public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Create Dialog");
		
    JDialog dialog = new JDialog ();
		
    dialog.setLayout (new BorderLayout());
		
    for (int i = 0;
		 i < 200;
		 i ++)  {
		
        dialog.add (new JTextArea ("line " + i), BorderLayout.CENTER);
			
    
		}
    dialog.setTitle ("Dialog " + count ++);
		
    dialog.setSize(600,600);
		
    dialog.setVisible (true);
		
    System.out.println ("\tCreated " + dialog.getTitle ());
		

	}


}