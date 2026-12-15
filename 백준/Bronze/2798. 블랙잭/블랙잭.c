#include <stdio.h>

int main() {

    int N, M, card_arr[100]; //N(카드의 개수), M(딜러의 숫자), arr[](카드의 숫자)
    int output = 0;

    scanf("%d%d", &N, &M);

    for (int i = 0; i < N; i++) {
        scanf("%d", &card_arr[i]);
    } //카드 숫자 입력

    for (int j = 0; j < N - 2; j++) {
        for (int k = 1 + j; k < N - 1; k++) {
            for (int i = 1 + k; i < N; i++) {
                int sum = card_arr[i] + card_arr[k] + card_arr[j];

                if (sum <= M && output < sum) {
                    output = sum;
                }
            }
        }
    } // 모든 경우의 수를 확인하여 M과 가까운 수 탐색

    printf("%d", output);

    return 0;
}