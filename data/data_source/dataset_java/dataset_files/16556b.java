public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    if (subItems.containsKey(item))  {
		
        subComboBox.setModel(new DefaultComboBoxModel<>((String [])subItems.get(item)));
			
    
		} else  {
		
        subComboBox.setModel(new DefaultComboBoxModel<>());
			
    
		}

	}


}