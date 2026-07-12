public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
		try  {
		
        InputStream is = new FileInputStream (file);
			
        XMLDecoder decoder = new XMLDecoder (is);
			
        model = (DefaultTableModel) decoder.readObject ();
			
        table.setModel (model);
			
    
		} catch (FileNotFoundException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}