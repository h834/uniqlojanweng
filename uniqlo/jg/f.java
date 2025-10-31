package jg;

import androidx.annotation.NonNull;

/* compiled from: TokenResult.java */
/* loaded from: classes2.dex */
public abstract class f {

    /* compiled from: TokenResult.java */
    /* loaded from: classes2.dex */
    public enum a {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    public abstract a a();

    public abstract String b();

    @NonNull
    public abstract long c();
}
