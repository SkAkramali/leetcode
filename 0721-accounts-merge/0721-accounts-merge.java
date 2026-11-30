class Solution {

    class DisjointSet {
        int[] parent;
        int[] size;

        DisjointSet(int n) {
            parent = new int[n];
            size = new int[n];

            for(int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int findParent(int node) {
            if(parent[node] == node) return node;

            return parent[node] = findParent(parent[node]);
        }

        void union(int u, int v) {
            int pu = findParent(u);
            int pv = findParent(v);

            if(pu == pv) return;

            if(size[pu] < size[pv]) {
                parent[pu] = pv;
                size[pv] += size[pu];
            }
            else {
                parent[pv] = pu;
                size[pu] += size[pv];
            }
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        int n = accounts.size();
        DisjointSet ds = new DisjointSet(n);

        HashMap<String, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {

            for(int j = 1; j < accounts.get(i).size(); j++) {

                String email = accounts.get(i).get(j);

                if(map.containsKey(email)) {
                    ds.union(i, map.get(email));
                }
                else {
                    map.put(email, i);
                }
            }
        }

        ArrayList<String>[] mergedEmails = new ArrayList[n];

        for(int i = 0; i < n; i++) {
            mergedEmails[i] = new ArrayList<>();
        }

        for(String email : map.keySet()) {
            int node = map.get(email);
            int parent = ds.findParent(node);

            mergedEmails[parent].add(email);
        }

        List<List<String>> result = new ArrayList<>();

        for(int i = 0; i < n; i++) {

            if(mergedEmails[i].isEmpty()) continue;

            Collections.sort(mergedEmails[i]);

            List<String> account = new ArrayList<>();
            account.add(accounts.get(i).get(0));
            account.addAll(mergedEmails[i]);

            result.add(account);
        }

        return result;
    }
}