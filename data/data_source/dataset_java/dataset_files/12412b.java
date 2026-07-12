public class GPTCloneBench  {

public void show (String columnName)  {
	
    Object o = hiddenColumns.remove (columnName);
		
    if (o != null)  {
		
        tcm.addColumn ((TableColumn) o);
			
        int column = ((Integer) hiddenColumns.remove (":" + columnName)).intValue ();
			
        if (tcm.getColumnCount () - 1 > column)
            tcm.moveColumn (tcm.getColumnCount () - 1, column);
			
    
		}

	}


}