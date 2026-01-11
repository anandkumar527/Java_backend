package org.example;

public class KSeries implements Engine{

	KSeries(){
		System.out.println ("KSeries con........");
	}
	public int start(){
		System.out.println ("Start KSeries Engine............");
		return 1;
	}
}
