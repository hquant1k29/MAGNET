public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println("\nDisplay Dialogs\n");
		
    Arrays.asList(Window.getWindows()).stream()
        .filter(window -> window instanceof JDialog)
        .map(window -> (JDialog) window)
        .forEach(dialog -> System.out.println(dialog.getTitle() + " " + dialog.isDisplayable()));
		

	}


}