public class GPTCloneBench  {

private void expandAllNodes (JTree tree)  {
	
     int i = 0;
		 
     while (i < tree.getRowCount())  {
		
        tree.expandRow(i);
			 
        i++;
			
    
		}

	}


}