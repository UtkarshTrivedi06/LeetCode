class Solution {
public:
    int lengthOfLastWord(string s) {
        int i=0,c=0,l=0;
        while(s[i]!='\0'){
            if(s[i]==' '){
                c=0;
            }
            else{
                c=c+1;
                l=c;
            }
            i++;
        }
        return l;
    }
};