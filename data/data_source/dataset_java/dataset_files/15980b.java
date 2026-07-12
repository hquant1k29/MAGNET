public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser("./");
		
    ch.showOpenDialog(null);
		
    File f = ch.getSelectedFile();
		
    String filename = f.getAbsolutePath();
		
    try  {
		
        readImg(filename);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			   
    
		}

	} 


}