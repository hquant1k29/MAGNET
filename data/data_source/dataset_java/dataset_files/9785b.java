public class GPTCloneBench  {

private void expandAllNodes (JTree tree)  {
	
    for (int i = 0;
		 i < tree.getRowCount ();
		 i++)  {
		
        tree.expandRow (i);
			
    
		}

	}


}