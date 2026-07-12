public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    Object o = subItems.get (item);
		
    if (o == null)  {
		
        subComboBox.setModel (new DefaultComboBoxModel ());
			
    
		} else  {
		
        Vector<String> vector = new Vector<String>((String []) o);
			
        subComboBox.setModel (new DefaultComboBoxModel (vector));
			
    
		}

	}


}