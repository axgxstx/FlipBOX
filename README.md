# 🎵 FlipBOX

O **FlipBOX** é um app Android nativo (Kotlin) desenvolvido para ajudar a sair da sua bolha de recomendação musical. 

A ideia é bem direta: você tem uma interface imersiva com um carrossel de gêneros. Escolheu o estilo, o sistema bate lá na API global do Last.FM e sorteia um álbum incrível, do nada, pra sua playlist. Para não ficar só na vitrine, implementei atalhos para você já abrir a recomendação direto no Spotify ou YouTube Music e dar o play na hora.

---

## ✨ O que tem no app?

* **Sorteio e Curadoria:** Consumo assíncrono da API do Last.FM para buscar álbuns e capas com base em tags de estilos musicais.
* **Ouvir na Hora (Deep Linking):** Em vez de colocar sistemas de login complexos, usei Intents Implícitas. O app monta a URL de pesquisa segura (UTF-8) e joga o álbum direto para o app do **Spotify** ou **YouTube Music** que já está no seu celular.
* **Histórico Salvo Localmente:** Gostou do que saiu? O app salva o histórico do que foi sorteado. Tudo funciona offline dentro do armazenamento local do celular (Sandbox), mantendo a privacidade.
---

## 🛠️ Tecnologias que usei

Separei a arquitetura para ficar fácil de dar manutenção, dividindo as responsabilidades de visualização, consumo de rede e persistência de dados.

* **Linguagem:** Kotlin.
* **Rede:** [Retrofit2](https://square.github.io/retrofit/) + [Gson](https://github.com/google/gson) para gerenciar as chamadas e ler o JSON da API.
* **Imagens:** [Glide](https://github.com/bumptech/glide) para baixar e fazer o cache das capas em segundo plano.
* **Armazenamento:** `SharedPreferences` para manter o histórico salvo.
* **Componentes:** ConstraintLayout, RecyclerView e ViewPager2 para o carrossel infinito.

---

## 🔒 Segurança

Em vez de deixar a chave solta no código, ela é injetada na hora de compilar usando o `BuildConfig`, puxando o valor direto de um arquivo `local.properties` que fica invisível pro GitHub.
