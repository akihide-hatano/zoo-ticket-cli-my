package com.example.zoo.service;

import com.example.zoo.model.Visitor;
import com.example.zoo.exception.InvalidTicketException;

public class TicketService {

    //フィールドでmodelから持ってくる
    // 来場者の情報をもとに料金を計算する
    public int calculateTicketFee(Visitor visitor) {
        if (visitor == null) {
            throw new InvalidTicketException("来場者情報がありません");
        }

        //フィールドにて定義
        int age = visitor.getAge();
        int fee = 0;

        if( age < 0){
            throw new InvalidTicketException("0以上の整数を入れてください");
        }

        if( age > 120 ){
            throw new InvalidTicketException("実際の年齢を入れてください。");
        }

        if( age < 10 ){
            fee = 0;
        }else if(age < 15){
            fee = 500;
        }else if(age < 30){
            fee = 800;
        }else if(age < 65){
            fee = 1200;
        }else{
            fee = 400;
        }

        //週末料金
        if(visitor.isWeekend()){
            fee +=400;
        }
        return fee;
    }
}