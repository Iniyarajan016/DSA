class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder h = new StringBuilder(hamsters);
        int count = 0;
        if (h.length() == 1 &&h.charAt(0)=='H')
            return -1;
        if (h.length() == 1 &&h.charAt(0)=='.')
            return 0;  
        for (int i = 0; i < h.length(); i++) {
            if (i == 0 && h.charAt(i) == 'H') {
                if (h.charAt(i + 1) == '.') {
                    count++;
                    h.setCharAt(i + 1, 'B');
                } else {
                    return -1;
                }
            } else if (i == h.length() - 1 && h.charAt(i) == 'H') {
                if (h.charAt(i - 1) == '.') {
                    count++;
                    h.setCharAt(i - 1, 'B');
                } else if (h.charAt(i - 1) == 'B') {
                    continue;
                } else {
                    return -1;
                }
            } else if (h.charAt(i) == 'H') {
                if (h.charAt(i + 1) == 'B' || h.charAt(i - 1) == 'B') {
                    continue;
                } else if (h.charAt(i + 1) == '.') {
                    count++;
                    h.setCharAt(i + 1, 'B');
                } else if (h.charAt(i - 1) == '.') {
                    count++;
                    h.setCharAt(i - 1, 'B');
                } else {
                    return -1;
                }
            }
        }
        return count;

    }
}