public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    Object o = subItems.get (item);
		
    DefaultComboBoxModel model = new DefaultComboBoxModel();
		
    if (o == null)  {
		
        subComboBox.removeAllItems();
			
    
		} else  {
		
        for (String s : (String[])o)  {
			
			model.addElement (s);
				
        
			}
        subComboBox.setModel(model);
			
    
		}

	} 


}