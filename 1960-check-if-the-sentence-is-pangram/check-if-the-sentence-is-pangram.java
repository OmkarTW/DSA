class Solution {
    public boolean checkIfPangram(String sentence) {
        HashSet<Character> set = new HashSet<>();

        for (char ch = 'a'; ch <= 'z'; ch++) {
            set.add(ch);
        }

        for (int i = 0; i < sentence.length(); i++) {
            if (set.contains(sentence.charAt(i))) {
                set.remove(sentence.charAt(i));
            }
            else {
                continue;
            }
        }

        if (set.isEmpty()) {
            return true;
        }
        return false;
    
    }
}