package dsa;

import java.util.Arrays;

public class PlusOne {
    public static void main(String args[]){
        // int[] digits={9,8,7,6,5,4,3,2,1,0};
        // int n=digits.length;
        // int num=0;
        // for(int i=0;i<n;i++)
        // {
        //     num=(int) (num+(digits[i]*Math.pow(10,n-i-1)));
        // }
        // System.out.println(num);
        // String s="A man, a plan, a canal: Panama";
        

        // StringBuilder str=new StringBuilder();
        // int k=0;
        // for(int i=0;i<s.length();i++)
        // {
        //     if(s.charAt(i)>='A' && s.charAt(i)<='Z')
        //     {
        //         str[]=(s.charAt(i);
        //     }
        //     else if(s.charAt(i)>='a' && s.charAt(i)<='z')
        //     {
        //         str[k++]=s.charAt(i);
        //     }
        // }
        int nums[]={174,-524,-624,903,982,-219,126,876,-875,-617,-495,-621,194,-333,804,-199,-916,-88,-706,562,-293,-876,-697,975,-6,197,544,-919,-487,432,-849,512,619,44,252,-388,-177,-256,-847,-206,114,116,-827,518,-511,-511,257,-630,56,706,675,-705,-211,170,-13,684,836,-708,336,728,511,-229,-403,310,206,539,784,666,506,-252,-34,709,233,-290,633,29,-550,-412,-778,-107,-123,724,-58,-97,71,776,104,207,-381,-132,88,312,-39,478,-817,-484,-929,651,434,-911};
            Arrays.sort(nums);
            for(int i=0;i<nums.length;i++)
              System.out.print(nums[i]+" ");
              System.out.println(982*975*903);
    }
    
}
