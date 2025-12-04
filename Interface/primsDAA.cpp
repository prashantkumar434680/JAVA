#include<iostream>
#include<vector>
#include<queue>
using namespace std;

//Prims Algorithm to find the minimum cost of spanning tree
int spanningTree(int V, vector<vector<int>> adj[]) {
    priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> pq;
    
    vector<bool> visited(V, false);
    int cost = 0;
    pq.push({0, 0}); // {weight, node}
    
    while(!pq.empty()) {
        int wt = pq.top().first;
        int node = pq.top().second;
        pq.pop();
        
        if(!visited[node]) {
            visited[node] = true;
            cost += wt;

            for(int j = 0; j < adj[node].size(); j++) {
                int neighborNode = adj[node][j][0];
                int edgeWeight = adj[node][j][1];
                if(!visited[neighborNode]) {
                    pq.push({edgeWeight, neighborNode});
                }
            }
        }
    }
    return cost;
}

int main() {
    int V = 5; 
    vector<vector<int>> adj[V];
    
    // Format: adj[u].push_back({vertex, weight});
    adj[0].push_back({1, 2});
    adj[1].push_back({0, 2});
    
    adj[1].push_back({2, 3});
    adj[2].push_back({1, 3});
    
    adj[0].push_back({3, 6});
    adj[3].push_back({0, 6});
    
    adj[1].push_back({3, 8});
    adj[3].push_back({1, 8});
    
    adj[1].push_back({4, 5});
    adj[4].push_back({1, 5});
    
    adj[2].push_back({4, 7});
    adj[4].push_back({2, 7});

    int mstCost = spanningTree(V, adj);
    cout << "Total cost of Minimum Spanning Tree: " << mstCost << endl;
    
    return 0;
}