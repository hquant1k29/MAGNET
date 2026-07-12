public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println("Dialog List");
		
    System.out.println("Display Dialogs");
		
    for (Window win : Window.getWindows())  {
		
        if (win instanceof JDialog)  {
			
            System.out.println("\t" + ((JDialog) win).getTitle() + " " + ((JDialog) win).isVisible());
				
        
			}
    
		}

	}


}