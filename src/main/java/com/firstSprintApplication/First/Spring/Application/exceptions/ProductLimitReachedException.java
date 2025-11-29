package com.firstSprintApplication.First.Spring.Application.exceptions;

public class ProductLimitReachedException extends  Exception{
    public ProductLimitReachedException(String s)
    {
        super(s);
    }
}
