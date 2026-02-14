#include<stdio.h>
#include<string.h>

void main()
{
    // char ch[]={'a','b','c','a','b','c','a','b','c','d'};
    char sup[]="abcabcabcdabcdabcdf";
    char sub[]="abcdf";

    int f1;int index;    //if f1==1 we say that we found
    for(int i=0;i<=strlen(sup)-strlen(sub);i++)
    // for(int i=0;i<strlen(sup);i++)
    {
        int f=0;  //f=0 indicate we found the sub in sub else we not found
        if(sup[i]==sub[0])
        {
            for(int j=1;j<strlen(sub);j++)
            {
                if(sub[j]!=sup[j+i])
                {
                    f=1;
                    break;    
                }
            }
            if(f==0) 
            {
                f1=1;     
                index=i;
                break;
                // printf("Found at %d index",i);  //30,31 and 36 lines awaken will give 1st occurence.
                // return;
            }
        }
    }

    // printf("Not found");

    if(f1==1)
    {
        printf("Found at %d index.",index);
    }
    else
    {
        printf("Not Found!");
    }

}