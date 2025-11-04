package com.mycompany.nhom09.lop01;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dangd
 */
public class JUnit {
    private String id;
    private String name;
    // constructors
    public JUnit(String id, String name){
        this.id = id;
        this.name = name;
    }
    // getters and setters
    public String getId(){
        return id;
    }
    public String getId(String newid){
        newid = id;
        return newid;
    }
    public String getName(){
        return name;
    }
    public String getName(String newname){
        newname = name;
        return newname;
    }
    
}
