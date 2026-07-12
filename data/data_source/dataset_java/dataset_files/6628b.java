public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try  {
		
        model = (DefaultTableModel) new XStream().fromXML(new FileInputStream(file));
			
        table.setModel(model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}