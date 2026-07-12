public class GPTCloneBench  {

private void expandAllNodes(JTree tree)  {
	
    Iterator<TreePath> iterator = tree.getBorderPathsIterator(null);
		
    while (iterator.hasNext())  {
		
        TreePath path = iterator.next();
			
        tree.expandPath(path);
			
    
		}

	}


}