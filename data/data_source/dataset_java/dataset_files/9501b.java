public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try  {
		
        model = (DefaultTableModel) new XMLDecoder(new FileInputStream(file)).readObject();
			
        table.setModel(model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}