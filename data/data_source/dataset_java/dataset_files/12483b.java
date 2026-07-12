public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    if (subItems.get(item) != null)  {
		
        subComboBox.setModel(new DefaultComboBoxModel((String [])subItems.get(item)));
			
    
		} else  {
		
        subComboBox.setModel(new DefaultComboBoxModel());
			
    
		}

	}


}