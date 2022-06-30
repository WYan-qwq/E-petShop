package com.example.petshop.utils;

public class StringToResult {
    private String statusCode = null;
    private String message = null;
    private String data = null;
    private Boolean success = true;
    private int index_statusCode;
    private int index_message;
    private int index_data;
    private int index_sucess;

    public StringToResult(){

    }
    public Result toResult(String string){
        Result result = new Result();
        index_statusCode = string.indexOf("statusCode");
        index_message = string.indexOf("message");
        index_data = string.indexOf("data");
        index_sucess = string.indexOf("success");

        statusCode = string.substring(index_statusCode + "statusCode".length() + 3, index_message - 3);
        message = string.substring(index_message + "message".length() + 3, index_data - 3);
        data = string.substring(index_data + "data".length() + 2, index_sucess - 2);
        if (string.charAt(string.length() - 3) == 'u') success = true;
        else success = false;

        result.setStatusCode(statusCode);
        result.setMessage(message);
        result.setData(data);
        result.setSuccess(success);

        return result;
    }
}
