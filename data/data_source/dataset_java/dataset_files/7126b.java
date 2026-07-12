public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println("");
		
    System.out.println("Close Dialogs");
		
    Set<Window> windows = new HashSet<>(Arrays.asList(Window.getWindows()));
		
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