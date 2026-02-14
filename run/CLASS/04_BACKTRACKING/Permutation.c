#include<stdio.h>

void print(char arr[],int n)
{
    for(int i=0;i<n;i++)
    {
        printf("%c ",arr[i]);
    }
    printf("\n");
}

int  contains(char arr[],char ch,int pos)
{
    for(int k=0;k<pos;k++ )
    {
        if(arr[k]==ch)
        {
            return 1;
        }
    }
    return 0;
}

void per(int n,char a[],int pos)
{
    if(pos==n)
    { 
        print(a,n); 
        return;
    }
    for(int i='a' ;i<='c';i++)
    {
        if(contains(a,i,pos)==0)
        {
            a[pos]=i;
            per(n,a,pos+1);
        }
    }
}



void main()
{
    int n=3;
    char arr[3];
    int pos=0;
    per(n,arr,pos);
}


/*
   Sir Code
   ~~~~~~~~
*/

// void per(int n,char arr[],int pos)
// {
//     if(pos==n)
//     {
//         print(arr,n);
//         return;
//     }
//     for(int i='a' ;i<='c';i++)
//     {
//         int f=0;
//         for(int k=0;k<pos;k++)
//         {
//             if(arr[k]==i) 
//             {
//                 f=1;
//                 break;
//             }
//         }
//         if(f==0)
//         {
//             arr[pos]=i;
//             per(n,arr,pos+1);
//         }
//     }
// }




/* call:  per(n,arr,pos);
    ~~~~~~~~~~~~~~~~~~~~

*/


