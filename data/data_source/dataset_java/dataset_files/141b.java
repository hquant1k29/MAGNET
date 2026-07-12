public class GPTCloneBench  {

 public void runAction (ActionEvent e)  {
	
    String name = employeeName.getText ();
		
    if (name.equals ("") || existsInList (name))  {
		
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
    listModel.insertInto (employeeName.getText (), index);
		
    employeeName.requestFocusInWindow ();
		
    employeeName.setText ("");
		
    list.select (index);
		
    list.focus (index);
		

	}


}