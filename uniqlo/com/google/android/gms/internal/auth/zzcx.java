package com.google.android.gms.internal.auth;

import a0.f;
import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class zzcx extends zzdc {
    public zzcx(zzcz zzczVar, String str, Double d5, boolean z10) {
        super(zzczVar, str, d5, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder o10 = f.o("Invalid double value for ", super.zzc(), ": ");
            o10.append((String) obj);
            Log.e("PhenotypeFlag", o10.toString());
            return null;
        }
    }
}
