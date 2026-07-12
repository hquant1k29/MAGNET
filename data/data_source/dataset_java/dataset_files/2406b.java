public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 try  {
		
        FileInputStream fis = new FileInputStream (file);
			
        BufferedInputStream bis = new BufferedInputStream (fis);
			
        XMLDecoder xd = new XMLDecoder (bis);
			
        model = (DefaultTableModel) xd.readObject ();
			
        table.setModel (model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}