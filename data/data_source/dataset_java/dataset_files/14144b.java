public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String name = employeeName.getText ().trim();
		
    if (name.isEmpty () || alreadyInList (name))  {
		
        Toolkit.getDefaultToolkit ().beep ();
			
        employeeName.requestFocusInWindow ();
			
        employeeName.selectAll ();
			
        return;
			
    
		}
    listModel.insertElementAt (name, list.getSelectedIndex () + 1);
		
    employeeName.requestFocusInWindow ();
		
    employeeName.setText ("");
		
    list.setSelectedIndex (list.getSelectedIndex ());
		
    list.ensureIndexIsVisible (list.getSelectedIndex ());
		

	}


}