#include<iostream>
#include<math.h>
#include<vector>
using namespace std;

int f(int ind,int w,vector<int> &wt,vector<int> &val)
{
    if(ind==0)
    {
        if(wt[0]>=w)
        {
            return val[0];
        }
        return 0;
    }
        int nottake= 0+f(ind-1,w,wt,val);
        int take=INT16_MIN;
        if(wt[ind]<=w)
        {
             take=val[ind]+f(ind-1,w-wt[ind],wt,val);
        }
        return max(take,nottake);
}
int knapsack(int ind,int w,vector<int> &wt,vector<int> &val)
{
    return f(ind-1,w,wt,val);
}
int main()
{
    vector<int> wt{5,3,2,9,6};
    vector<int> val{7,10,15,18,24};
    int index=wt.capacity();
    cout<<"capacity :"<<index;
    int w;
    cout<<"enter the weight of bag";
    cin>>w;
    int value=knapsack(index,w,wt,val);
    cout<<value<<endl;
    
}