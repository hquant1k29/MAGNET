public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String name = employeeName.getText();
		
    if (name != null && !name.trim().isEmpty() && !alreadyInList(name))  {
		
        listModel.addElement(name);
			
        list.setSelectedValue(name, true);
			
    
		}
    employeeName.setText("");
		

	}


}