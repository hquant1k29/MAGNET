public class GPTCloneBench  {

 @Override
public void actionPerformed (ActionEvent e)  {
	
    List<Window> windows = Arrays.asList(Window.getWindows());
		
    windows.stream()
        .filter(JDialog.class::isInstance)
        .map(JDialog.class::cast)
        .forEach(dialog ->  {
		
            System.out.println("\tClosing " + dialog.getTitle ());
			
            dialog.dispose();
			
        
		});
		

	}


}