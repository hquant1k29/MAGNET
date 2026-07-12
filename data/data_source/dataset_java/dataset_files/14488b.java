public class GPTCloneBench  {

private void expandAllNodes(JTree tree)  {
	
    int i = 0;
		
    do  {
		
        tree.expandRow(i);
			
        i++;
			
    
		} while (i < tree.getRowCount());
		

	}


}