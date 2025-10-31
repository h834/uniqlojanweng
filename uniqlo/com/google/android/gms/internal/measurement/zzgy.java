package com.google.android.gms.internal.measurement;

import a0.f;
import android.net.Uri;
import w.h;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class zzgy implements zzhh {
    private final h<String, h<String, String>> zza;

    public zzgy(h<String, h<String, String>> hVar) {
        this.zza = hVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0008, code lost:
    
        if (r3 != null) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019 A[RETURN] */
    @Override // com.google.android.gms.internal.measurement.zzhh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zza(Uri uri, String str, String str2, String str3) {
        h<String, String> hVar;
        if (uri != null) {
            str = uri.toString();
        }
        h<String, h<String, String>> hVar2 = this.zza;
        if (hVar2 != null) {
            hVar = hVar2.getOrDefault(str, null);
            if (hVar != null) {
                return null;
            }
            if (str2 != null) {
                str3 = f.h(str2, str3);
            }
            return hVar.getOrDefault(str3, null);
        }
        hVar = null;
        if (hVar != null) {
        }
    }
}
