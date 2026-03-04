package hashing;

import java.util.*;
import java.util.stream.Collectors;

public class HashingProblems {

    // hashing means Map and set uses hashing internally

    // LeetCode: 349. Intersection of Two Arrays
    public static int[] intersection(int[] nums1, int[] nums2) {

        Set<Integer> hashSet = new HashSet<>(); // for lookup
        Set<Integer> set = new HashSet<>(); // for distinct value

        for (int i : nums1) {

            hashSet.add(i);
        }

        for (int j : nums2) {

            if (hashSet.contains(j)) {

                set.add(j);
            }
        }

        int[] result = new int[set.size()];
        int count = 0;
        for (Integer i : set) {

            result[count] = i;
            count++;
        }

        return result;
    }

    public static int[] intersectionStream(int[] nums1, int[] nums2) {

        Set<Integer> nums1Set = Arrays.stream(nums1).boxed().collect(Collectors.toSet());

        return Arrays.stream(nums2).distinct().filter(nums1Set::contains).toArray();
    }

    // LeetCode: 136. Single Number
    public static int singleNumberOptimized(int[] nums) {

        // single unique number only
        int result = 0;
        for (int num : nums) {

            // XOR operator
            result = result ^ num;
//            result ^= num;
        }

        return result;
    }

    public static int singleNumber(int[] nums) {

        // get non duplicate values
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {

            map.compute(num, (key, value) -> value != null ? ++value : 1);
        }

        int result = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {

                result = (result * 10) + entry.getKey();
            }
        }

        return result;
    }

    // LeetCode: 383. Ransom Note
    public static boolean canConstruct(String ransomNote, String magazine) {

        int[] hash = new int[26];

        for (char c : magazine.toCharArray()) hash[c - 'a']++;

        for (char c : ransomNote.toCharArray()) {

            if (hash[c - 'a'] <= 0) {

                return false;
            }

            hash[c - 'a']--;
        }

        return true;
    }

    public static boolean canConstruct128AsciiHash(String ransomNote, String magazine) {

        int[] hash = new int[128];

        for (char c : magazine.toCharArray()) hash[c]++;

        for (char c : ransomNote.toCharArray()) {

            if (hash[c] <= 0) {

                return false;
            }

            hash[c]--;
        }

        return true;
    }

    public static boolean canConstructMap(String ransomNote, String magazine) {

        Map<Character, Integer> map = new HashMap<>();

        for (char c : magazine.toCharArray()) {

            map.compute(c, (key, value) -> value != null ? ++value : 1);
        }

        for (char c : ransomNote.toCharArray()) {

            if (map.getOrDefault(c, 0) <= 0) {

                return false;
            } else {

                map.computeIfPresent(c, (key, value) -> --value);
            }
        }

        return true;
    }

    // LeetCode: 128. Longest Consecutive Sequence
    public static int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {

            set.add(num);
        }

        int longest = 0;
        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = 0;
                int currentNum = num;
                while (set.contains(currentNum)) {

                    currentNum++;
                    current++;
                }
                longest = Math.max(longest, current);
            }
        }

        return longest;
    }

    // LeetCode: 496. Next Greater Element I
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums2.length - 1; i++) {

            map.put(nums2[i], -1);
            for (int j = i + 1; j < nums2.length; j++) {

                if (nums2[i] < nums2[j]) {

                    map.put(nums2[i], nums2[j]);
                    break;
                }
            }
        }

        // edge case last value
        map.put(nums2[nums2.length - 1], -1);

        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {

            res[i] = map.getOrDefault(nums1[i], -1);
        }

        return res;
    }

    // LeetCode: 242. Valid Anagram
    public static boolean isAnagram(String s, String t) {

        int[] counts = new int[26];

        for (char c : s.toCharArray()) {

            counts[(c - 'a')]++;
        }

        for (char c : t.toCharArray()) {

            counts[(c - 'a')]--;
        }

        for (int count : counts) {

            if (count != 0) {

                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] intersection = intersection(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4});
        System.out.println("intersection = " + Arrays.toString(intersection));

        int[] intersectionStream = intersectionStream(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4});
        System.out.println("intersectionStream = " + Arrays.toString(intersectionStream));

        int singleNumber = singleNumber(new int[]{4, 1, 2, 1, 2, 5});
        System.out.println("singleNumber = " + singleNumber);

        int singleNumberOptimized = singleNumberOptimized(new int[]{4, 1, 2, 1, 2, 3, 3});
        System.out.println("singleNumberOptimized = " + singleNumberOptimized);

        boolean canConstruct = canConstruct("aab", "aab");
        System.out.println("canConstruct = " + canConstruct);

        boolean canConstruct128AsciiHash = canConstruct128AsciiHash("aab", "aab");
        System.out.println("canConstruct128AsciiHash = " + canConstruct128AsciiHash);

        boolean canConstructMap = canConstructMap("aab", "aab");
        System.out.println("canConstructMap = " + canConstructMap);

        int longestConsecutive = longestConsecutive(new int[]{100, 4, 200, 1, 3, 2});
        System.out.println("longestConsecutive = " + longestConsecutive);

        int[] nextGreaterElement = nextGreaterElement(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2});
        System.out.println("nextGreaterElement = " + Arrays.toString(nextGreaterElement));

        boolean anagram = isAnagram("anagram", "nagaram");
        System.out.println("anagram = " + anagram);
    }
}

