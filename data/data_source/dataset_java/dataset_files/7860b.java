public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println("\nDialog Display");
		
    for (Window window : Window.getWindows())  {
		
        if (window instanceof JDialog)  {
			
            System.out.println(((JDialog) window).getTitle() + "\n" + ((JDialog) window).isDisplayable());
				
        
			}
    
		}

	}


}