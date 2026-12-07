class Solution {
    public boolean hasMatch(String s, String p) {
        int star=p.indexOf("*");

        String f=p.substring(0,star);
        String sec=p.substring(star+1);

        int i=s.indexOf(f);
        if(i==-1)
        return false;

        int j=s.indexOf(sec,i+f.length());

        return j!=-1;

    }
}