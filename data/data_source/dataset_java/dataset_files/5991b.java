public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    String name = employeeName.getText ();
		
    if (!"".equals (name) && !alreadyInList (name))  {
		
        int index = list.getSelectedIndex ();
			
        if (index == -1)  {
			
            index = 0;
				
            listModel.insertElementAt (name, index);
				
        
			} else  {
			
            listModel.insertElementAt (name, ++index);
				
        
			}
        employeeName.requestFocusInWindow ();
			
        employeeName.setText ("");
			
        list.setSelectedIndex (index);
			
        list.ensureIndexIsVisible (index);
			    
		} else  {
		
        Toolkit.getDefaultToolkit ().beep ();
			
        employeeName.requestFocusInWindow ();
			
        employeeName.selectAll ();
			
    
		}

	}


}