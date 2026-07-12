public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    DefaultComboBoxModel model;
		
    if (subItems.containsKey(item))  {
		
        model = new DefaultComboBoxModel((String [])subItems.get(item));
			
    
		} else  {
		
        model = new DefaultComboBoxModel<>();
			
    
		}
    subComboBox.setModel(model);
		

	}


}