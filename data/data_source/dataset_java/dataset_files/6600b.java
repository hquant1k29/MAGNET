public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        Iterator itr = Window.getWindows().iterator();
		
        System.out.println ();
		
        System.out.println ("Display Dialogs");
		
        while(itr.hasNext())  {
		
            Object element = itr.next();
			
            if(element instanceof JDialog)  {
			
                JDialog dialog = (JDialog) element;
				
                System.out.println ("\t" + dialog.getTitle () + " " + dialog.isDisplayable ());
				
            
			}
        
		}

	}


}