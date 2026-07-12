public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String name = employeeName.getText();
		
    if (name.length() > 0 && !alreadyInList(name))  {
		
        listModel.addElement(name);
			
        list.setSelectedIndex(listModel.getSize()-1);
			
        list.ensureIndexIsVisible(listModel.getSize()-1);
			
    
		}
    employeeName.setText("");
		

	}


}