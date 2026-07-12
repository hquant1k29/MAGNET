public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String name = employeeName.getText();
		
    if (name.equals("") || alreadyInList(name))
        return;
		
    listModel.addElement(name);
		
    list.setSelectedIndex(listModel.getSize()-1);
		
    list.ensureIndexIsVisible(list.getSelectedIndex());
		
    employeeName.setText("");
		

	}


}