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
        int i = 0;
        
        while (i < str.length()) {

           int length = Integer.parseInt(String.valueOf(str.charAt(i)));
           res.add(str.substring(i+2,i+length+2));
           i+=length+2;
        }
        
        return res;
    }
}