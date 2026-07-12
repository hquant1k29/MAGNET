public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    DefaultComboBoxModel model;
		
    if (subItems.get(item) != null)  {
		
        model = new DefaultComboBoxModel<>((String [])subItems.get(item));
			
    
		} else  {
		
        model = new DefaultComboBoxModel<>();
			
    
		}
    subComboBox.setModel(model);
		

	}


}