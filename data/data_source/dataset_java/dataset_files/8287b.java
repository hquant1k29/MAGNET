public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        System.out.println();
		
        System.out.print("Dialog Windows: \n");
		
        List<Window> windows = Window.getWindows();
		
        for(Window w : windows)  {
		
            if(w instanceof JDialog)  {
			
                JDialog dialog = (JDialog) w;
				
                System.out.println("\t"+dialog.getTitle() + " state: " + dialog.isDisplayable());
				
            
			}
        
		}

	}


}