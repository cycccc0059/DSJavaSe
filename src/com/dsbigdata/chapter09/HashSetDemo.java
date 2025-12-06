package com.dsbigdata.chapter09;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<TennisPlayers> tennisPlayersHashSet = new HashSet<>();
        TennisPlayers coco = new TennisPlayers("coco",2,Gender.FEMALE);
        tennisPlayersHashSet.add(coco);
        tennisPlayersHashSet.add(new TennisPlayers("elena",27,Gender.FEMALE));
        tennisPlayersHashSet.add(new TennisPlayers("nadal",38,Gender.MALE));
        System.out.println(tennisPlayersHashSet.size());
        tennisPlayersHashSet.add(new TennisPlayers("coco",2,Gender.FEMALE));
        System.out.println(tennisPlayersHashSet.size());
//        tennisPlayersHashSet.add(null);
//        System.out.println(tennisPlayersHashSet.size());
        tennisPlayersHashSet.remove(coco);
        System.out.println(tennisPlayersHashSet.size());
        Iterator<TennisPlayers> zhiZhen = tennisPlayersHashSet.iterator();
        while (zhiZhen.hasNext()) {
            TennisPlayers player = zhiZhen.next();
            System.out.println(player);
        }



    }

}
