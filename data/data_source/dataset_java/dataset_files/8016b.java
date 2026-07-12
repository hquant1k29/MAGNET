public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try (InputStream bis = new ByteArrayInputStream(Files.readAllBytes(file.toPath())))  {
		
        XMLDecoder xd = new XMLDecoder(bis);
			
        model = (DefaultTableModel) xd.readObject();
			
        table.setModel(model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}