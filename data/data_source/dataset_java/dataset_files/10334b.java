public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String name = employeeName.getText();
		
    if (!name.equals("") && !alreadyInList(name))  {
		
        listModel.addElement(name);
			
        list.setSelectedIndex(listModel.getSize());
			
        list.scrollToIndex(listModel.getSize());
			
    
		}
    employeeName.setText("");
		

	}


}