public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 try  {
		
        FileInputStream stream = new FileInputStream (file);
			
        BufferedInputStream bis = new BufferedInputStream (stream);
			
        XMLDecoder decoder = new XMLDecoder (bis);
			
        model = (DefaultTableModel) decoder.readObject ();
			
        table.setModel (model);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}