class Solution {
    public boolean isValid(String s) {
        HashMap<Character,Character> hm=new HashMap<>();
    hm.put(']','[');hm.put(')','(');hm.put('}','{');
        Stack<Character> st=new Stack();
        for (char ch:s.toCharArray()){
            if(ch=='('||ch=='{'||ch=='[')
            st.push(ch);
            else if(ch==')'||ch==']'||ch=='}'){
                if(st.isEmpty()||(st.pop()!=hm.get(ch)))
                return false;
            }
        }
        return st.isEmpty();
    }
}