public class Solution {

    public String encode(List<String> strs) {
        if (strs.isEmpty()) return "";
        StringBuilder res = new StringBuilder();
        List<Integer> sizes = new ArrayList<>();
        for (String str : strs) {
            res.append(str.length()).append("#").append(str);
        }
        
        return res.toString();
       
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i=0;

        while(i< str.length())
        {
        int j = i;
        // Find the '#' delimiter to support both single and multi-digit lengths
        while (str.charAt(j) != '#') {
            j++;
        }
    
        int length = Integer.parseInt(str.substring(i, j));
        int start = j + 1;
        int end = start + length;
    
        res.add(str.substring(start, end));
    
        // Move i directly to the start of the next length prefix
        i = end; 
        
        }
        
        return res;
    }
}