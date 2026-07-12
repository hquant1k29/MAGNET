public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    String item = (String) mainComboBox.getSelectedItem ();
		
    Object o = subItems.get (item);
		
    if (o == null)  {
		
        subComboBox.removeAllItems();
			
    
		} else  {
		
        String[] items = (String[]) o;
			
        for (String s : items) {
			
            subComboBox.addItem(s);
				
        
			}
    
		}

	}


}