public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    Object o = subItems.get (item);
		
    subComboBox.setModel (o != null 
        ? new DefaultComboBoxModel ((String []) o) 
        : new DefaultComboBoxModel ());
		

	}


}