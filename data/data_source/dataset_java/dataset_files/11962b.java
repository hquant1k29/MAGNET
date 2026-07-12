public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String name = employeeName.getText();
		
    if (name.trim().isEmpty() || alreadyInList(name))  {
		
        Toolkit.getDefaultToolkit().beep();
			
        employeeName.requestFocusInWindow();
			
        return;
			
    
		}
    listModel.insertElementAt(name, list.getSelectedIndex()+1);
		
    employeeName.setText("");
		
    list.setSelectedIndex(list.getSelectedIndex());
		
    list.ensureIndexIsVisible(list.getSelectedIndex());
		

	}


}