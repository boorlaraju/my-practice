#include <stdio.h>
#include <string.h>

void main()
{
    char sup[] = "abcdefghij";
    // char sub[] = "acegi";
    // char sub[] = "bdfh";
    char sub[] = "fhj";
    int f1=0; int ind;

    for (int i = 0; i <=strlen(sup)-strlen(sub); i++)
    {
        if (sup[i] == sub[0])
        {
            int f=0;
            for (int j = 1; j < strlen(sub); j++)  //may it can start from j=0  not a  problem
            {
                if (sub[j] != sup[i + (j*2)])
                {
                    f=1;
                    break;
                }
            }
            if(f==0)
            {
                f1=1;
                ind=i;
                break;
            }
        }
    }
    if(f1==1)
    {
        printf("Found at index %d",ind);
    }
    else
    {
        printf("Not Found");
    }
}
