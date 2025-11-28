#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// Função auxiliar para executar comandos no terminal
void executar_comando(const char *cmd, int usa_system) {
    if (usa_system) {
        system(cmd);
    } else {
        FILE *fp = popen(cmd, "r");
        if (fp == NULL) {
            perror("Erro ao executar comando");
            return;
        }

        char buffer[256];
        while (fgets(buffer, sizeof(buffer), fp)) {
            printf("%s", buffer);
        }
        pclose(fp);
    }
}

int main() {
    int opcao;
    while (1) {
        printf("\n===== Menu =====\n");
        printf("1. Executar simulação (main)\n");
        printf("2. Gerar novo documento (generator_doc)\n");
        printf("3. Sair\n");
        printf("Escolha uma opção: ");
        scanf("%d", &opcao);

        if (opcao == 1) {
            printf("Compilando main.c...\n");
            int status = system("gcc main.c -o main -lm");
            if (status != 0) {
                printf("Erro ao compilar main.c\n");
            } else {
                printf("Executando simulação:\n");
                executar_comando("./main movimentos.txt config.txt", 1);
            }

        } else if (opcao == 2) {
            int num_drones, num_movimentos;
            printf("Número de drones: ");
            scanf("%d", &num_drones);
            printf("Número de movimentos: ");
            scanf("%d", &num_movimentos);

            printf("Compilando generator_doc.c...\n");
            int status = system("gcc generator_doc.c -o generator_doc");
            if (status != 0) {
                printf("Erro ao compilar generator_doc.c\n");
            } else {
                char comando[100];
                snprintf(comando, sizeof(comando), "./generator_doc movimentos.txt %d %d config.txt", num_drones, num_movimentos);
                printf("Gerando novo documento:\n");
                executar_comando(comando, 0);
            }

        } else if (opcao == 3) {
            printf("A sair...\n");
            break;
        } else {
            printf("Opção inválida. Tente novamente.\n");
        }
    }

    return 0;
}
