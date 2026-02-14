#include<stdio.h>
#include<string.h>

void main()
{
    char sup[]="abcdefghiabcdef";
    char sub[]="acf";
    int count=0;

    for(int i=0;i<strlen(sup);i++)
    {
        if(sup[i]==sub[0])
        {
            int f=0;
            int sub_iterator=0;
            int ind=i;
            int skip=2;

            while (skip<strlen(sup) && sub_iterator<strlen(sub))
            {
                if(sup[ind]!=sub[sub_iterator])
                {
                    f=1; break;
                }
                ind=ind+skip;
                skip++;
                sub_iterator++;
            }
            if(f==0)
            {
                count++;
            }
            
        }
    }
    printf("Count: %d",count);
}