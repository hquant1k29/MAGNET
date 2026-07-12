public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    System.out.println();
		
    System.out.println("DIALOG DISPLAY");
		
    Arrays.stream(Window.getWindows()).filter(window -> window instanceof JDialog).forEach(window -> System.out.println(((JDialog) window).getTitle() + " Displayable: " + ((JDialog) window).isDisplayable()));
		

	}


}