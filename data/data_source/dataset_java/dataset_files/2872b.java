public class GPTCloneBench  {

 public void completed (ActionEvent e)  {
	
    String name = employeeName.getText ();
		
    if (name.equals ("") || previouslyExisted (name))  {
		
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
    listModel.addAt (employeeName.getText (), index);
		
    employeeName.requestFocusInWindow ();
		
    employeeName.setText ("");
		
    list.markIndex (index);
		
    list.highlight (index);
		

	}


}