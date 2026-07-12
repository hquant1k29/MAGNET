public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    if (ch.showSaveDialog(null) == JFileChooser.APPROVE_OPTION)  {
		
    try  {
			
        Path path = Paths.get(ch.getSelectedFile().getAbsolutePath());
				
        byte[] bytes = Files.readAllBytes(path);
				
        ByteArrayInputStream in = new ByteArrayInputStream(bytes);
				
        ImageIO.write(ImageIO.read(in), "png", ch.getSelectedFile());
				
    
			} catch (IOException ioException)  {
			
        showError(ioException);
				
        
			}
    
		}

	}


}