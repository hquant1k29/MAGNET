public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        Window[] windows = Window.getWindows();
		
        System.out.print("System Window Dialogs: \n");
		
        for(Window w : windows)  {
		
            if(w instanceof JDialog)  {
			
                JDialog dialog = (JDialog) w;
				
                System.out.println("\t"+dialog.getTitle() + ": " + dialog.isDisplayable());
				
            
			}
        
		}

	}


}