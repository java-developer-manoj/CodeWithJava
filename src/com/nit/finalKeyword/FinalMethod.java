package com.nit.finalKeyword;



/*
 * 
 * 
 * If we declare a method with final key word overriding is not possible
 */
class Language{
	
	public final void It()
	{
		System.out.println("Language");
	}
}
class Java extends Language{
	/*
	 * @Override
	 * public final void It()
	 * {
	 * System.out.println("Language");
	 * }
	 */


}
public class FinalMethod {

	public static void main(String[] args) {

	}

}
