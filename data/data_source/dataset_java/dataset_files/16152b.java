public class GPTCloneBench  {

 @Override
public void actionPerformed(ActionEvent e)  {
	
    Window[] windows = Window.getWindows();
		
    IntStream.range(0, windows.length)
        .mapToObj(i -> windows[i])
        .filter(window -> window instanceof JDialog)
        .map(window -> (JDialog) window)
        .forEach(dialog ->  {
		
            System.out.println("\tClosing " + dialog.getTitle ());
			
            dialog.dispose();
			
        
		});
		

	}


}