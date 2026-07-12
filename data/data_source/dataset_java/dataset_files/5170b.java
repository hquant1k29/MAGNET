public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Show Message Boxes");
		
    for (Window window : Window.getWindows ())  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println ("\t" + dialog.getTitle () + " " + dialog.isShowing ());
				
        
			}
    
		}

	}


}