package com.dsbigdata.chapter05;

import java.util.Objects;

public class Goods implements Comparable{
    private String bookname;
    private double price;

    public Goods(String bookname, double price) {
        this.bookname = bookname;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Goods{" +
                "bookname='" + bookname + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Goods goods = (Goods) o;
        return Double.compare(price, goods.price) == 0 && Objects.equals(bookname, goods.bookname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookname, price);
    }

    @Override
    public int compareTo(Object o) {
        //判断o是不是Goods类的一个实例
        if (o instanceof Goods){
            Goods other = (Goods) o;
            if (this.price > ((Goods) o).price){
                return 1;
            }else if (this.price < ((Goods) o).price){
                return -1;
            }else {
                return 0;
            }
        }
        throw new RuntimeException("不能比较非商品对象！");
    }
}
