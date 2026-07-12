public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    System.err.println ();
		
    System.err.println ("Display Dialogs");
		
    for (Window window : Window.getWindows ())  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println ("\t" + dialog.getTitle () + " " + dialog.isDisplayable ());
				
        
			}
    
		}

	}


}