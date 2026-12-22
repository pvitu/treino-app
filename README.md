# Treino em Casa 🏋️

App Android para o treino em casa de segunda a sexta, com cronômetro por série, descanso guiado, relatório e imagem para o Instagram.

## Baixar e instalar
1. Abra a aba **Releases** deste repositório no celular e baixe o `TreinoEmCasa.apk` da versão mais recente.
2. Abra o arquivo. Se o Android pedir, permita **instalar apps desta fonte**.

Cada push na branch `main` gera um APK novo automaticamente (veja a aba **Actions**). Para atualizar, é só instalar o APK novo por cima: os treinos salvos continuam. (Quem instalou a v1.0.2 ou a v1.0.3 precisa desinstalar uma vez antes, porque elas tinham outra assinatura.)

## Planos de treino
Toque em **Plano** no topo da tela para escolher:

| Plano | Semana | O que tem |
|---|---|---|
| **Treino ABC (planilha)** — padrão | Seg A · Ter B · Qua C · Qui A · Sex B | A: Ombro + Tríceps · B: Costas + Bíceps + Antebraço · C: Pernas + Ombro + Tríceps + Core |
| **Superior / Inferior + Corda** | Seg Sup A · Ter Inf A · Qua Corda · Qui Sup B · Sex Inf B | Cada músculo 2x por semana, pernas 2x e um dia só de corda |
| **Meu treino** | Você escolhe | Monte seus treinos com a biblioteca de exercícios de casa e escolha o dia de cada um |

- **Módulo de corda:** em cada treino dá para colocar corda no final (Sem, Leve, Moderada ou Intensa). A aba 🔥 tem um cardio de corda completo (≈ 30 min) para os dias de descanso.
- **Meu treino:** comece do zero ou copie um modelo (planilha ou Sup/Inf) e ajuste: séries, repetições, tempo, descanso, ordem, adicionar e remover exercícios. A biblioteca só tem exercícios possíveis com halteres, barra com anilhas, barra fixa, corda, cadeira e peso do corpo.
- **Recordes:** como na planilha, o app guarda o recorde de carga, de repetições e de tempo de cada exercício e mostra o que você fez na última vez. Bateu um recorde, aparece 🏆.

## Como usar
- Escolha o dia (o dia de hoje vem com contorno amarelo) e toque num exercício.
- **INICIAR SÉRIE** → a tela fica **vermelha** e o cronômetro conta o tempo de execução. Em exercícios por tempo (prancha, corda), ele faz contagem regressiva e vibra no fim.
- **ENCERRAR SÉRIE** → a tela fica **verde** com a contagem do descanso. Quando o descanso acaba, o app vibra e apita.
- Anote repetições e carga durante a série. O app já sugere os valores da série anterior ou da última vez.
- No fim, toque em **Finalizar treino** para ver o relatório: horário de início e fim de cada série, duração, descanso, recordes, tempo de cardio e uma estimativa de calorias.
- O relatório gera uma **imagem para Stories (1080×1920) ou Feed (1080×1350)**, com o tempo de treino e os exercícios feitos. Dá para salvar na galeria ou postar direto.
- O **Histórico** guarda os treinos finalizados.
- A tela fica acesa enquanto o app está aberto. Se o app fechar no meio, o treino continua de onde parou.

Para mudar os planos prontos ou a biblioteca de exercícios, edite `PLANS` e `LIB` em `app/src/main/assets/index.html`.

## Tecnologia
- **Java**: `MainActivity` com um WebView e uma ponte (`Android.*`) para vibrar, copiar, compartilhar e salvar a imagem na galeria.
- **HTML/CSS/JS**: toda a interface, os cronômetros e o relatório, em `app/src/main/assets/index.html`. Os dados ficam no `localStorage` do aparelho.
- **GitHub Actions**: `.github/workflows/build-apk.yml` compila o APK e publica em Releases.

Feito por [Paulo Vitor](https://www.linkedin.com/in/pvitu/).
