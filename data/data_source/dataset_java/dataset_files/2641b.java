public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 try  {
		
        InputStream is = new FileInputStream (file);
			
        BufferedInputStream bis = new BufferedInputStream (is);
			
        XMLDecoder decoder = new XMLDecoder (bis);
			
        model = (DefaultTableModel) decoder.readObject ();
			
        table.setModel (model);
			
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}