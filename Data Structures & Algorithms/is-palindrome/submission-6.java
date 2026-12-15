class Solution {
    public boolean isPalindrome(String s) {
        String str = s.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if ((str.charAt(i) >= 'a' && str.charAt(i) <= 'z') || (str.charAt(i) >= '0' && str.charAt(i) <= '9')) {
                sb.append(str.charAt(i));
            }
        }
        int l =0, r= sb.length()-1;
        while(l<=r)
        {
            if(sb.charAt(l) != sb.charAt(r))
            {
                return false;
            }
            l++;r--;
        }
        return true;
        


















    }
}

/*
       int l = 0, r= s.length()-1;
       while(l<r)
       {
        while(l<r && !Character.isLetterOrDigit(s.charAt(l)))
        {
            l++;
        }
        while(l<r && !Character.isLetterOrDigit(s.charAt(r)))
        {
            r--;
        }
        if(Character.toLowerCase(s.charAt(l))!=Character.toLowerCase(s.charAt(r)))
        {
            return false;
        }
        l++;r--;

       }
        return true;
    }
    
}
*/
