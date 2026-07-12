public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    System.out.println("Dialogs");
		
    for (Window window : JFrame.getWindows())  {
		
        if (window instanceof JDialog)  {
			
            System.out.println(((JDialog) window).getTitle() + " Displayable: " + ((JDialog) window).isDisplayable());
				
        
			}
    
		}

	}


}