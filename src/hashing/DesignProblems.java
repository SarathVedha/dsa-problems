package hashing;

import java.util.*;

public class DesignProblems {

    // LeetCode: 380. Insert Delete GetRandom O(1)
    private final Map<Integer, Integer> map;

    private final List<Integer> list;

    private final Random random;

    public DesignProblems() {

        this.random = new Random();
        this.map = new HashMap<>();
        this.list = new ArrayList<>();
    }

    public static void main(String[] args) {

        DesignProblems designProblema = new DesignProblems();

        boolean insert = designProblema.insert(10);
        System.out.println("insert = " + insert);

        int random1 = designProblema.getRandom();
        System.out.println("random1 = " + random1);

        boolean remove = designProblema.remove(10);
        System.out.println("remove = " + remove);
    }

    public boolean insert(int val) {

        if (map.containsKey(val)) {

            return false;
        }

        map.put(val, list.size());
        list.add(val);

        return true;
    }

    public boolean remove(int val) {

        if (!map.containsKey(val)) {

            return false;
        }

        Integer index = map.get(val);
        if (index != (list.size() - 1)) {

            // swap to last
            Integer last = list.getLast();
            list.set(index, last);

            // update
            map.put(last, index);
        }

        map.remove(val);
        list.removeLast();

        return true;
    }

    public int getRandom() {

        return list.get(random.nextInt(list.size()));
    }
}
