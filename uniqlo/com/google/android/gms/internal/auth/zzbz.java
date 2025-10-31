package com.google.android.gms.internal.auth;

import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import java.io.UnsupportedEncodingException;
import kb.b;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public abstract class zzbz extends b {
    @Override // kb.b
    public final byte[] toByteArray() {
        try {
            return toString().getBytes(Utf8Charset.NAME);
        } catch (UnsupportedEncodingException e10) {
            Log.e("AUTH", "Error serializing object.", e10);
            return null;
        }
    }
}
