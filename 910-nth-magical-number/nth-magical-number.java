class Solution {
    public int nthMagicalNumber(int n, int a, int b) {
 
 long MOD=1_000_000_007L;

 
 long lcm=(long)a/gcd(a,b)*b;

 long low=1;
 long high=(long)n*Math.min(a,b);
 
 while(low<high){
    long mid=low+(high-low)/2;

long count=mid/a+mid/b-mid/lcm;
    if(count>=n){
        high=mid;
    }else{
        low=mid+1;
    }
 }
return (int)(low%  MOD);
    }
    private long gcd(long a,long b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
}