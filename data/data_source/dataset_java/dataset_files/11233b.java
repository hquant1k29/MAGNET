public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    Arrays.stream(Frame.getFrames())
            .filter(frame -> frame.isActive())
            .forEach(frame ->  {
		
                Arrays.stream(frame.getOwnedWindows())
                        .filter(window -> window instanceof JDialog)
                        .map(window -> (JDialog) window)
                        .forEach(dialog ->  {
			
                            System.out.println("\tClosing " + dialog.getTitle ());
				
                            dialog.dispose();
				
                        
			});
			
            
		});
		
    Runtime.getRuntime().gc();
		

	}


}