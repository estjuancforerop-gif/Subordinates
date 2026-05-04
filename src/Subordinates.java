import java.io.*;
import java.util.*;

public class Subordinates {

    static int[] sub;
    static List<Integer>[] children;

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        children = new List[n + 1];
        sub = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            children[i] = new ArrayList<>();
        }

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 2; i <= n; i++) {
            int p = Integer.parseInt(st.nextToken());
            children[p].add(i);
        }

        dfs(1);

        StringBuilder out = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            out.append(sub[i] - 1).append(" ");
        }

        System.out.println(out);
    }

    static int dfs(int u) {
        sub[u] = 1;
        for (int v : children[u]) {
            sub[u] += dfs(v);
        }
        return sub[u];
    }
}
