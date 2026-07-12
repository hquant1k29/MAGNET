public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
		
    fileChooser.setFileFilter(new FileNameExtensionFilter(".png", "png"));
		
    int result = fileChooser.showSaveDialog(DrawCanvas.this);
		
    if (result == JFileChooser.APPROVE_OPTION)
     {
		
        try  {
			
            BufferedImage bi = new BufferedImage(canvasImg.getWidth(null), canvasImg.getHeight(null), BufferedImage.TYPE_INT_ARGB);
				
            ImageIO.write(bi, "png", fileChooser.getSelectedFile());
				
        
			} catch (IOException e1)  {
			
            showError(e1);
				
        
			}
    
		}

	}


}