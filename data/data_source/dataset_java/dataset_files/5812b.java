public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    JDialog dialog = new JDialog ();
		
    System.out.println ("Create Dialog");
		
    dialog.getContentPane ().setLayout (null);
		
    for (int i = 0;
		 i < 200;
		 i ++)  {
		
        JTextField textField = new JTextField ("some text");
			
        dialog.add (textField);
			
    
		}
    dialog.setTitle ("Dialog " + count ++);
		
    dialog.setLocation (count * 25, count * 25);
		
    dialog.setVisible (true);
		
    System.out.println ("\tCreated " + dialog.getTitle ());
		
    System.out.println ();
		

	}


}