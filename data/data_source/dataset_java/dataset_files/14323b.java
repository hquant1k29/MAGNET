public class GPTCloneBench  {

public void show (String columnName)  {
	
    Object o = hiddenColumns.get(columnName);
		
    if (o != null)  {
		
        hiddenColumns.remove (columnName);
			
        tcm.addColumn ((TableColumn) o);
			
        int column = ((Integer) hiddenColumns.remove (":" + columnName)).intValue ();
			
        if (tcm.getColumnCount () > column) {
			
            tcm.moveColumn (tcm.getColumnCount () - 1, column);
				
        
			}
    
		}

	}


}