public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Create Dialog");
		
    JDialog dialog = new JDialog ();
		
    dialog.setLayout (new GridLayout(10,20));
		
    for (int i = 0;
		 i < 200;
		 i ++)  {
		
        dialog.add (new JTextField ("field " + i));
			
    
		}
    dialog.setTitle ("Dialog " + count ++);
		
    dialog.setSize(400,400);
		
    dialog.setVisible (true);
		
    System.out.println ("\tCreated " + dialog.getTitle ());
		

	}


}