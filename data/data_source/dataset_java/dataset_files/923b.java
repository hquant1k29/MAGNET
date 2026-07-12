public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    String name = employeeName.getText ();
		
    if (name.equals ("") || hasBeenEntered(name))  {
		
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
    listModel.addElementAt (employeeName.getText (), index);
		
    employeeName.requestFocusInWindow ();
		
    employeeName.setText ("");
		
    list.detectSelection (index);
		
    list.showIndex (index);
		

	}


}