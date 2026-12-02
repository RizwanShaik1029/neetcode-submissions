class TimeMap {
    class Pair{
        String value;
        int timeStamp;
        public Pair(String value,int timeStamp){
            this.value=value;
            this.timeStamp = timeStamp;
        }
    }
    
    HashMap<String,ArrayList<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new Pair(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))
        {
            return "";
        }
        ArrayList<Pair> list = map.get(key);
        int l=0,r=list.size()-1;
        String res = "";

        while(l<=r)
        {
            int mid = (l+r)/2;
            
            if(list.get(mid).timeStamp <= timestamp)
            {
                res = list.get(mid).value;
                l=mid+1;
            }
            else{
                r=mid-1;
            }
        }
        return res;
    }
}
