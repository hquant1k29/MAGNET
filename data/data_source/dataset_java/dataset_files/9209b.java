public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    System.out.println("Close Dialogs");
		
    Window[] windows = Window.getWindows();
		
    for (int i=0;
		 i < windows.length;
		 i++)  {
		
        if (windows[i] instanceof JDialog)  {
			
            JDialog dialog = (JDialog) windows[i];
				
            System.out.println("\tClosing " + dialog.getTitle());
				
            dialog.dispose();
				
        
			}
    
		}
    Runtime.getRuntime().gc();
		

	}


}