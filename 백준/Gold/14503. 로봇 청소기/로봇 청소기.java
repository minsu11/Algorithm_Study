
import java.io.*;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int answer = 0;
        String[] str = br.readLine().split(" ");
        int n = Integer.parseInt(str[0]);
        int m = Integer.parseInt(str[1]);
        int[][] arr = new int[n][m];
        str = br.readLine().split(" ");
        int x = Integer.parseInt(str[0]);
        int y = Integer.parseInt(str[1]);
        int dir = Integer.parseInt(str[2]);
        int[] dirX = {-1, 0, 1, 0};
        int[] dirY = {0, 1, 0, -1};
        for (int i = 0; i < n; i++) {
            str = br.readLine().split(" ");
            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(str[j]);
            }
        }
        // 전진: true, 후진: false
        boolean status = true;
        // 작동 멈추는 조건: 후진 상태일 때 뒤에 벽이 있으면 종료
        // 반시계 방향으로 돌고, 그 다음 칸에 청소 가능이면 한칸 전진
        while (true) {
            // 현재 칸 청소
            if (status && arr[x][y] == 0) {
                arr[x][y] = 2;
                answer += 1;
                continue;
            }

            if (arr[x][y] == 2) {
                boolean check = false;
                for (int i = 1; i <= 4; i++) {
                    int newDir = dir - i < 0 ? 4 + dir - i : dir - i;

                    if (x + dirX[newDir] >= 0
                            && x + dirX[newDir] < n
                            && y + dirY[newDir] >= 0
                            && y + dirY[newDir] < m
                            && arr[x + dirX[newDir]][y + dirY[newDir]] == 0) {
                        dir = newDir;
                        x += dirX[newDir];
                        y += dirY[newDir];
                        check = true;
                        status = true;
                        break;
                    }
                }
                if (!check) {
                    status = false;
                }
            }

            if (!status
                    && (x + dirX[(dir + 2) % 4] < 0
                    || x + dirX[(dir + 2) % 4] >= n
                    || y + dirY[(dir + 2) % 4] < 0
                    || y + dirY[(dir + 2) % 4] >= m
                    || arr[x + dirX[(dir + 2) % 4]][y + dirY[(dir + 2) % 4]] == 1)) {
                break;
            } else if (!status) {
                x += dirX[(dir + 2) % 4];
                y += dirY[(dir + 2) % 4];
            }

        }

        System.out.println(answer);

    }

}
