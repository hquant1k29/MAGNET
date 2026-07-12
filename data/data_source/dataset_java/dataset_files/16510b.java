public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    subComboBox.setModel(subItems.get(item) == null 
        ? new DefaultComboBoxModel<>() 
        : new DefaultComboBoxModel<>((String [])subItems.get(item)));
		

	}


}