/*import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CompareDirectoryFiles {
	
	public static void main(String[] args) {

		// compareFileSize(new File("D:/VendorLink_checkout/SM_UAT_bkp/compare
		// classes/dir1"), new File("D:/VendorLink_checkout/SM_UAT_bkp/compare
		// classes/dir2"));
		List<String>	fileOneList = new ArrayList<>();
		List<String>	fileTwoList = new ArrayList<>();
		Map<String,String> fileOneMap = new HashMap<>();
		Map<String,String> fileTwoMap = new HashMap<>();
		List<String>	diffList = new ArrayList<>();
		
		
		try {
			FileInputStream fisOne = new FileInputStream(new File("D:\\VendorLink_checkout\\SM_UAT_bkp\\Local.xlsx"));
			FileInputStream fisTwo = new FileInputStream(new File("D:\\VendorLink_checkout\\SM_UAT_bkp\\UAT.xlsx"));
			//FileInputStream fisOne = new FileInputStream(new File("D:\\VendorLink_checkout\\SM_UAT_bkp\\File1.xlsx"));
			//FileInputStream fisTwo = new FileInputStream(new File("D:\\VendorLink_checkout\\SM_UAT_bkp\\File2.xlsx"));

			//FileOutputStream diffFile = new FileOutputStream("D:\\VendorLink_checkout\\SM_UAT_bkp\\DiffFile.xlsx");
			
			XSSFWorkbook wb1 = new XSSFWorkbook(fisOne);
			XSSFWorkbook wb2 = new XSSFWorkbook(fisTwo);
			XSSFSheet sheet1 = wb1.getSheetAt(0);
			XSSFSheet sheet2 = wb2.getSheetAt(0);
			
			for (Row row : sheet1) 
			{
				for (Cell cell : row) 
				{
					String value = cell.getStringCellValue().trim();
					fileOneList.add(value);
					fileOneMap.put(value.split(" ")[0], value.split(" ")[1]);
				}
				System.out.println();
			}
			for (Row row : sheet2) 
			{
				for (Cell cell : row) 
				{
					String value = cell.getStringCellValue().trim();
					fileTwoList.add(cell.getStringCellValue().trim());
					fileTwoMap.put(value.split(" ")[0], value.split(" ")[1]);
				}
				System.out.println();
			}
			if(fileOneList.size()>fileTwoList.size()){
				diffList = fileOneList.stream().filter(name1 -> !fileTwoList.contains(name1))
						.collect(Collectors.toList());
			}else{
				diffList = fileTwoList.stream().filter(name1 -> !fileOneList.contains(name1))
						.collect(Collectors.toList());
			}
			diffList =	fileOneList.stream().filter(name1 -> !fileTwoList.contains(name1))
			.collect(Collectors.toList());
			diffList.add("--- Next file ---");
			diffList.addAll(fileTwoList.stream().filter(name1 -> !fileOneList.contains(name1))
			.collect(Collectors.toList()));
			
			fileOneList.stream().forEach(f1 -> {
				String[] file1 = f1.trim().split(" ");
				fileTwoList.stream().forEach(f2 -> {
					String[] file2 = f2.trim().split(" ");
					if(file1[0].equals(file2[0]) && !file1[1].equals(file2[1])){
						
					}
				});
			});
			
			diffList.stream().forEach(f -> System.out.println(f));
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void compareFileSize(File fileOne,File fileTwo){
		
		ArrayList<File>	fileOneList = (ArrayList<File>) Arrays.asList(fileOne.listFiles());
		ArrayList<File>	fileTwoList = (ArrayList<File>) Arrays.asList(fileTwo.listFiles());
		ArrayList<File>	filteredList = (ArrayList<File>) fileOneList.stream().filter(two -> fileTwoList.stream()
	              .anyMatch(one -> one.getName().equals(two.getName()) && two.length() == one.length())) 
	              .collect(Collectors.toList());
		filteredList.stream().forEach(f -> System.out.println(f.getName()));
		for(File file:fileOne.listFiles()){
			if(file.isFile()){
				
			}else if(file.isDirectory()){
				compareFileSize(fileOne, fileTwo);
			}
		}
		
	}
	
	public static boolean compareList(ArrayList ls1, ArrayList ls2)  
	{  
	//converts List into String and checks string are equal or not  
	return ls1.toString().contentEquals(ls2.toString())?true:false;  
	}  
}
*/