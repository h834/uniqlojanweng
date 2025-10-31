package com.google.android.gms.internal.p002firebaseauthapi;

import a0.a;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.common.internal.r;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzagn {
    public static long zza(String str) {
        zzagq zzb = zzb(str);
        return zzb.zza().longValue() - zzb.zzb().longValue();
    }

    @NonNull
    private static zzagq zzb(String str) {
        byte[] decode;
        r.f(str);
        List<String> zza = zzx.zza('.').zza((CharSequence) str);
        if (zza.size() >= 2) {
            String str2 = zza.get(1);
            try {
                if (str2 == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(str2, 11);
                }
                return zzagq.zza(new String(decode, Utf8Charset.NAME));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("Unable to decode token", e10);
            }
        }
        throw new RuntimeException(a.k("Invalid idToken ", str));
    }
}
