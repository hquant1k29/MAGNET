public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        ArrayList<Window> windows = Window.getWindows();
		
        System.out.println ();
		
        System.out.println ("Display Dialogs");
		
        for (Window w : windows)  {
		
            if (w instanceof JDialog)  {
			
                JDialog dialog = (JDialog) w;
				
                System.out.println ("\t" + dialog.getTitle () + " " + dialog.isDisplayable ());
				
            
			}
        
		}

	}


}