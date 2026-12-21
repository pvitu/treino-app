# Treino em Casa 🏋️

App para o treino em casa de segunda a sexta, com cronômetro por série, descanso guiado, relatório e imagem para o Instagram. Funciona no **Android** (APK) e no **iPhone** (app web instalado na tela inicial).

## Android
1. Abra a aba **Releases** deste repositório no celular e baixe o `TreinoEmCasa.apk` da versão mais recente.
2. Abra o arquivo. Se o Android pedir, permita **instalar apps desta fonte**.

Cada push na branch `main` gera um APK novo automaticamente (veja a aba **Actions**).

## iPhone
O iPhone não instala APK. A versão para iPhone é o mesmo app, publicado como app web em **https://pvitu.github.io/treino-app/**.
1. Abra o link **no Safari** (em navegadores dentro de outros apps a opção de instalar não aparece).
2. Toque em **⋯** → **Compartilhar** → **Adicionar à Tela de Início** (em iOS anteriores ao 26, o botão Compartilhar fica direto na barra). Deixe **Abrir como App Web** ligado e toque em **Adicionar**.
3. Use sempre pelo ícone **Treino** da tela inicial. Depois de aberto uma vez, funciona sem internet.

Diferenças no iPhone: o app web não consegue vibrar, então o fim do tempo é avisado com bipe (se o iPhone não estiver no silencioso) e a tela piscando. A imagem do treino vai para o app Fotos pelo botão **Salvar em Fotos** → **Salvar Imagem**. Os treinos ficam salvos em cada aparelho, sem sincronizar entre Android e iPhone.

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
- **GitHub Actions**: `.github/workflows/build-apk.yml` compila o APK e publica em Releases; `.github/workflows/pages.yml` publica a mesma pasta `assets` no GitHub Pages para o iPhone (com `manifest.webmanifest` e `sw.js` para instalar e funcionar offline).

Feito por [Paulo Vitor](https://www.linkedin.com/in/pvitu/).
