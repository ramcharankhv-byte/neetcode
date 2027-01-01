class Solution {
    public int trap(int[] height) {
        List<Integer> positions = new ArrayList<>();
        int sum=0;
        for(int i=1; i<height.length-1; i++)
        {
            if(height[i]==0)
               positions.add(i);
        }
        System.out.println(positions);

        for(int pos : positions)
        {
            int left = pos-1;
            int right = pos+1;
            System.out.println("Left : "+left);
            System.out.println("Right : "+right);
            // sum= Math.min(height[right],height[left])+sum;
            System.out.println("Sum : "+sum);

            while(height[left-1]>height[left] && left>1)
            {
                sum = sum + height[left-1]-height[left];
                 System.out.println("Sum : "+sum);
                left--;
            }
            while(height[right+1]>height[right] && right<height.length-1)
            {
                sum=sum+height[right+1]-height[right];
                 System.out.println("Sum : "+sum);
                right++;
            }
            sum= Math.min(height[right],height[left])+sum;
        }

        return sum;
    }
}
