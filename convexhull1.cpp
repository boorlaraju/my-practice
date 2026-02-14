#include<iostream>
using namespace std;

struct Point {
    int x, y;
};

int main() {
    cout << "Enter number of points: ";
    int n;
    cin >> n;
    Point p[n];
    
    cout << "Enter points (x y):" << endl;
    for (int i = 0; i < n; i++) {
        cin >> p[i].x >> p[i].y;
    }

    // Array to mark points that are already part of the convex hull
    int arr[n];
    for (int i = 0; i < n; i++) {
        arr[i] = -1; // Initialize to -1 (not part of convex hull)
    }

    // Iterate over all pairs of points
    for (int i = 0; i < n - 1; i++) {
        for (int j = i + 1; j < n; j++) {
            int neg = 0, pos = 0;
            // Equation of line passing through points p[i] and p[j]: ax + by = c
            int a = p[i].y - p[j].y;
            int b = p[j].x - p[i].x;
            int c = p[i].x * p[j].y - p[j].x * p[i].y;

            // Count points lying on one side of the line
            for (int k = 0; k < n; k++) {
                int val = a * p[k].x + b * p[k].y - c;
                if (val < 0) {
                    neg++;
                } else if (val > 0) {
                    pos++;
                }
            }

            // If all points are on one side, mark points i and j as part of the convex hull
            if ((pos == 0 || neg == 0) && arr[i] == -1) {
                cout << "x1: " << p[i].x << " y1: " << p[i].y << endl;
                arr[i] = 1;
                if (arr[j] == -1) {
                    cout << "x2: " << p[j].x << " y2: " << p[j].y << endl;
                    arr[j] = 1;
                }
            }
        }
    }
    return 0;
}
