public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Create Dialog");
		
    JDialog dialog = new JDialog ();
		
    dialog.setUndecorated(true);
		
    dialog.setLayout (null);
		
    for (int i = 0;
		 i < 200;
		 i ++)  {
		
        dialog.add (new JTextField ("title " + i));
			
    
		}
    dialog.setTitle ("Dialog " + count ++);
		
    dialog.pack();
		
    dialog.setVisible (true);
		
    System.out.println ("\tCreated " + dialog.getTitle ());
		

	}


}