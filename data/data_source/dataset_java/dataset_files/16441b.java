public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String name = employeeName.getText ();
		
    if (alreadyInList (name))  {
		
        Toolkit.getDefaultToolkit ().beep ();
			
        employeeName.requestFocus ();
			
    
		} else  {
		
        listModel.addElement (name);
			
        list.setSelectedValue (name, true);
			
    
		}
    employeeName.setText ("");
		

	}


}