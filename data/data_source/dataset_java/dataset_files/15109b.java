public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String name = employeeName.getText();
		
    if (name.equals("") || alreadyInList(name))  {
		
        Toolkit.getDefaultToolkit().beep();
			
    
		} else  {
		
        listModel.insertElementAt(name, list.getSelectedIndex()+1);
			
        list.setSelectedIndex(list.getSelectedIndex());
			
        list.ensureIndexIsVisible(list.getSelectedIndex());
			
        employeeName.setText("");
			
    
		}

	}


}