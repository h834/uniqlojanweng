package com.google.android.recaptcha.internal;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.stetho.common.Utf8Charset;
import java.io.ByteArrayInputStream;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzgp extends WebViewClient {
    final /* synthetic */ zzgv zza;

    public zzgp(zzgv zzgvVar) {
        this.zza = zzgvVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(@NotNull WebView webView, @NotNull String str) {
        System.currentTimeMillis();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(@NotNull WebView webView, @NotNull String str) {
        zzgz zzgzVar;
        zzgzVar = this.zza.zzj;
        long zza = zzgzVar.zza(TimeUnit.MICROSECONDS);
        int i10 = zzbq.zza;
        zzbq.zza(zzbr.zzg.zza(), zza);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(@NotNull WebView webView, int i10, @NotNull String str, @NotNull String str2) {
        Map map;
        super.onReceivedError(webView, i10, str, str2);
        zzbh zzbhVar = zzbh.zzc;
        map = this.zza.zzh;
        zzbg zzbgVar = (zzbg) map.get(Integer.valueOf(i10));
        if (zzbgVar == null) {
            zzbgVar = zzbg.zzM;
        }
        zzbj zzbjVar = new zzbj(zzbhVar, zzbgVar, null);
        this.zza.zzu().hashCode();
        zzbjVar.getMessage();
        this.zza.zzu().h0(zzbjVar);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(@NotNull WebView webView, @NotNull String str) {
        Uri parse = Uri.parse(str);
        int i10 = zzdt.zza;
        Intrinsics.c(parse);
        if (zzdt.zzc(parse) && !zzdt.zza(parse)) {
            zzbj zzbjVar = new zzbj(zzbh.zzb, zzbg.zzQ, null);
            this.zza.zzu().hashCode();
            parse.toString();
            this.zza.zzu().h0(zzbjVar);
            return new WebResourceResponse("text/plain", Utf8Charset.NAME, new ByteArrayInputStream(new byte[0]));
        }
        return super.shouldInterceptRequest(webView, str);
    }
}
