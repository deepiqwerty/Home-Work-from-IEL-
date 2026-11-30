package lesson07_Inheritance_Polymorphism_AbstractionDeepi;

public class MainInner {

	public static void main(String[] args) {
		// Pattern 1 - Java Inner Classes: create outer object FIRST, then inner object using myOuter.new
		OuterClass myOuter = new OuterClass();
		OuterClass.InnerClass myInner = myOuter.new InnerClass();
		System.out.println(myInner.y + myOuter.x); // Outputs 15 (5 + 10)

		// Pattern 2 - Private Inner Class: if InnerClass is marked private,
		// `myOuter.new InnerClass()` causes a compile error ("OuterClass.InnerClass has private access").

		// Pattern 3 - Static Inner Class: if InnerClass is static, no myOuter object is needed:
		// OuterClass.InnerClass myStaticInner = new OuterClass.InnerClass();
		// System.out.println(myStaticInner.y); // Outputs 5

		// Pattern 4 - Access Outer Class From Inner Class: calls method inside InnerClass that reads OuterClass's x
		System.out.println(myInner.myInnerMethod()); // Outputs 10
	}
}
