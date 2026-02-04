package com.examples.mainclasses;

import java.util.ArrayList;

public class ArraysArrayList {

	public static void main(String[] args) {
		int[] array= {2,7,9};
		System.out.println(array.length+"    "+array[0]);
		System.out.println();
        
		ArrayList<Integer> al=new ArrayList<>();
		al.add(1);
		al.add(9);
		al.add(11);
		al.remove(0);
		al.set(1, 17);
		System.out.println(al.size());
	}

}
