public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    if (ch.showSaveDialog(null) == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            BufferedImage canvasImage = someFunctionToGetCanvasImage();
				
            ImageIO.write(canvasImage, "png", ch.getSelectedFile());
				
        
			} catch (IOException ioe)  {
			
            showError(ioe);
				
            ioe.printStackTrace();
				
        
			}
    
		}

	}


}