public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try (InputStream is = new BufferedInputStream(new FileInputStream(file)))  {
		
        XMLDecoder xd = new XMLDecoder(is);
			
        table.setModel((DefaultTableModel) xd.readObject());
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}