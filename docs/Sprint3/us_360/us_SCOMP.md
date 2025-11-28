# SCOMP Sprint3 - Documentation
## Contexto e Partes a explicar
Neste Sprint 3, o objetivo é implementar no simulador a materia vista nas aulas, conservando a grande maioria das funcionalidades anteriores, mas modificando a forma de implementação a uma mais eficiente e escalável.  
Utilizando especialmente a materia vistas nestas ultimas aulas da cadeira de SCOMP, e para este foram abordadas e implementadas as materias de:

- **Memoria Partilhada**
- **Threads**
- **Semáforos**
- **Mutexes**
- **Sockets**
- **Variáveis de Condição**

Neste mesmo ambito as materia que neste caso trabalham em conjunto são:
- **Memoria Partilhada e Semáforos** - Para a partilha de dados entre os processos de cada drone e o Main(Pai) que dirigue toda a operação e a sincronização dos mesmos drones e do proprio Main com semáforos para evitar erros no uso da memoria partilhada.
- **Threads e Mutexes** - Permitem a execução paralela da deteção de colisões e da geração do relatório. Os mutexes garantem o acesso seguro a variáveis partilhadas entre threads, e as variáveis de condição permitem sincronizar eventos entre elas.


## Explicação de como foi implementado
### Memoria Partilhada e Semáforos
A memória partilhada contém uma estrutura com uma matriz de posições, dimensionada pelo número máximo de drones e pelo número máximo de passos. Além disso, inclui alguns inteiros para armazenar o passo atual, o número de drones e outras informações relevantes para o processo.
Ao iniciar o simulador, cada drone escreve na sua secção da memória partilhada (ou seja, na sua linha da matriz) as suas coordenadas atuais. Todos os drones escrevem simultaneamente, mas como cada um escreve numa posição diferente da matriz, não há risco de interferência ou condições de corrida. Cada drone escreve apenas na sua coluna atribuída, correspondente ao seu identificador, e no passo em que se encontra. Após escrever, fica automaticamente à espera no semáforo, que só será libertado pelo processo pai no passo seguinte.
Quando o número de drones que concluíram este processo iguala o número total de drones, o último drone ativa um sinal que indica ao pai que pode iniciar a leitura. O processo pai, então, lê toda a linha correspondente ao passo atual da matriz, realizando nesse momento a análise descrita na secção seguinte.
Após ler todas as posições dos drones, o pai desbloqueia o semáforo e atualiza a variável de passo atual na memória partilhada, permitindo que todos os drones avancem e escrevam o passo seguinte. Este ciclo repete-se sucessivamente até atingir o número total de passos definidos.
No final da simulação, o processo pai já não desbloqueia o semáforo dos drones. Em vez disso, sai do ciclo principal, elimina os semáforos, termina os processos dos drones e apaga a memória partilhada.

#### referência adicional
Foi agregado comprovações de sincronização a longo de todo o programa, para maior segurança e robustez, e tambem um semáforo extra que tem como unico objetivo proteger zonas criticas do programa, que simplesmente só deixa entrar um processo de cada vez para a edição de varias na memoria partilhada que podem ser editadas por varios drones.


### Threads e Mutexes
Foram implementadas duas threads no processo principal: uma para deteção de colisões e outra para geração de relatórios. A thread de deteção de colisões (collision_detector_thread) é responsável por verificar, a cada passo da simulação, se existe alguma colisão entre drones, com base na distância mínima definida na configuração. Caso seja detetada uma nova colisão, esta thread atualiza a lista de colisões e sinaliza a thread de relatório.
Para garantir a consistência dos dados partilhados entre as threads, foi utilizado um mutex (mutex_colisao) que protege o acesso à lista de colisões e ao contador global de colisões (collision_count). Desta forma, evita-se a ocorrência de condições de corrida no acesso concorrente a estes dados.
Além disso, foi usada uma variável de condição (cond_colisao) para sincronizar as duas threads. Sempre que uma nova colisão é registada, a thread de deteção de colisões emite um sinal através da variável de condição, acordando a thread de geração de relatório (report_generator_thread). Esta segunda thread fica bloqueada à espera dessa notificação e, quando acorda, escreve os dados atualizados das colisões no ficheiro de relatório.
Esta abordagem permite que a deteção de colisões e a geração de relatórios ocorram de forma paralela, sem bloquear o progresso da simulação dos drones, mantendo ao mesmo tempo a integridade dos dados partilhados.

## Diagrama de Componentes

![DiagramaComponentes.svg](DiagramaComponentes.svg)