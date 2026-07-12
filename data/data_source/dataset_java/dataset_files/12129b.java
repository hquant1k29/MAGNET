public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println("\nDisplay Dialogs");
		
    Stream.of(Window.getWindows())
          .filter(JDialog.class::isInstance)
          .map(JDialog.class::cast)
          .forEach(d -> System.out.println(d.getTitle() + " is displayable: " + d.isDisplayable()));
		

	}


}