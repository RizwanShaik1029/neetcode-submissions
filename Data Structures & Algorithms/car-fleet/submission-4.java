class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        double[] time = new double[n];
        Stack<Double> stack = new Stack<>();
        Map<Integer,Double> map = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            time[i] = (double)(target - position[i])/speed[i];
        }
        for(int i=0;i<n;i++)
        {
            map.put(position[i],time[i]);
        }
        Arrays.sort(position);
        for(int i=n-1;i>=0;i--)
        {
            if(stack.isEmpty() || map.get(position[i])>stack.peek())
            {
                stack.push(map.get(position[i]));
            }
        }
        return stack.size();
        /*
        double[][] cars = new double[n][2];
        for(int i=0;i<n;i++)
        {
            cars[i][0] = position[i];
            cars[i][1] = (double)(target - position[i])/speed[i];
        }
        Arrays.sort(cars,(a,b) -> Double.compare(a[0],b[0]));
        Stack<Double> stack = new Stack<>();
        for(int i = n-1;i>=0;i--)
        {
            double time = cars[i][1];
            if(stack.isEmpty() || time > stack.peek())
            {
                stack.push(time);
            }
        }
        return stack.size();
        */
    }   
}
