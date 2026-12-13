class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb =new StringBuilder();
        for(int i=0;i<strs.size();i++)
        {
            sb.append(strs.get(i).length());
            sb.append("#");
            
            sb.append(strs.get(i));
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> lst = new ArrayList<>();
        int j=0;
        for(int i=0;i<str.length();i++)
        {

            while(str.charAt(j)!='#') {
                j++;
            }
            int val = Integer.parseInt(str.substring(i,j));
            lst.add(str.substring(j+1,val+j+1));
            i = val+j;
            j=i+1;
        }
        return lst;
    }
}
