package com.pvitu.treino;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

/**
 * Tela única do app: um WebView que carrega a interface em assets/index.html.
 * A classe Ponte expõe ao JavaScript o que só o Android faz: vibrar,
 * copiar, compartilhar texto e salvar/compartilhar a imagem do treino.
 */
public class MainActivity extends Activity {

    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Mantém a tela acesa enquanto o app está aberto (para acompanhar o cronômetro).
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);          // localStorage guarda o treino em andamento e o histórico
        s.setMediaPlaybackRequiresUserGesture(false);
        web.setWebViewClient(new WebViewClient());
        web.setWebChromeClient(new WebChromeClient()); // habilita alert() e confirm()
        web.addJavascriptInterface(new Ponte(this), "Android");
        web.loadUrl("file:///android_asset/index.html");
        setContentView(web);
    }

    @Override
    public void onBackPressed() {
        // Pergunta à página se ela quer tratar o "voltar" (fechar relatório ou exercício).
        web.evaluateJavascript("window.onAndroidBack && window.onAndroidBack()", value -> {
            if (!"true".equals(value)) MainActivity.super.onBackPressed();
        });
    }

    /** Métodos chamados pelo JavaScript como Android.nomeDoMetodo(...). */
    public static class Ponte {
        private final Activity act;

        Ponte(Activity act) { this.act = act; }

        @JavascriptInterface
        public void vibrate(int ms) {
            Vibrator v = (Vibrator) act.getSystemService(Context.VIBRATOR_SERVICE);
            if (v == null) return;
            if (Build.VERSION.SDK_INT >= 26) v.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE));
            else v.vibrate(ms);
        }

        @JavascriptInterface
        public void copy(String text) {
            act.runOnUiThread(() -> {
                ClipboardManager cm = (ClipboardManager) act.getSystemService(Context.CLIPBOARD_SERVICE);
                cm.setPrimaryClip(ClipData.newPlainText("Relatório de treino", text));
                Toast.makeText(act, "Relatório copiado", Toast.LENGTH_SHORT).show();
            });
        }

        @JavascriptInterface
        public void share(String text) {
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_TEXT, text);
            act.startActivity(Intent.createChooser(i, "Compartilhar relatório"));
        }

        /** Salva a imagem PNG (em base64) na galeria, em Imagens/Treino. */
        @JavascriptInterface
        public void saveImage(String base64, String fileName) {
            try {
                byte[] png = Base64.decode(base64, Base64.DEFAULT);
                if (Build.VERSION.SDK_INT >= 29) {
                    ContentValues cv = new ContentValues();
                    cv.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
                    cv.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
                    cv.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/Treino");
                    Uri uri = act.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, cv);
                    try (OutputStream os = act.getContentResolver().openOutputStream(uri)) { os.write(png); }
                } else {
                    // Android 9 ou anterior: sem permissão de armazenamento, abre o compartilhar
                    // (dá para escolher "Salvar na galeria", Google Fotos ou o próprio Instagram).
                    shareImage(base64, fileName);
                    return;
                }
                toast("Imagem salva em Imagens/Treino");
            } catch (Exception e) {
                toast("Não foi possível salvar: " + e.getMessage());
            }
        }

        /** Abre o menu de compartilhar com a imagem (Instagram, WhatsApp...). */
        @JavascriptInterface
        public void shareImage(String base64, String fileName) {
            try {
                File dir = new File(act.getCacheDir(), "share");
                dir.mkdirs();
                File f = new File(dir, fileName);
                try (FileOutputStream fos = new FileOutputStream(f)) { fos.write(Base64.decode(base64, Base64.DEFAULT)); }
                Uri uri = FileProvider.getUriForFile(act, act.getPackageName() + ".fileprovider", f);
                Intent i = new Intent(Intent.ACTION_SEND);
                i.setType("image/png");
                i.putExtra(Intent.EXTRA_STREAM, uri);
                i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                act.startActivity(Intent.createChooser(i, "Postar treino"));
            } catch (Exception e) {
                toast("Não foi possível compartilhar: " + e.getMessage());
            }
        }

        private void toast(String msg) {
            act.runOnUiThread(() -> Toast.makeText(act, msg, Toast.LENGTH_LONG).show());
        }
    }
}
