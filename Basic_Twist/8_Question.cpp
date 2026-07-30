// Given a route containing 4 directions (North, East, South, West), write a C++ program that takes a string of directions as input and 
// determines the final position of a person starting at the origin (0, 0).Each direction corresponds to a movement of one unit in that direction. 
// The program should output the Shortest path to reach the destination.

#include <bits/stdc++.h>
using namespace std;

int main(){
    string input;
    cin>> input;

    int x = 0, y = 0;

    for(auto c: input){
        switch (c)
        {
        case 'N':
            y++;
            break;
        case 'E':
            x++;
            break;
        case 'S':
            y--;
            break;
        case 'W':
            x--;
            break;
        default:
            break;
        }
    }

    int x2 = x*x;
    int y2 = y*y;
    cout<<"Shortest path to reach the destination: "<<sqrt(x2+y2)<<endl;
}
