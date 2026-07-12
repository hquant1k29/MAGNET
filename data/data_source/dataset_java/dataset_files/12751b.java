public class GPTCloneBench  {

 private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	XSSFCell cellNew;
		
    lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		
    rowNew.setHeight(rowOld.getHeight());
		
    for (int colIndex = 0;
		 colIndex < rowOld.getLastCellNum();
		 colIndex++)  {
		
        HSSFCell cell = rowOld.getCell(colIndex);
			
        cellNew = rowNew.createCell(cell.getColumnIndex(), cell.getCellType());
			 
        if (cellNew != null)  {
			
            transform(workbookOld, workbookNew, (HSSFCell) cell, cellNew);
				
        
			}
    
		} 

	}


}