public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	 
   System.out.println("Dialog Details:");
		
   Arrays.asList(Window.getWindows())
         .stream()
         .filter(JDialog.class::isInstance)
         .map(w -> (JDialog) w)
         .forEach(dialog -> System.out.println("\t" + dialog.getTitle() + " " + (dialog.isDisplayable() ? "Visible" : "Not Visible")));
		

	}


}