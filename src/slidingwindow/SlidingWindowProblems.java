package slidingwindow;

import java.util.*;

public class SlidingWindowProblems {

    // LeetCode: 53. Maximum Subarray
    public static int maxSubArray(int[] nums) {

        int maxSum = nums[0];
        int currentSum = 0;

        for (int num : nums) {

            // Omitting negative sum subarray
            if (currentSum < 0) {

                currentSum = 0;
            }

            currentSum += num;
            maxSum = Math.max(currentSum, maxSum);
        }

        return maxSum;
    }

    // LeetCode: 3. Longest Substring Without Repeating Characters
    public static int lengthOfLongestSubstring(String s) {

        int start = 0, end = 0, max = 0;
        Set<Character> set = new HashSet<>();

        while (end < s.length()) {

            if (!set.contains(s.charAt(end))) {

                // adding
                set.add(s.charAt(end));
                max = Math.max(max, set.size());
                end++;
            } else {

                // remove start
                set.remove(s.charAt(start));
                start++;
            }
        }

        return max;
    }

    // LeetCode: 424. Longest Repeating Character Replacement
    public static int characterReplacement(String s, int k) {

        int left = 0, maxWindowLen = 0, maxFreqLen = 0;
        Map<Character, Integer> freq = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {

            int currentFreqLen = freq.compute(s.charAt(right), (key, value) -> value != null ? ++value : 1);
            maxFreqLen = Math.max(currentFreqLen, maxFreqLen);

            int currentWindowLen = (right - left) + 1;

            int charToUpdate = (currentWindowLen - maxFreqLen);
            if (charToUpdate > k) {

                freq.compute(s.charAt(left), (key, value) -> value != null ? --value : 0);
                left++;
            }

            currentWindowLen = (right - left) + 1;
            maxWindowLen = Math.max(currentWindowLen, maxWindowLen);
        }

        return maxWindowLen;
    }

    public static int characterReplacementOptimized(String s, int k) {

        int left = 0, maxWindowLen = 0, maxFreqLen = 0;
        int[] freq = new int[26];

        for (int right = 0; right < s.length(); right++) {

            int currentFreqLen = ++freq[s.charAt(right) - 'A'];
            maxFreqLen = Math.max(currentFreqLen, maxFreqLen);

            int currentWindowLen = (right - left) + 1;

            int charToUpdate = (currentWindowLen - maxFreqLen);
            if (charToUpdate > k) {

                freq[s.charAt(left) - 'A']--;
                left++;
            }

            currentWindowLen = (right - left) + 1;
            maxWindowLen = Math.max(currentWindowLen, maxWindowLen);
        }

        return maxWindowLen;
    }

    // LeetCode: 76. Minimum Window Substring
    public static String minWindow(String s, String t) {

        int[] freq = new int[128];
        int[] windowFreq = new int[128];

        for (char c : t.toCharArray()) {

            freq[c]++;
        }

        int left = 0, minLen = Integer.MAX_VALUE, start = 0;
        for (int right = 0; right < s.length(); right++) {

            windowFreq[s.charAt(right)]++;

            // try to shrink the window as long as it contains all chars
            while (containsAll(freq, windowFreq)) {

                int currentWindowLen = (right - left) + 1;
                if (currentWindowLen < minLen) {

                    minLen = currentWindowLen;
                    start = left;
                }

                windowFreq[s.charAt(left)]--;
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, (start + minLen));
    }

    private static boolean containsAll(int[] freq, int[] windowFreq) {

        for (int i = 0; i < 128; i++) {

            if (windowFreq[i] < freq[i]) return false;
        }

        return true;
    }

    // LeetCode: 438. Find All Anagrams in a String
    public static List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();
        if (s == null || s.length() < p.length()) {

            return ans;
        }
        int[] sHash = new int[26];
        int[] pHash = new int[26];

        // window is p - length
        int window = p.length();

        int left = 0, right = 0;

        while (right < window) {

            sHash[s.charAt(right) - 'a']++;
            pHash[p.charAt(right) - 'a']++;
            right++;
        }

        right--;
        while (right < s.length()) {

            if (Arrays.equals(sHash, pHash)) {

                ans.add(left);
            }

            right++;
            if (right != s.length()) {

                sHash[s.charAt(right) - 'a']++;
            }
            sHash[s.charAt(left) - 'a']--;
            left++;

        }

        return ans;
    }

    public static void main(String[] args) {

        int maxSubArray = maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4});
        System.out.println("maxSubArray = " + maxSubArray);

        int lengthOfLongestSubstring = lengthOfLongestSubstring("pwwkew");
        System.out.println("lengthOfLongestSubstring = " + lengthOfLongestSubstring);

        int characterReplacement = characterReplacementOptimized("AABABBA", 1);
        System.out.println("characterReplacement = " + characterReplacement);

        String minWindow = minWindow("ADOBECODEBANC", "ABC");
        System.out.println("minWindow = " + minWindow);

        List<Integer> anagrams = findAnagrams("cbaebabacd", "abc");
        System.out.println("anagrams = " + anagrams);
    }
}
