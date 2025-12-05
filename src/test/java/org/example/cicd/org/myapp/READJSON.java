package org.example.cicd.org.myapp;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class READJSON {

    public static void main(String[] args) {
        JSONParser jsonparser = new JSONParser();

        try {
            FileReader reader = new FileReader("C:\\Users\\lenovo\\eclipse-workspace\\org.myapp\\JSON\\student.json");
            Object obj = jsonparser.parse(reader);
            JSONObject studentobj = (JSONObject) obj;

            String fname = (String) studentobj.get("firstname");
            String lname = (String) studentobj.get("lastname");

            System.out.println("First Name: " + fname);
            System.out.println("Last Name: " + lname);

        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
