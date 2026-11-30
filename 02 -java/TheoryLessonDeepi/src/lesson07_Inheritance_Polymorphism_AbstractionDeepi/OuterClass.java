package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class OuterClass {
	int x = 10;

	// Pattern 1 - Java Inner Classes (Standard): requires an OuterClass object first
	class InnerClass {
		int y = 5;

		// Pattern 4 - Access Outer Class From Inner Class: inner class can read outer variable x directly
		public int myInnerMethod() {
			return x;
		}
	}

	// Pattern 2 - Private Inner Class: hides InnerClass from outside classes like MainInner
	/*
	private class InnerClass {
		int y = 5;
	}
	*/

	// Pattern 3 - Static Inner Class: can be created WITHOUT an OuterClass object,
	//             but cannot access OuterClass's non-static variable x
	/*
	static class InnerClass {
		int y = 5;
	}
	*/
}
