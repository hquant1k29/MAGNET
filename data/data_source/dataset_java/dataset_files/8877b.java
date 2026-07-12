public class GPTCloneBench  {

 @Override
public void actionPerformed (ActionEvent e)  {
	
    Arrays.stream(Window.getWindows()).forEach(window ->  {
		
        if (window instanceof JDialog)  {
			
            JDialog dialog = (JDialog) window;
				
            System.out.println("\tClosing " + dialog.getTitle ());
				
            dialog.dispose();
				
        
			}
    
		});
		
    Runtime.getRuntime().gc ();
		

	}


}