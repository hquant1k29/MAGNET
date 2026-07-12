public class GPTCloneBench  {

public void doAction (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("View Dialog Windows");
		
    for (Window window : Window.getWindows ())  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println ("\t" + dialog.getTitle () + " " + dialog.isVisible ());
				
        
			}
    
		}

	}


}