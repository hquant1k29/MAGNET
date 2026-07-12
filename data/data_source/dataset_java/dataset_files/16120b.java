public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    System.out.println("Dialogs");
		
    Arrays.stream(Window.getWindows())
          .filter(w -> w instanceof JDialog)
          .map(w -> (JDialog) w)
          .forEach(d -> System.out.println(d.getTitle() + " " + d.isDisplayable()));
		

	}


}