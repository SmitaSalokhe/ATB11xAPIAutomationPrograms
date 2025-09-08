package ex_02_RA_Concepts;

import java.sql.SQLOutput;

public class APITesting_Lab03_NP
{
    // NoDesignPattern

    public void step1()
    {
        System.out.println("Step 1");
    }

    public void step2()
    {
        System.out.println("Step 2");
    }

    public void step3(String name)
    {
        System.out.println("Step 3");
        System.out.println(name);
    }


    public static void main(String[] args) {
        System.out.println();

        APITesting_Lab03_NP np= new APITesting_Lab03_NP();
        np.step1();
        np.step2();
        np.step3("Smita");

    }
}
