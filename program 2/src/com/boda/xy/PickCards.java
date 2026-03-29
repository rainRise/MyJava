package com.boda.xy;

public class PickCards {
    public static void main(String[] args) {
        int card = (int) (Math.random()*52);
        String shape="", count="";
        shape = switch (card / 13)
        {
            case 0 -> "黑桃";
            case 1 -> "红桃";
            case 2 -> "方块";
            case 3 -> "梅花";
            default -> "";
        };
        count = switch (card % 13)
        {
            case 0 -> "A";
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            default -> "" + (card % 13 + 1);
        };
        System.out.println("你抽取的牌是：" + shape + count);
    }
}
