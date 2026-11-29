# 2-TRABALHO-PROGRAMACAO-PARALELA-DISTRIBUIDA-JAVA

ORDENACAO PARALELA E DISTRIBUIDA - ATIVIDADE 2

Compilar: javac *.java
Em tres terminais: java Servidor 3001 / java Servidor 3002 / java Servidor 3003 (um comando por terminal).
Em outro terminal: java Cliente localhost 3001 20 localhost 3002 30 localhost 3003 50
Em computadores diferentes, substituir localhost pelos IPs dos servidores e liberar as portas na rede local.
Percentuais inteiros positivos somando 100. Valores byte: -128 a 127.
D = digitar; A = aleatorio; I = imprimir; T = terminar. DESATIVAR no servidor encerra o programa.
O cliente envia pedidos em paralelo, solicita resultados e distribui mergeamentos em rodadas.
O servidor usa threads Ordenadora e Misturadora, e join na AceitadoraDeConexao.
Observacao: a ordenacao da atividade 1 foi reconstruida a partir da descricao disponivel; o codigo original dessa atividade nao estava entre os arquivos acessiveis. Comparar antes da entrega.
Testado localmente com tres servidores, percentuais 20/30/50, vetor de 7 elementos com negativos e repetidos, e vetor de 1 elemento, em sessoes sucessivas.
