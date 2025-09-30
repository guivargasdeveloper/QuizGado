import java.util.Scanner;

public class QuizGado {

    public static class Questao {
        public String pergunta = "";
        public String opcaoA = "";
        public String opcaoB = "";
        public String opcaoC = "";
        public String opcaoD = "";
        public String opcaoE = "";
        public String correta = "";

        public boolean isCorreta(String resposta) {
            if (resposta.equalsIgnoreCase(this.correta)) {
                System.out.println("Parabéns, resposta Correta! - Letra: " + this.correta);
                System.out.println("");
                return true;
            } else {
                System.out.println("Resposta Errada!");
                System.out.println("A opção correta é a letra: " + this.correta);
                System.out.println("");
                return false;
            }
        }

        public String leiaResposta() {
            Scanner ler = new Scanner(System.in);
            String resp;
            do {
                System.out.println("Digite a resposta: ");
                resp = ler.next();
            } while (!respostaValida(resp));
            return resp;
        }

        private boolean respostaValida(String resp) {
            if (resp.equalsIgnoreCase("A") || resp.equalsIgnoreCase("B") || resp.equalsIgnoreCase("C") ||
                    resp.equalsIgnoreCase("D") || resp.equalsIgnoreCase("E")) {
                return true;
            }
            System.out.println("Resposta inválida! Digite opção A, B, C, D ou E. ");
            System.out.println("");
            return false;
        }

