public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    System.out.println ();
		
    System.out.println ("Display Windows");
		
    for (Window window : Window.getWindows ())  {
		
        if (window instanceof Window)  {
			
            System.out.println ("\t" + window.getName () + " " + window.isShowing ());
				
        
			}
    
		}

	}


}