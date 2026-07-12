public class GPTCloneBench  {

protected synchronized void cleanup(JComponent c, boolean remove)  {
	
    var source = (JTable) c;
		
    var model = (DefaultTableModel) source.getModel();
		
    if(remove && rows != null)  {
		
        Arrays.stream(rows).forEachOrdered(i -> model.removeRow(i));
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}