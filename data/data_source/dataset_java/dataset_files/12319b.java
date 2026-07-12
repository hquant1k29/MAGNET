public class GPTCloneBench  {

public void show (String columnName)  {
	
    if(hiddenColumns.containsKey(columnName)) {
		
        tcm.addColumn ((TableColumn) hiddenColumns.remove (columnName));
			
        int column = ((Integer) hiddenColumns.remove (":" + columnName)).intValue ();
			
        if (!(tcm.getColumnCount () - 1 < column)) 
            tcm.moveColumn (tcm.getColumnCount () - 1, column);
			
    
		}

	}


}