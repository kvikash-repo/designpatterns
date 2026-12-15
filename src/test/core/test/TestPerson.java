package test.core.test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

public class TestPerson {
	public static void main(String[] args) {
		/*List name  = new ArrayList<>();
		name.add("Livera");
		name.add("Sanka");
		name.add(("Sharma");
		Collections.sort(name,String.CASE_INSENSITIVE_ORDER.reversed());*/
		try {
			String add = null;
			add = "https://cdn-api.co-vin.in/api/v2/admin/location/states"; //{"state_id":15,"state_name":"Jharkhand"}
			add = "https://cdn-api.co-vin.in/api/v2/appointment/sessions/public/findByPin?pincode=825314&date=24-06-2021";
			//add = "https://cdn-api.co-vin.in/api/v2/registration/certificate/public/download?beneficiary_reference_id=34891674027010";
			//add = "http://dummy.restapiexample.com/api/v1/employee/1";
			URL url = new URL(add);
			HttpURLConnection con = (HttpURLConnection) url.openConnection();
			con.setRequestMethod("GET");
			//con.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.106 Safari/537.36");
			
			//Not considering authorization as this is being called from the internal entity.
			con.setDoOutput(true);
			con.connect();
			BufferedReader in = new BufferedReader(
					  new InputStreamReader(con.getInputStream()));
					String inputLine;
					StringBuffer content = new StringBuffer();
					while ((inputLine = in.readLine()) != null) {
					    content.append(inputLine);
					}
					System.out.println(content);
					in.close();
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ProtocolException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
