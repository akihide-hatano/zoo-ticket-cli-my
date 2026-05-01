//正常値のバリエーションをテストするためのクラス　JUnit5を使用
package com.example.zoo.service;

import com.example.zoo.exception.InvalidTicketException;
import com.example.zoo.model.Visitor;
import org.junit.jupiter.api.Test;

//importで正常系と異常系を取る
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class TicketServiceTest {

    private final TicketService ticketService = new TicketService();

//正常系のテストにて1ケースずつ境界値に合わせてテストケースを作成
        // 0歳の来場者（無料）
        @Test
        void test0ageVisitorNotWeekend() {
        Visitor visitor1 = new Visitor(0, false);
        assertEquals(0, ticketService.calculateTicketFee(visitor1));
        }

        // 5歳の来場者（無料）
        @Test
        void test5ageVisitorNotWeekend() {
        Visitor visitor2 = new Visitor(5, false);
        assertEquals(0, ticketService.calculateTicketFee(visitor2));
        }

        // 10歳の来場者（500円）
        @Test
        void test10ageVisitorNotWeekend() {
        Visitor visitor3 = new Visitor(10, false);
        assertEquals(500, ticketService.calculateTicketFee(visitor3));
        }

        // 14歳の来場者（500円）
        @Test
        void test14ageVisitorNotWeekend() {
        Visitor visitor4 = new Visitor(14, false);
        assertEquals(500, ticketService.calculateTicketFee(visitor4));
        }

        // 15歳の来場者（800円）
        @Test
        void test15ageVisitorNotWeekend() {
        Visitor visitor5 = new Visitor(15, false);
        assertEquals(800, ticketService.calculateTicketFee(visitor5));
        }

        // 29歳の来場者（800円）
        @Test
        void test29ageVisitorNotWeekend() {
        Visitor visitor6 = new Visitor(29, false);
        assertEquals(800, ticketService.calculateTicketFee(visitor6));
        }

        // 30歳の来場者（1200円）
        @Test
        void test30ageVisitorNotWeekend() {
        Visitor visitor7 = new Visitor(30, false);
        assertEquals(1200, ticketService.calculateTicketFee(visitor7));
        }

        // 64歳の来場者（1200円）
        @Test
        void test64ageVisitorNotWeekend() {
        Visitor visitor8 = new Visitor(64, false);
        assertEquals(1200, ticketService.calculateTicketFee(visitor8));
        }

        // 65歳の来場者（400円）
        @Test
        void test65ageVisitorNotWeekend() {
        Visitor visitor9 = new Visitor(65, false);
        assertEquals(400, ticketService.calculateTicketFee(visitor9));
    }

        //週末の料金をテストするためのケース
        //0歳の来場者（400円）
        @Test
        void test0ageVisitorWeekend() {
        Visitor visitor10 = new Visitor(0, true);
        assertEquals(400, ticketService.calculateTicketFee(visitor10));
        }

        //14歳の来場者(900円)
        @Test
        void test14ageVisitorWeekend(){
        Visitor visitor11 = new Visitor(14, true);
        assertEquals(900, ticketService.calculateTicketFee(visitor11));
        }

        //15歳の来場者(1200円)
        @Test
        void test15ageVisitoWeekend(){
            Visitor visitor12 = new Visitor(15, true);
            assertEquals(1200, ticketService.calculateTicketFee(visitor12));
        }

        //65歳の来場者(800円)
        @Test
        void test65ageVisitoWeekend(){
            Visitor visitor = new Visitor(65, true);
            assertEquals(800, ticketService.calculateTicketFee(visitor));
        }

        @Test
        void test120ageVisitorWeekend(){
            Visitor visitor = new Visitor(120, true);
            assertEquals(800, ticketService.calculateTicketFee(visitor));
        }

        //-1歳の来場者（不正な年齢）
        @Test
        void testNegativeAgeVisitor() {
            Visitor visitor10 = new Visitor(-1, false);
            assertThrows(InvalidTicketException.class, () -> ticketService.calculateTicketFee(visitor10));
        }

        //nullのエラーとなる
        @Test
        void testNullVisitor(){
            assertThrows(InvalidTicketException.class,()-> ticketService.calculateTicketFee(null));
        }

        //121歳の時にエラーとなる
        @Test
        void test121ageVisitor(){
            Visitor visitor14 = new Visitor(121, false);
            assertThrows(InvalidTicketException.class,()->ticketService.calculateTicketFee(visitor14));
        }
}