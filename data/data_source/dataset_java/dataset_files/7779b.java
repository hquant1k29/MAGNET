public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	 
   System.out.println("Scanning active dialogs...");
		
   for (Window window : Window.getWindows())  {
		
      if (window instanceof JDialog)  {
			
        JDialog dialog = (JDialog) window;
				
        System.out.println("\tDialog: " + dialog.getTitle() + ", State: " + (dialog.isDisplayable() ? "Active" : "Inactive"));
				
      
			}
   
		}

	}


}