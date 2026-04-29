package com.nit.exceptionhandling;

import java.io.FileNotFoundException;


public class ExceptionHandlingRulesTheory {


    //Checked Exception in Normal classes

    /**
     *
     * if calle method throwing checked exception ,then caller method is mandatory to throw same exception or parent exception or need to provide try catch
     */

    /**
     *
     * if calle method is not throwing checked exception ,then caller can throw checked exception
     */



    //Checked Exception in Parent and Child classes

    /**
     * If the super class override method doesn't throwing checked exception and then the
     * overridden method of sub class will never allow to throw checked exception
     */


    /**
     * If the super class override method  throwing checked exception and then the
     * overridden method of sub class will  allow to  throw same Exception or Child Exception or Unchecked exception,if not throw also no problem.
     * it won't allow for parent
     */



    //Un-Checked Exception in Normal classes

    /**
     *
     * if calle method throwing unchecked exception ,then calle may throw same exception or parent exception or checked exception or sibling also it can ,if not handle also no problem
     */

    //UnChecked Exception in Parent and Child classes

    /**
     * If the super class override method doesn't throw unchecked exception and then the
     * overridden method of subclass will allow to throw unchecked exception
     */


    /**
     * If the super class override method  throwing unchecked exception and then the
     * overridden method of subclass will allow to throw same exception and siblings and child ,but it doesn't allow for checked and parent exception
     *
     */

public void m1()throws FileNotFoundException
{

}




    public static void main(String[] args) {



    }

}
