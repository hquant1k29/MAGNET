public class GPTCloneBench  {

protected void cleanup(JComponent c, boolean remove)  {
	
    var source = (JTable) c;
		
    var model = (DefaultTableModel) source.getModel();
		
     if (remove && rows != null)  {
		
        List.of(rows).forEach(model::removeRow);
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}