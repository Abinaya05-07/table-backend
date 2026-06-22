package com.example.table;

import org.springframework.stereotype.Service;
@Service
public class TableService {
    public String printTable(int a) {

        String result=" ";
        for (int i = 1; i <= 10; i++) {
            result += "\n"+i+" * " +a+" = "+(i*a) ;

        }
        return result;
    }
}