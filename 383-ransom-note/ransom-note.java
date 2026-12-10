class Solution {
    public boolean canConstruct(String s, String t ) {
       
        if ( s.length() > t.length() ) return false ; 

        int[] note = new int[26] ;
        int[] mag = new int[26] ;

        for ( int i = 0 ; i < t.length() ; i++ ){
            
            if ( i < s.length() )  
            note[ s.charAt( i ) - 'a' ] ++ ;
            mag[ t.charAt( i ) - 'a' ] ++ ;
        }

        for ( int i = 0 ; i < 26 ; i++ ){
            if ( note[i] > mag[i] ) return false ;
        }

        return true ;

    }
}