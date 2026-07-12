public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        for (Window window : Window.getWindows ())  {
		
            System.out.println ();
			
            System.out.println ("Display Dialogs");
			
            if (window instanceof JDialog)  {
			
                JDialog dialog = (JDialog) window;
				
                System.out.println ("\t" + dialog.getTitle () + " " + dialog.isDisplayable ());
				
            
			}
        
		} 

	}


}