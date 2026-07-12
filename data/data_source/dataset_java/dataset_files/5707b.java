public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew) {
	
    XSSFCell cellNew;
		 
    rowNew.setHeight(rowOld.getHeight());
		
    int lastCol = this.lastColumn;
		 
    for (Cell cell : rowOld)  {
		
        cellNew = rowNew.createCell (cell.getColumnIndex (), cell.getCellType ());
			
        if (cellNew != null) this.transform (workbookOld, workbookNew, (HSSFCell) cell, cellNew);
			
        if (cell.getColumnIndex() > lastCol)  {
			
            lastCol = cell.getColumnIndex();
				 
        
			}
    
		}
    if (lastCol > this.lastColumn)  {
		
        this.lastColumn = lastCol;
			
    
		}

	}


}