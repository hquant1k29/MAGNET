public class GPTCloneBench  {

protected void cleanup(JComponent c, boolean remove)  {
	
    if (remove && rows != null)  {
		
        var model = (DefaultTableModel) ((JTable) c).getModel();
			
        Arrays.stream(rows).mapToObj(i -> i).collect(Collectors.toCollection(LinkedList::new)).descendingIterator().forEachRemaining(model::removeRow);
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}