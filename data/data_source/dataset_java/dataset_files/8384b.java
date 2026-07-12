public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try(FileInputStream fis = new FileInputStream(file))  {
		
        XMLDecoder xd = new XMLDecoder(fis);
			
        model = (DefaultTableModel) xd.readObject();
			
        table.setModel(model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}