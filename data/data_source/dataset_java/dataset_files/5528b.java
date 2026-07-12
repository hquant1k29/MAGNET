public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    Object o = subItems.get (item);
		
    if (o == null)  {
		
        subComboBox.setModel (new DefaultComboBoxModel ());
			
    
		} else  {
		
        String[] subItemArray = new String[o.length];
			
        for (int i = 0;
			 i < o.length;
			 i++)  {
			
            
            subItemArray[i] = (String) o[i];
				
        
			}
        subComboBox.setModel (new DefaultComboBoxModel (subItemArray));
			
    
		}

	}


}