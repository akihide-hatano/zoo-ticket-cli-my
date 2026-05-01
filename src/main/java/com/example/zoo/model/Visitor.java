package com.example.zoo.model;

public class Visitor {

    //来場者の年齢と週末フラグを保持するクラス
    private final int age;
    private final boolean weekend;

    //コンストラクタ
    public Visitor(int age,boolean weekend) {
        this.age = age;
        this.weekend = weekend;
    }

    //ゲッター
    public int getAge() {
        return age;
    }

    public boolean isWeekend() {
        return weekend;
    }
}