package test.core.sample;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class Test {
public static void main(String[] args) {
	
	Double d = 2E-4;
	
	//#1
	BigDecimal bd = new BigDecimal(d);
	System.out.println(d);
	
	//#2
	DecimalFormat df = new DecimalFormat("#");
    df.setMaximumFractionDigits(8);
    
    System.out.println(df.format(d));
    
    //#3
    System.out.println(String.format("%.12f", d));
}
}
