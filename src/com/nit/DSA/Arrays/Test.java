package com.nit.DSA.Arrays;


class InterviewBit{
    int fun (int n)
    {
        int result=Integer.MAX_VALUE;
        if(result==0)
        {
            return result;
        }
        result = fun (n - 1);

        return result;
    }
}

public class Test {

    Test()
    {

    }
    public static void main(String[] args)  {

        InterviewBit ib = new InterviewBit() ;
        System.out.print(ib.fun(12));
    }


}