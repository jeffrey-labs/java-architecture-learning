package com.easy.javaarchitecturelearning.interview;

import lombok.Data;
import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class try_catch_finally {
    public static void main(String[] args) {


        int i =0;
        ObjectMapper objectMapper  = new ObjectMapper();
//        try(BufferedReader bufferedReader = new FileReader("test.txt")){
////            BufferedReader bufferedReader = new BufferedReader("");
//        }catch (InterruptedException ex){
//
//        } catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
//        }  finally {
//
//        }


    }
}

@Data
class TestCase{

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public int getTraceId() {
        return traceId;
    }

    public void setTraceId(int traceId) {
        this.traceId = traceId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "TestCase{" +
                "msg='" + msg + '\'' +
                ", traceId=" + traceId +
                ", type='" + type + '\'' +
                '}';
    }

    String msg;
    int traceId;
    String type;
}
