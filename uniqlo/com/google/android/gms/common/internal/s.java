package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    public static s f8784b;

    /* renamed from: c, reason: collision with root package name */
    public static final t f8785c = new t(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public t f8786a;

    @NonNull
    public static synchronized s a() {
        s sVar;
        synchronized (s.class) {
            if (f8784b == null) {
                f8784b = new s();
            }
            sVar = f8784b;
        }
        return sVar;
    }
}
