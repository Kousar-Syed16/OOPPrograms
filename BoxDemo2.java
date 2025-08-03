package com.codegnan.oopprograms;

public class BoxDemo2 {

	public static void main(String[] args) {
		
		//create mybox1 object
		Box mybox1 = new Box();
//		mybox1.height=5.0;
//		mybox1.width=3.0;
//		mybox1.depth=2.0;
//		mybox1.volume();
		mybox1.setDim(10, 20, 30);
		System.out.println("Box1 volume "+mybox1.volume());
		
		Box mybox2 = new Box();
//		mybox2.height=10.0;
//		mybox2.width=5.0;
//		mybox2.depth=2.0;
//		mybox2.volume();
		mybox2.setDim(1,2,3);
		System.out.println("Box2 volume "+mybox2.volume());
	}

}
