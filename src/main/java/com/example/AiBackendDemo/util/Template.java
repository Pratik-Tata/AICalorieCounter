package com.example.AiBackendDemo.util;

public class Template {

    private Template(){}

    public static final String RESPONSE_TEMPLATE = """
            please respond in following template:
            {
              "items": [
                {
                  "item1(generic item name)": "(Integer)calorie1",
                  "detail1": "(String)value"
                },
                {
                  "item2(generic item name)": "(Integer)calorie2",
                  "detail1": "(String)value"
                }
              ]
            }
            
            for example: if I say, triple smash burger,
            item = burger
            detail = triple smash burger
            this is for a backend service
            if something seems wrong with what I ate, respond with an error
            """;
}
