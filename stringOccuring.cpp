#include<iostream>
using namespace std;
int main()
{
    string a="mississipi";
    string b="issip";
    int index=-1;
    int flag=0;
    int i,j;
    for(i=0;i<a.length();i++)
    {
        if(b[0]==a[i])
        {
            flag=0;
            for(j=0;j<b.length();j++)
            {
                if(b[j]!=a[i+j])
                {
                    flag=1;break;
                    
                }
                
                
            }
            if(flag==0){
            index=i;
                cout<<index<<endl;
            }
            
        }
    }
    cout<<"substring found "<<index<<endl;
}