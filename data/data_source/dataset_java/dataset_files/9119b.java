public class GPTCloneBench  {

protected void cleanup (JComponent c, boolean remove)  {
	
    if (remove && rows != null)  {
		
        var model = (DefaultTableModel) ((JTable) c).getModel();
			
        List.of(rows).forEach(model::removeRow);
			
    
		}
    rows = null;
		
    addCount = 0;
		
    addIndex = -1;
		

	}


}