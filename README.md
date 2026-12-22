# Treino em Casa 🏋️

App Android para o treino em casa de segunda a sexta, com cronômetro por série, descanso guiado, relatório e imagem para o Instagram.

## Baixar e instalar
1. Abra a aba **Releases** deste repositório no celular e baixe o `TreinoEmCasa.apk` da versão mais recente.
2. Abra o arquivo. Se o Android pedir, permita **instalar apps desta fonte**.

Cada push na branch `main` gera um APK novo automaticamente (veja a aba **Actions**). Para atualizar, é só instalar o APK novo por cima: os treinos salvos continuam.

## Como usar
- Escolha o dia (o dia de hoje vem com contorno amarelo) e toque num exercício.
- **INICIAR SÉRIE** → a tela fica **vermelha** e o cronômetro conta o tempo de execução. Em exercícios por tempo (prancha, corda), ele faz contagem regressiva e vibra no fim.
- **ENCERRAR SÉRIE** → a tela fica **verde** com a contagem do descanso. Quando o descanso acaba, o app vibra e apita.
- Anote repetições e carga durante a série (opcional).
- No fim, toque em **Finalizar treino** para ver o relatório: horário de início e fim de cada série, duração, descanso, tempo de cardio e uma estimativa de calorias da corda.
- O relatório gera uma **imagem para Stories (1080×1920) ou Feed (1080×1350)**, com o tempo de treino e os exercícios feitos. Dá para salvar na galeria ou postar direto.
- O **Histórico** guarda os treinos finalizados.
- A tela fica acesa enquanto o app está aberto. Se o app fechar no meio, o treino continua de onde parou.

## Plano
| Dia | Foco |
|---|---|
| Segunda | Empurrar (flexão, desenvolvimento, elevação lateral, tríceps, prancha) + 5 x 1 min de corda |
| Terça | Pernas (terra, búlgaro, goblet, panturrilha, abdominal) + 5 x 1 min de corda |
| Quarta | Puxar (barra fixa, remada, rosca direta, rosca martelo, prancha lateral) + 5 x 1 min de corda |
| Quinta | Cardio com corda: aquecimento, 10 x 40 s intervalado, burpee + mountain climber, abdominal |
| Sexta | Full body + finalizador de 6 x 45 s de corda |

Para mudar exercícios, séries ou descansos, edite a constante `PLAN` em `app/src/main/assets/index.html`.

## Tecnologia
- **Java**: `MainActivity` com um WebView e uma ponte (`Android.*`) para vibrar, copiar, compartilhar e salvar a imagem na galeria.
- **HTML/CSS/JS**: toda a interface, os cronômetros e o relatório, em `app/src/main/assets/index.html`. Os dados ficam no `localStorage` do aparelho.
- **GitHub Actions**: `.github/workflows/build-apk.yml` compila o APK e publica em Releases.

Feito por [Paulo Vitor](https://www.linkedin.com/in/pvitu/).
