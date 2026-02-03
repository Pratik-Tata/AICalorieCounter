package com.example.AiBackendDemo.domain;

public class PromptBuilder {
    private String intent;
    private String input;
    private String outPutFormat;

    public PromptBuilder(String intent, String input, String outPutFormat){
        this.intent = intent;
        this.input = input;
        this.outPutFormat = outPutFormat;
    }

    public void updateIntent(String intent){
        if (null == intent) throw new RuntimeException("intent can't be null");
        this.intent = intent;
    }

    public void setInput(String input){
        if (null == input) throw new RuntimeException("intent can't be null");
        this.input = input;
    }

    public void setOutPutFormat(String outPutFormat){
        if (null == outPutFormat) throw new RuntimeException("intent can't be null");
        this.outPutFormat = outPutFormat;
    }

    @Override
    public String toString() {
        return intent + input + outPutFormat;
    }
}
