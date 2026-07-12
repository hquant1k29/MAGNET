public class GPTCloneBench  {

 @Override
public void actionPerformed (ActionEvent e)  {
	
    List<JDialog> dialogs = Stream.of(Window.getWindows())
            .filter(JDialog.class::isInstance)
            .map(JDialog.class::cast)
            .collect(Collectors.toList());
		
    dialogs.forEach(dialog ->  {
		
        System.out.println("\tClosing " + dialog.getTitle ());
			
        dialog.dispose();
			   
    
		});
		

	}


}