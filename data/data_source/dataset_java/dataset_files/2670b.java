public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Shutting down all dialogs");
		
    for (Window window : Window.getWindows ())  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println ("Canceling " + dialog.getTitle ());
				
            dialog.dispose ();
				
        
			}
    
		}
    Runtime.getRuntime ().gc ();
		

	}


}