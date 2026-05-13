package managers;
 
import com.google.gson.JsonParser;
import dataProvider.ConfigFileReader;
import dataProvider.ExcelReader;

import java.util.Map;

public class FileReaderManager {
 
	private static FileReaderManager fileReaderManager = new FileReaderManager();
	private static ConfigFileReader configFileReader;
	private static ExcelReader excelReader;
 
	private FileReaderManager() {
	}
 
	 public static FileReaderManager getInstance( ) {
	      return fileReaderManager;
	 }
 
	 public ConfigFileReader getConfigReader() {
		 return (configFileReader == null) ? new ConfigFileReader() : configFileReader;
	 }

	 public ExcelReader getExcelReader() {
		 if (excelReader == null) excelReader = new ExcelReader();
		 return excelReader;
	 }

//	 public void iSortdata() {
//		 Objectmapper mapper = new ObjectMapper();
//		 Jsonbject jsonObj = JsonParser.parseString(Response.asPrettyString.getAsJsonObject);
//		 Jsonbject obj2 = (Jsonbject) jsonObj.get("abc");
//		 List<Map<String, String>> list = Response.jsonpath.getList("pqr");
//		 list.sort(comparator.comparing(a -> a.get("firstref")));
//		 JSONArray js = new JSONArray();
//		 js.add(list);
//		 obj2.addProperty("prrr", js.toString());
//		 String rest = "mynnamem";
//		 JsonNoe expectedresponse = mapper.readTree(rest);
//		 String final=jsonObj.toString().replaceAll("\\\\", "").replace("\"[", "").replace("\"]", "");
//		 JsonNode Finalresponse = mapper.readTree( final);
//		 assertEquals(Finalresponse, expectedresponse);
//	 }
}