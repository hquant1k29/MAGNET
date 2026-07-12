public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	 
   System.out.println("Display Dialogs");
		
   Stream.of(Window.getWindows())
         .filter(w -> w instanceof JDialog)
         .map(w -> "\t" + ((JDialog) w).getTitle() + " - " + ((JDialog) w).isDisplayable())
         .forEach(System.out::println);
		

	}


}