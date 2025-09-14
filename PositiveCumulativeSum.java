import java.util.*;

public class PositiveCumulativeSum {
    public static void main(String[] args) {
        
    }
 

    
        List<Integer> getPositiveCumulativeSum (int[] arr) {
                // add your logic here
         List<Integer> ans = new ArrayList<>();
                
            int sum = 0;
           for(int i = 0 ;i<arr.length ;i++){
             
               sum += arr[i];
               
               if(sum >0){
                     ans.add(sum);
               }
            
              
              
          }
            
            return ans;
                
            }
        }