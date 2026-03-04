package design;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimeMap {

    // LeetCode: 981. Time Based Key-Value Store
    static class Pair {

        String value;
        int timestamp;

        public Pair(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    private final Map<String, List<Pair>> map;

    public TimeMap() {

        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {

        map.compute(key, (s, pairs) -> {

            if (pairs == null) {

                pairs = new ArrayList<>();
                pairs.add(new Pair(value, timestamp));
            } else {

                pairs.add(new Pair(value, timestamp));
            }

            return pairs;
        });
    }

    public String get(String key, int timestamp) {

        return !map.containsKey(key) ? "" : findExactOrBeforeTimeStamp(map.get(key), timestamp);
    }

    private String findExactOrBeforeTimeStamp(List<Pair> pairs, int timestamp) {

        // Using Binary Search

        String result = "";
        int start = 0, end = pairs.size() - 1;
        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (pairs.get(mid).timestamp <= timestamp) {

                result = pairs.get(mid).value;
                start = mid + 1;
            } else {

                end = mid - 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        TimeMap timeMap = new TimeMap();
        timeMap.set("foo", "bar", 1);  // store the key "foo" and value "bar" along with timestamp = 1.
        String get = timeMap.get("foo", 1);// return "bar"
        System.out.println("get = " + get);
        String get1 = timeMap.get("foo", 3);// return "bar", since there is no value corresponding to foo at timestamp 3 and timestamp 2, then the only value is at timestamp 1 is "bar".
        System.out.println("get1 = " + get1);
        timeMap.set("foo", "bar2", 4); // store the key "foo" and value "bar2" along with timestamp = 4.
        String get3 = timeMap.get("foo", 4);// return "bar2"
        System.out.println("get3 = " + get3);
        String get4 = timeMap.get("foo", 5);// return "bar2"
        System.out.println("get4 = " + get4);

    }
}
