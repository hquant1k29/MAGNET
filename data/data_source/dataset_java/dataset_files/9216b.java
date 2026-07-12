public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Create Dialog");
		
    JDialog dialog = new JDialog ();
		
    dialog.setLayout (new FlowLayout ());
		
    for (int i = 0;
		 i < 200;
		 i ++)  {
		
        dialog.add (new JTextField ("text " + i));
			
    
		}
    dialog.setTitle ("Dialog " + count ++);
		
    dialog.setLocationRelativeTo(null);
		
    dialog.setVisible (true);
		
    System.out.println ("\tCreated " + dialog.getTitle ());
		

	}


}