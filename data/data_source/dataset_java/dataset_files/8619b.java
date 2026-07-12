public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println("");
		
    System.out.println("Close Dialogs");
		
    Collection<Window> windows = Arrays.asList(Window.getWindows());
		
    windows.forEach(window ->  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println("\tClosing " + dialog.getTitle());
				
            dialog.dispose();
				
        
			}
    
		});
		
    Runtime.getRuntime().gc();
		

	}


}