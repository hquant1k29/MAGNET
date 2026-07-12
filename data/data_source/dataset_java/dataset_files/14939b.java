public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    configureSheetProperties(sheetOld, sheetNew);
		
    configureRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    configureColumnProperties(sheetOld, sheetNew);
		
    configureMergedRegions(sheetOld, sheetNew);
		

	}


}