public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String name = employeeName.getText().trim();
		
    if (name.isEmpty() || alreadyInList(name))
        return;
		
    listModel.addElement(name);
		
    list.setSelectedIndex(listModel.getSize()-1);
		
    list.ensureIndexIsVisible(listModel.getSize()-1);
		
    employeeName.setText("");
		

	}


}