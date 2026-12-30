class Solution {
    public int partitionString(String s) {
        boolean [] seen = new boolean[26] ;
        int c = 1 ;
        for ( int i = 0 ; i<s.length() ; i++){
            int idx = s.charAt(i) - 'a' ;
            if (seen[idx] == true ) {
                c++ ;
                for ( int j = 0 ; j<26 ; j++){
                    seen[j] = false ;
                }
            }
            seen[idx] =true ;
        }
        return c ;
    }
}