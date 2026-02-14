#include<iostream>
#include<math.h>
using namespace std;

int knap_sack(int n, int w, int wt[], int val[], int** dp) {
    if (dp[n][w] != -1) {
        return dp[n][w];
    }
    if (wt[n - 1] <= w) {
        return dp[n][w] = max((val[n - 1] + knap_sack(n - 1, w - wt[n - 1], wt, val, dp)), knap_sack(n - 1, w, wt, val, dp));
    }
    else {
        return dp[n][w] = knap_sack(n - 1, w, wt, val, dp);
    }
}

int main() {
    int wt[5] = { 5,3,2,9,6 };
    int val[5] = { 7,10,15,18,24 };
    int n = 5;
    int w = 17;
    int** dp;
    dp = new int* [n + 1];
    for (int i = 0; i < n + 1; i++) {
        dp[i] = new int[w + 1];
    }
    for (int i = 0; i <= n; i++) {
        for (int j = 0; j <= w; j++) {
            if (i == 0 || j == 0) {
                dp[i][j] = 0;
            }
            else {
                dp[i][j] = -1;
            }
        }
    }

    int value = knap_sack(n, w, wt, val, dp);
    cout << value << endl;

    // Freeing allocated memory
    for (int i = 0; i < n + 1; i++) {
        delete[] dp[i];
    }
    delete[] dp;

    return 0;
}
