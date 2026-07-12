public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Dialog Statuses");
		
    for (Window window : Window.getWindows ())  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println ("\t" + dialog.getTitle () + " " + (dialog.isDisplayable() ? "displays" : "does not display") );
				
        
			}
    
		}

	}


}