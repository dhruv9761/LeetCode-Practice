class Solution {
    public void recoverTree(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();
        inOrder(root,ans);
        int flag = 0;
        int Wrong1Ka2 = 0;
        int Wrong1Ka1 = 0;
        int Wrong2Ka2 = 0;
        for(int i=1;i<ans.size();i++){
            if(flag==0){
            if(ans.get(i-1)>ans.get(i)){
                 Wrong1Ka2 = ans.get(i);
                 Wrong1Ka1 = ans.get(i-1);
                flag++;
            }
        }
        else {
            if(ans.get(i-1) > ans.get(i)){
            Wrong2Ka2 = ans.get(i);
            flag++;
           } 
        }
        }
        //replace wrong values in tree
        if(flag == 1) {
            replace(root, Wrong1Ka1, Wrong1Ka2);
        }
        else {
            replace(root, Wrong1Ka1, Wrong2Ka2);
        }   
    }
    void inOrder(TreeNode root,ArrayList<Integer> ans){
        if(root==null) return ;
        inOrder(root.left,ans);
        ans.add(root.val);
        inOrder(root.right,ans);
    }
    void replace(TreeNode root,int a, int b){
        if(root==null) return;
        if(root.val == a) root.val = b;
        else if(root.val==b) root.val = a;
        replace(root.left,a,b);
        replace(root.right,a,b);
    }
}