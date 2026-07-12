public class GPTCloneBench  {

private void expandAllNodes(JTree tree)  {
	
    int i = 0;
		
    while(true)  {
		
        if(i >= tree.getRowCount()) break;
			
        tree.expandRow(i);
			
        i++;
			
    
		}

	}


}