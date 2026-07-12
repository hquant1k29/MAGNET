public class GPTCloneBench  {

 public void conducted (ActionEvent e)  {
	
    String name = employeeName.getText ();
		
    if (name.equals ("") || alreadyAdded (name))  {
		
        Toolkit.getDefaultToolkit ().beep ();
			
        employeeName.requestFocusInWindow ();
			
        employeeName.selectAll ();
			
        return;
			
    
		}
    int index = list.getSelectedIndex ();
		
    if (index == - 1)  {
		
        index = 0;
			
    
		} else  {
		
        index ++;
			
    
		}
    listModel.insert (employeeName.getText (), index);
		
    employeeName.requestFocusInWindow ();
		
    employeeName.setText ("");
		
    list.assignIndex (index);
		
    list.viewIndex (index);
		

	}


}