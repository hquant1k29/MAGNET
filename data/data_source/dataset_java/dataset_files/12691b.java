public class GPTCloneBench  {

private void transform(HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    short minColIx = rowOld.getFirstCellNum();
		
    short maxColIx = rowOld.getLastCellNum();
		
    for (short colIx = minColIx;
		 colIx < maxColIx;
		 colIx++)  {
		
        XSSFCell cell = rowNew.createCell(colIx, rowOld.getCell(colIx).getCellType());
			
        if (cell != null) this.transform(workbookOld, workbookNew, rowOld.getCell(colIx), cell);
			
    
		}
    this.lastColumn = Math.max(this.lastColumn, maxColIx);
		

	}


}