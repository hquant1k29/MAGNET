public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 try  {
		
        FileInputStream stream = new FileInputStream (file);
			
        InputStream bufferedStream = new BufferedInputStream (stream);
			
        XMLDecoder xd = new XMLDecoder (bufferedStream);
			
        model = (DefaultTableModel) xd.readObject ();
			
        table.setModel (model);
			
    
		} catch (FileNotFoundException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}