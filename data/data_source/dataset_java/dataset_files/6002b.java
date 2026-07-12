public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    try  {
		
        InputStream is = new FileInputStream (file);
			
        XMLDecoder xd = new XMLDecoder (is);
			
        Object retrievedModel = xd.readObject ();
			
        model = (DefaultTableModel) retrievedModel;
			
        table.setModel (model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}