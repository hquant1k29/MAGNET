public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try  {
		
        XMLDecoder xd = new XMLDecoder(new FileInputStream(file));
			
        table.setModel((DefaultTableModel) xd.readObject());
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}