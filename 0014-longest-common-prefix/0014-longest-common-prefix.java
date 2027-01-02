class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans="";
        for(int i=1;i<strs[0].length();i++){
            String prefix=strs[0].substring(0,i);
            for(int j=1;j<strs.length;j++){
                if(!strs[j].startsWith(prefix)){
                    return ans;
                }
            }    
            ans=prefix;
        }

        for(int i=0;i<strs[0].length();i++){
            char ch=strs[0].charAt(i);
            for(int j=1;j<strs.length;j++){
                if(i>=strs[j].length() || strs[j].charAt(i)!=ch) return strs[0].substring(0,i);
            }
        }
        // Arrays.sort(strs);
        // String s1=strs[0];
        // String s2=strs[strs.length-1];
        
        // int idx=0;
        // while(idx<s1.length() && idx<s2.length()){
        //     if(s1.charAt(idx)==s2.charAt(idx)){
        //         idx++;
        //     }
        //     else{
        //         break;
        //     }
        // }
        // return s1.substring(0,idx);
        return strs[0];
    }
}