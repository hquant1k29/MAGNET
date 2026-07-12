public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    for (Frame frame: Frame.getFrames())  {
		
        Window[] ownedWindows = frame.getOwnedWindows();
			
        for (Window window : ownedWindows)  {
			
            if (window instanceof JDialog)  {
				
                JDialog dialog = (JDialog) window;
					
                System.out.println("\tClosing " + dialog.getTitle ());
					
                dialog.dispose();
					
            
				}
        
			}
    
		}
    System.gc();
		

	}


}