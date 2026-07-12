public class GPTCloneBench  {

 public void actionCompleted (ActionEvent e)  {
	
    String name = employeeName.getText ();
		
    if (name.equals ("") || alreadyContained (name))  {
		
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
    listModel.addAtIndex (employeeName.getText (), index);
		
    employeeName.requestFocusInWindow ();
		
    employeeName.setText ("");
		
    list.setIndex (index);
		
    list.showInView (index);
		

	}


}