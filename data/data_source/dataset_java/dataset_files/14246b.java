public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, HSSFSheet sheetOld, XSSFSheet sheetNew)  {
	
    migrateSheetProperties(sheetOld, sheetNew);
		
    migrateRows(workbookOld, workbookNew, sheetOld, sheetNew);
		
    migrateColumnProperties(sheetOld, sheetNew);
		
    migrateMergedRegions(sheetOld, sheetNew);
		

	}


}