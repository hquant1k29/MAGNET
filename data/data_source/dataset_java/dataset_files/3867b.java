public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
		try  {
		
        BufferedInputStream inputStream = new BufferedInputStream (new FileInputStream (file));
			
        XMLDecoder xd = new XMLDecoder (inputStream);
			
        model = (DefaultTableModel) xd.readObject ();
			
        table.setModel (model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}