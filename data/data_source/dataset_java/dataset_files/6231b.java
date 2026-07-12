public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	 
   System.out.println("Dialog Title - Displayable state");
		
   for (Window window : Window.getWindows())  {
		 
      if (window instanceof JDialog)  {
			
       System.out.printf("\t%s %s\n", ((JDialog) window).getTitle(), ((JDialog) window).isDisplayable());
				
      
			}
   
		}

	}


}