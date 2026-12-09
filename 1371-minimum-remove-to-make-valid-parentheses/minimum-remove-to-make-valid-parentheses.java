class Solution {
    public String minRemoveToMakeValid(String s) {
     StringBuilder sb=new StringBuilder();
     int open=0;
      for(int i=0;i<s.length();i++){
     if(s.charAt(i)=='('){
        open++;
        sb.append(s.charAt(i));
     }
     else if(s.charAt(i)==')'){
        if(open>0){
            open--;
            sb.append(s.charAt(i));
        }
     }else{
        sb.append(s.charAt(i));
     }
      }
      StringBuilder result=new StringBuilder();
      for(int i=sb.length()-1;i>=0;i--){
        char ch=sb.charAt(i);
        if(ch=='(' && open>0){
            open--;
        }else{
            result.append(ch);
        }
      }
      return result.reverse().toString();
    }
}