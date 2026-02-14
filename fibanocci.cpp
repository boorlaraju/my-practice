#include<bits/stdc++.h>
#include<vector>
using namespace std;
int fib(int n)
{
    if(n<=1)
    {
        return n;
    }
    else{
        return fib(n-1)+fib(n-2);
    }
}
// dp program for fibanocci for nth fibanocci number
//memoraization concept 
int fib(int n,vector<int> &dp)
{
    if(n<=1)
    {
        return n;
    }
    if(dp[n]!=-1)
    {
        return dp[n];
    }
    else{
        return dp[n]=fib(n-1,dp)+fib(n-2,dp);
    }
}
int main()
{
    int n=8;
    vector<int> dp(n+1);
    for(int i=0;i<=n+1;i++)
    {
        dp[i]=-1;
    }
    int value=fib(3,dp);
    cout<<value<<endl;
}