public class GPTCloneBench  {

  private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	XSSFCell cellNew;
		
    rowNew.setHeight(rowOld.getHeight());
		
    for (int colIdx = 0;
		 colIdx < rowOld.getLastCellNum();
		 colIdx++)  {
		
        XSSFCell cellOld = rowOld.getCell(colIdx);
			
        cellNew = rowNew.createCell(cellOld.getColumnIndex(), cellOld.getCellType());
			
        this.transform(workbookOld, workbookNew, (HSSFCell) cellOld, cellNew);
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, rowOld.getLastCellNum());
		

	}


}