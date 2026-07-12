public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	 
   System.out.println("Active Dialog Status:");
		
   for (Window window : Window.getWindows())  {
		 
      if (window instanceof JDialog)  {
			
       System.out.println(String.format("\t%s: %s", ((JDialog) window).getTitle(), ((JDialog) window).isDisplayable() ? "Displayable" : "Not displayable"));
				
      
			}
   
		}

	}


}