        public void escrevaQuestao() {
            System.out.println(this.pergunta);
            System.out.println();
            System.out.println(this.opcaoA);
            System.out.println(this.opcaoB);
            System.out.println(this.opcaoC);
            System.out.println(this.opcaoD);
            System.out.println(this.opcaoE);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Inicializa o Scanner para ler as entradas do usuário
        Scanner scannerGlobal = new Scanner(System.in);

        // --- Seção de Boas-Vindas e Coleta de Dados ---
        System.out.println("========================================");
        System.out.println("         BEM-VINDO AO QUIZ         ");
        System.out.println("========================================");

        System.out.print("Por favor, digite o nome do Aluno: ");
        // Usa nextLine() para ler o nome completo, caso contenha espaços
        String nomeAluno = scannerGlobal.nextLine();

        System.out.print("Por favor, digite o nome do Professor: ");
        String nomeProfessor = scannerGlobal.nextLine();

        System.out.print("Por favor, digite o nome da Faculdade/Instituição: ");
        String nomeFaculdade = scannerGlobal.nextLine();

        System.out.println("\n----------------------------------------");
        System.out.println("           DADOS DO QUIZ                ");
        System.out.println("----------------------------------------");
        System.out.println("Aluno: Guilherme Augusto de Oliveira Vargas" + nomeAluno);
        System.out.println("Professor: Brenno" + nomeProfessor);
        System.out.println("Faculdade: Centro Universitário Alfredo Nasser " + nomeFaculdade);
        System.out.println("Tema do Quiz: Gado");
        System.out.println("----------------------------------------");
        System.out.println("\nIniciando o Quiz! Boa sorte!\n");
        // -----------------------------------------------------

        // Array de questoes
        Questao[] questoes = new Questao[15];

        // Questao 0
        questoes[0] = new Questao();
        questoes[0].pergunta = "0. Qual é a principal raça de gado de corte criada no Brasil?";
        questoes[0].opcaoA = "A) Holandesa";
        questoes[0].opcaoB = "B) Jersey";
        questoes[0].opcaoC = "C) Nelore";
        questoes[0].opcaoD = "D) Angus";
        questoes[0].opcaoE = "E) Charolês";
        questoes[0].correta = "C";

        // Questao 1
        questoes[1] = new Questao();
        questoes[1].pergunta = "1. Qual é o nome do animal macho castrado da espécie bovina?";
        questoes[1].opcaoA = "A) Touro";
        questoes[1].opcaoB = "B) Novilho";
        questoes[1].opcaoC = "C) Boi";
        questoes[1].opcaoD = "D) Vaca";
        questoes[1].opcaoE = "E) Bezerro";
        questoes[1].correta = "C";

        // Questao 2
        questoes[2] = new Questao();
        questoes[2].pergunta = "2. Qual é a principal função da raça de gado leiteira Holandesa?";
        questoes[2].opcaoA = "A) Produção de carne";
        questoes[2].opcaoB = "B) Tração em lavouras";
        questoes[2].opcaoC = "C) Produção de lã";
        questoes[2].opcaoD = "D) Produção de leite";
        questoes[2].opcaoE = "E) Produção de couro";
        questoes[2].correta = "D";

        // Questao 3
        questoes[3] = new Questao();
        questoes[3].pergunta = "3. O que significa a sigla 'A.I.' na pecuária?";
        questoes[3].opcaoA = "A) Alimentação Integral";
        questoes[3].opcaoB = "B) Abate Imediato";
        questoes[3].opcaoC = "C) Análise de Insetos";
        questoes[3].opcaoD = "D) Armazenamento de Insumos";
        questoes[3].opcaoE = "E) Inseminação Artificial";
        questoes[3].correta = "E";

        // Questao 4
        questoes[4] = new Questao();
        questoes[4].pergunta = "4. Qual é a doença bovina mais comum que afeta o sistema respiratório?";
        questoes[4].opcaoA = "A) Febre Aftosa";
        questoes[4].opcaoB = "B) Brucelose";
        questoes[4].opcaoC = "C) Tuberculose";
        questoes[4].opcaoD = "D) Pneumonia Bovina";
        questoes[4].opcaoE = "E) Raiva";
        questoes[4].correta = "D";

        // Questao 5
        questoes[5] = new Questao();
        questoes[5].pergunta = "5. Qual é o nome do sistema de criação de gado em que os animais ficam soltos em grandes áreas?";
        questoes[5].opcaoA = "A) Confinamento";
        questoes[5].opcaoB = "B) Semiconfinamento";
        questoes[5].opcaoC = "C) Extensivo";
        questoes[5].opcaoD = "D) Intensivo";
        questoes[5].opcaoE = "E) Integrado";
        questoes[5].correta = "C";

        // Questao 6
        questoes[6] = new Questao();
        questoes[6].pergunta = "6. Qual é a principal finalidade da raça de gado Angus?";
        questoes[6].opcaoA = "A) Produção de leite";
        questoes[6].opcaoB = "B) Lã e couro";
        questoes[6].opcaoC = "C) Produção de carne de alta qualidade";
        questoes[6].opcaoD = "D) Tração";
        questoes[6].opcaoE = "E) Produção de sêmen";
        questoes[6].correta = "C";

        // Questao 7
        questoes[7] = new Questao();
        questoes[7].pergunta = "7. Qual é o período de gestação de uma vaca, em meses?";
        questoes[7].opcaoA = "A) 6 meses";
        questoes[7].opcaoB = "B) 9 meses";
        questoes[7].opcaoC = "C) 12 meses";
        questoes[7].opcaoD = "D) 15 meses";
        questoes[7].opcaoE = "E) 18 meses";
        questoes[7].correta = "B";

        // Questao 8
        questoes[8] = new Questao();
        questoes[8].pergunta = "8. O que é um 'bezerro'?";
        questoes[8].opcaoA = "A) Uma vaca adulta";
        questoes[8].opcaoB = "B) Um touro castrado";
        questoes[8].opcaoC = "C) Um boi jovem";
        questoes[8].opcaoD = "D) Um filhote de bovino";
        questoes[8].opcaoE = "E) Um cavalo jovem";
        questoes[8].correta = "D";

        // Questao 9
        questoes[9] = new Questao();
        questoes[9].pergunta = "9. Qual é o principal alimento na dieta de um gado de corte?";
        questoes[9].opcaoA = "A) Milho";
        questoes[9].opcaoB = "B) Cana-de-açúcar";
        questoes[9].opcaoC = "C) Capim/Pasto";
        questoes[9].opcaoD = "D) Soja";
        questoes[9].opcaoE = "E) Ração balanceada";
        questoes[9].correta = "C";

        // Questao 10
        questoes[10] = new Questao();
        questoes[10].pergunta = "10. Qual é o processo de remover o chifre do gado para evitar ferimentos?";
        questoes[10].opcaoA = "A) Castração";
        questoes[10].opcaoB = "B) Inseminação";
        questoes[10].opcaoC = "C) Descorna";
        questoes[10].opcaoD = "D) Marcação";
        questoes[10].opcaoE = "E) Vacinação";
        questoes[10].correta = "C";

        // Questao 11
        questoes[11] = new Questao();
        questoes[11].pergunta = "11. O que é a 'brucelose' em bovinos?";
        questoes[11].opcaoA = "A) Uma doença respiratória";
        questoes[11].opcaoB = "B) Uma doença de pele";
        questoes[11].opcaoC = "C) Uma doença de origem bacteriana que causa aborto";
        questoes[11].opcaoD = "D) Uma infecção ocular";
        questoes[11].opcaoE = "E) Uma doença viral";
        questoes[11].correta = "C";

        // Questao 12
        questoes[12] = new Questao();
        questoes[12].pergunta = "12. Qual é a principal vantagem de um sistema de confinamento para gado de corte?";
        questoes[12].opcaoA = "A) Menor custo de alimentação";
        questoes[12].opcaoB = "B) Maior ganho de peso em menor tempo";
        questoes[12].opcaoC = "C) Menor risco de doenças";
        questoes[12].opcaoD = "D) Requer menos mão de obra";
        questoes[12].opcaoE = "E) Maior liberdade para os animais";
        questoes[12].correta = "B";

        // Questao 13
        questoes[13] = new Questao();
        questoes[13].pergunta = "13. Qual é o nome do sistema digestivo de um bovino?";
        questoes[13].opcaoA = "A) Monogástrico";
        questoes[13].opcaoB = "B) Poligástrico (Ruminante)";
        questoes[13].opcaoC = "C) Pseudoruminante";
        questoes[13].opcaoD = "D) Simples";
        questoes[13].opcaoE = "E) Carnívoro";
        questoes[13].correta = "B";

        // Questao 14
        questoes[14] = new Questao();
        questoes[14].pergunta = "14. A principal fonte de energia na dieta de um bovino é:";
        questoes[14].opcaoA = "A) Proteínas";
        questoes[14].opcaoB = "B) Carboidratos";
        questoes[14].opcaoC = "C) Gorduras";
        questoes[14].opcaoD = "D) Vitaminas";
        questoes[14].opcaoE = "E) Minerais";
        questoes[14].correta = "B";

        // Execucao do quiz
        int pontuacao = 0;
        for (int i = 0; i < questoes.length; i++) {
            questoes[i].escrevaQuestao();
            String resposta = questoes[i].leiaResposta();
            if (questoes[i].isCorreta(resposta)) {
                pontuacao++;
            }
        }

        // Calculo da porcentagem
        double porcentagem = (pontuacao * 100.0) / questoes.length;

        // Resultado final
        System.out.println("Quiz finalizado!");
        System.out.println("Sua pontuação foi: " + pontuacao + " de " + questoes.length);
        System.out.printf("Você acertou %.2f%% das questões.\n", porcentagem);
    }
}
