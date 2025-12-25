
class DuckNo {
    
    public static void main(String[] args) {
        int num = 1203;
        boolean isfound=false;
        int temp=num;

        while(temp>0){
            int digit=temp%10;
            if(digit==0){
                isfound=true;
                break;
            }
            temp=temp/10;
            }
            if(isfound){
                System.out.println("It is duck no");
            }else{
                System.out.println("It is not a Duck No");
            }
        }
    }

        
         
    


    
