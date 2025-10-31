package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import ws.g0;
import ws.h;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzed {

    @NotNull
    private final WebView zza;

    @NotNull
    private final g0 zzb;

    public zzed(@NotNull WebView webView, @NotNull g0 g0Var) {
        this.zza = webView;
        this.zzb = g0Var;
    }

    public final void zzb(@NotNull String str, @NotNull String... strArr) {
        h.c(this.zzb, null, new zzec((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3);
    }
}
