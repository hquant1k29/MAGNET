public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String name = employeeName.getText();
		
    if (name.equals("") || alreadyInList(name))  {
		
        return;
			
    
		}
    listModel.addElement(employeeName.getText());
		
    list.setSelectedIndex(listModel.getSize()-1);
		
    list.ensureIndexIsVisible(listModel.getSize()-1);
		
    employeeName.setText("");
		

	}


}