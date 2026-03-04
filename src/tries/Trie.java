package tries;

import java.util.List;

public class Trie {

    // LeetCode: 208. Implement Trie (Prefix Tree)
    private final Node root;

    public Trie() {

        root = new Node();
    }

    public void insert(String word) {

        Node cur = root;
        for (int i = 0; i < word.length(); i++) {

            if (!cur.containsChar(word.charAt(i))) {

                cur.put(word.charAt(i));
            }

            cur = cur.get(word.charAt(i));
        }
        cur.setEnd();
    }

    public boolean search(String word) {

        Node cur = root;

        for (int i = 0; i < word.length(); i++) {

            if (!cur.containsChar(word.charAt(i))) {

                return false;
            }

            cur = cur.get(word.charAt(i));
        }

        return cur.isEnd();
    }

    public boolean startsWith(String prefix) {

        Node cur = root;

        for (int i = 0; i < prefix.length(); i++) {

            if (!cur.containsChar(prefix.charAt(i))) {

                return false;
            }

            cur = cur.get(prefix.charAt(i));
        }

        return true;
    }

    // LeetCode: 139. Word Break
    public static boolean wordBreak(String s, List<String> wordDict) {

        Trie trie = new Trie();
        wordDict.forEach(trie::insert);
        Boolean[] dp = new Boolean[s.length()];
        return dfs(0, s, trie, dp);
    }

    private static boolean dfs(int start, String s, Trie trie, Boolean[] dp) {

        if (start == s.length()) return true;
        if (dp[start] != null) return dp[start];

        Node node = trie.root;
        for (int end = start; end < s.length(); end++) {

            char charAt = s.charAt(end);
            if (!node.containsChar(charAt)) break;
            node = node.get(charAt);
            if (node.isEnd() && dfs(end + 1, s, trie, dp)) {

                return dp[start] = true;
            }
        }

        return dp[start] = false;
    }

    // LeetCode: 211. Design Add and Search Words Data Structure
    public boolean searchWordDic(String word) {

        return dfs(0, word, root);
    }

    private boolean dfs(int index, String word, Node node) {

        if (index == word.length()) {return node.isEnd();}
        char charAt = word.charAt(index);

        if (charAt == '.') {

            for (int i = 0; i < 26; i++) {
                if (node.links[i] != null && dfs(index + 1, word, node.links[i])) {

                    return true;
                }
            }

            return false;
        } else {

            if (!node.containsChar(charAt)) {

                return false;
            }
            node = node.get(charAt);
            return dfs(index + 1, word, node);
        }

    }

    public static void main(String[] args) {

        Trie trie = new Trie();
        trie.insert("apple");

        boolean search = trie.search("apple");
        System.out.println("search = " + search);

        boolean startsWith = trie.startsWith("app");
        System.out.println("startsWith = " + startsWith);

        boolean wordBreak = wordBreak("leetcode", List.of("leet", "code"));
        System.out.println("wordBreak = " + wordBreak);

        Trie wordDic =  new Trie();
        wordDic.insert("bad");
        wordDic.insert("dad");
        wordDic.insert("mad");

        System.out.println("wordDic.searchWordDic(\"bad\") = " + wordDic.searchWordDic("bad"));
        System.out.println("wordDic.searchWordDic(\".ad\") = " + wordDic.searchWordDic(".ad"));
    }

    static class Node {

        Node[] links = new Node[26]; // 26 lowercase alpha array

        boolean flag = false; // flag to identify the word ending

        public boolean containsChar(char c) {

            return links[c - 'a'] != null;
        }

        public void put(char c) {

            links[c - 'a'] = new Node();
        }

        public Node get(char c) {

            return links[c - 'a'];
        }

        public void setEnd() {

            flag = true;
        }

        public boolean isEnd() {

            return flag;
        }
    }
}
