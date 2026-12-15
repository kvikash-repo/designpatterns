package test.core.test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

 class ZeroToEnd {
public static void main(String[] args) {
	
	BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
	try {
		String size = reader.readLine();
		int n = Integer.parseInt(size);
		Integer[] arr = new Integer[n];
		if(n>50 && n<1){
			System.out.println("size lies between 1<=n<=50");
			System.exit(0);
		}
		for(int i=0;i<n;i++){
			arr[i]=Integer.parseInt(reader.readLine());
		}
		int s=n;
		for(int i=0;i<n;i++){
			if(arr[i]==0){
				int tempI = arr[i];
				for(int j=i;j<s-1;j++){
					arr[j] = arr[j+1];
				}
				arr[n-1] = tempI;
				n--;
			}
			
			System.out.println(Arrays.asList(arr));
			
			if(arr[i] == 0){
				i--;
			}
		}

		System.out.println("--- Final Array ---");
		System.out.println(Arrays.asList(arr));
		
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
