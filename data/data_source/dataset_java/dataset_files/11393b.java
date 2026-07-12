public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    cloneSheetProperties(sheetOld, sheetNew);
		
    cloneRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    cloneColumnProperties(sheetOld, sheetNew);
		
    cloneMergedRegions(sheetOld, sheetNew);
		

	}


}