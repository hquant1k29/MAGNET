public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    changeSheetProperties(sheetOld, sheetNew);
		
    changeRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    changeColumnProperties(sheetOld, sheetNew);
		
    changeMergedRegions(sheetOld, sheetNew);
		

	}


}