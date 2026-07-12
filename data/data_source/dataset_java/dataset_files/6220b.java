public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println("\nDisplay Dialogs");
		
    for (Window window : Window.getWindows())  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println(dialog.getTitle() + " " + dialog.isDisplayable() + "\n");
				
        
			}
    
		}

	}


}