public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    JFileChooser saver = new JFileChooser();
		
    int saveValue = saver.showSaveDialog(null);
		
    if (saveValue == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            ImageIO.write(renderedCanvas, "png", saver.getSelectedFile());
				
        
			} catch (IOException ex)  {
			
            System.err.println(ex);
				
        
			}
    
		}

	}


}