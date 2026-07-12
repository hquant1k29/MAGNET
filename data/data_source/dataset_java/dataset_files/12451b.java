public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    subComboBox.setModel(subItems.containsKey(item) 
        ? new DefaultComboBoxModel((String[]) subItems.get(item)) 
        : new DefaultComboBoxModel());
		

	}


}