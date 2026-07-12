public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    Object o = subItems.get (item);
		
    if (o == null)  {
		
        subComboBox.setModel (new DefaultComboBoxModel ());
			
    
		} else  {
		
        DefaultComboBoxModel dcm = new DefaultComboBoxModel();
			
        String[] strings = (String[]) o;
			
        for(int i = 0;
			 i < strings.length;
			 i++) {
			
            dcm.addElement(strings[i]);
				
        
			}
        subComboBox.setModel (dcm);
			
    
		}

	}


}