public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    rowOld.cellIterator().forEachRemaining(cell ->  {
		
        XSSFCell cellNew = rowNew.createCell(cell.getColumnIndex(), cell.getCellType());
			
        if (cellNew != null)  {
			
            this.transform(workbookOld, workbookNew, (HSSFCell) cell, cellNew);
				
        
			}
    
		});
		
    this.lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		

	}


}