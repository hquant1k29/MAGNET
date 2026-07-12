public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	 
   System.out.println("Active Dialogs:");
		
   Stream.of(Window.getWindows())
         .filter(JDialog.class::isInstance)
         .map(JDialog.class::cast)
         .forEach(d -> System.out.println("\t" + d.getTitle() + " - " + (d.isDisplayable() ? "Displayable" : "Not displayable")));
		

	}


}