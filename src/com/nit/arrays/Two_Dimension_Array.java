package com.nit.arrays;

import java.util.Arrays;

        public class Two_Dimension_Array {
            public static void main(String[] args) {

                int two_dim_arr[][]=new int[3][4];//first array for how many inner arrays and  second array for how man elements for each inner array

                int k=1;
                for(int i=0;i< two_dim_arr.length;i++)
                {

                    for(int j=0;j< two_dim_arr[i].length;j++)
                    {
                        two_dim_arr[i][j]=k;
                    }
                    k++;
                }

                System.out.println(Arrays.deepToString(two_dim_arr));

                for(int ab[]:two_dim_arr)
                {
                    for(int bc:ab)
                    {
                        System.out.print(bc+" ");
                    }
                    System.out.println();
                }
            }

}
