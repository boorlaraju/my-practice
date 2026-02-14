#include<stdio.h>
#include<string.h>

void main()
{
    // char sup[]="abcdefghij";
    char sup[]="asdasdabcdefghijjlmnopqrstuv";
    // char sub[]="acfj";
    char sub[]="acfjou";

    int f1=0; int ind_f;

    // for(int i=0;i<strlen(sup);i++)
    for(int i=0;i<=strlen(sup)-strlen(sub);i++)
    {
        if(sup[i]==sub[0])
        {

            int f=0;
            int sub_iterator=0;
            int skip=2;
            int ind=i;
            while (sub_iterator< strlen(sub) && ind<strlen(sup))
            {
                if(sup[ind]!=sub[sub_iterator]) 
                {
                    f=1;
                    break;
                }
                ind=ind+skip;
                skip++;
                sub_iterator++;
            }
            if(f==0)
            {
                f1=1;
                ind_f=i;
                break;
            }    
        }
    }
    if(f1==1)
    {
        printf("Found at index %d ",ind_f);
    }
    else
    {
        printf("not Found !");
    }
}