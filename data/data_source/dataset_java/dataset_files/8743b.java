public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        System.out.println ();
		
        System.out.println ("Display Dialogs");
		
        Window[] windows = Window.getWindows();
		
        for(int i = 0;
		 i < windows.length;
		 i++)  {
		
            Window w = windows[i];
			
            if(windows[i] instanceof JDialog)  {
			
                JDialog dialog = (JDialog) w;
				
                System.out.println ("\t" + dialog.getTitle () + " " + dialog.isDisplayable ());
				
            
			}
        
		}

	}


}