# FSOCIETY — projeto Android

Aplicativo Android simples que abre automaticamente um link público no navegador padrão quando a pessoa inicia o app.

## Configuração incluída
- Nome: FSOCIETY
- Link: https://www.youtube.com/watch?v=ZPItqZPiSp4
- Ação: abrir o navegador uma vez ao iniciar o aplicativo
- Botão: abrir o link novamente
- Permissões especiais: nenhuma

## Gerar o APK no Android Studio
1. Instale o Android Studio e o Android SDK (API 35).
2. Abra a pasta `FSOCIETY-Android` no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Selecione **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. O APK de depuração será criado em:
   `app/build/outputs/apk/debug/app-debug.apk`

Para distribuir publicamente, gere uma versão assinada em **Build > Generate Signed Bundle / APK** e proteja sua chave de assinatura.

## Observações
- O endereço está definido no código-fonte em `MainActivity.kt`.
- Para trocar o link, altere a variável `destination`.
- O Android pode mostrar uma tela de escolha de navegador se nenhum padrão estiver configurado.
- O app não instala nada silenciosamente, não oculta sua atividade e não controla outros aplicativos.

## Compilar automaticamente pelo GitHub (sem instalar Android Studio)
1. Crie um repositório no GitHub e envie todos os arquivos desta pasta.
2. Abra a aba **Actions** do repositório.
3. Selecione **Build FSOCIETY APK** e clique em **Run workflow** (ou aguarde o build após enviar para `main`).
4. Quando terminar com sucesso, abra a execução e baixe o artefato **FSOCIETY-debug-apk**.
5. Dentro do ZIP do artefato estará `app-debug.apk`, pronto para teste e instalação.

Esse workflow gera um APK de depuração. Para distribuição ampla, gere uma versão Release assinada com uma chave própria e guarde essa chave em segurança.
