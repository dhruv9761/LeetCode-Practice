class Solution {
        public List<String> generateParenthesis(int n) {
        ArrayList<String> list = new ArrayList<>();
        String temp = "";
        solve(n,0,0,temp,list);
        return list;
    }
    void solve(int n, int open, int close, String temp, ArrayList<String> list)
    {
        if(close == n)
        {
            list.add(temp);
            return;
        }
        if(open<n) solve(n,open+1,close,temp+"(",list);
        if(close<open) solve(n,open,close+1,temp+")",list);
    }
}