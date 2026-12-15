package test.core.test;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SecondSmallest {
/**
 * @param args
 */
public static void main(String[] args) {
	Scanner in = new Scanner(System.in);
	try{
		int a = in.nextInt();//in.nextLine();
		
		Integer data[] = new Integer[a];
		for(int i=0;i<a;i++){
			data[i] = in.nextInt();
		}
		
		int s1 = data[0];
		int s2 = data[1];
		int temp;
		if(s1>s2){
			temp = s1;
			s1=s2;
			s2=temp;
		}
	/*	for(int i=2;i<a-1;i++){
			if(s1>data[i]){
				s2=s1;
				s1 =data[i];
			}else if(s2>data[i]){
				s2 = data[i];
			}
			System.out.println("smallest nos : "+s1 +" "+s2);
		}*/
		int i = 2;
		if(data.length>2){
			do{
				if(s1>data[i]){
					s2=s1;
					s1 =data[i];
				}else if(s2>data[i]){
					s2 = data[i];
				}
				System.out.println("smallest nos : "+s1 +" "+s2);
				i++;
			}while(i<a);
		}
		System.out.println(" final smallest nos : "+s1 +" "+s2);	
		
	}catch(InputMismatchException e){
		e.printStackTrace();
		System.out.println("Not a valid input.Exiting.");
	}catch (Exception e) {
		System.out.println("Operation failed.Exiting.");
	}
	
}
}
