public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try(Reader reader = new BufferedReader(new FileReader(file)))  {
		
        XMLDecoder xd = new XMLDecoder(new FileInputStream(file));
			
        model = (DefaultTableModel) xd.readObject();
			
        table.setModel(model);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}