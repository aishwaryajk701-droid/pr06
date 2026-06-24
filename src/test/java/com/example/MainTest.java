package com.example;

import org.junit.Test;
import org.junit.Assert;

public class MainTest {

    @Test
    public void testMain()
    {
        Main m = new Main();
        int result = m.add(5,5);
        Assert.assertEquals(10,result);
        System.out.println("Successfull!");
    }
}
