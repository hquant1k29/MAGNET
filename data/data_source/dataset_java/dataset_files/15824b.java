public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	 
   System.out.println("dialogs:" + Arrays.stream(Window.getWindows())
      .filter(JDialog.class::isInstance)
      .map(w -> "\t" + ((JDialog) w).getTitle() + " " + ((JDialog) w).isDisplayable())
      .collect(Collectors.joining("\n")));
		

	}


}