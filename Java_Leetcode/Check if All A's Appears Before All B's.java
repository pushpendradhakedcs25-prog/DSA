class solution {
       public static boolean checkString(String s){
            boolean t =true;
           for(char ch :s.toCharArray()){
                if(ch=='b'){
                        t=false;
                         }
              else if(!t){
                        return false;}
           }
          return true;
      }
}
