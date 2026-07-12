public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    modifySheetProperties(sheetOld, sheetNew);
		
    modifyRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    modifyColumnProperties(sheetOld, sheetNew);
		
    modifyMergedRegions(sheetOld, sheetNew);
		

	}


}