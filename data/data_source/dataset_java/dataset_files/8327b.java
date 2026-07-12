public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try (InputStream is = new FileInputStream(file))  {
		
        XMLDecoder xd = new XMLDecoder(new BufferedInputStream(is));
			
        model = (DefaultTableModel) xd.readObject();
			
        table.setModel(model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}