public class GPTCloneBench  {

 @Override
public void actionPerformed(ActionEvent e)  {
	
    Stream.of(Window.getWindows())
        .filter(JDialog.class::isInstance)
        .map(window -> (JDialog) window)
        .forEach(dialog ->  {
		
            System.out.println("\tClosing " + dialog.getTitle ());
			
            dialog.dispose();
			
        
		});
		
    System.gc();
		

	}


}