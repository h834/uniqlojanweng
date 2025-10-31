package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class k0 extends a0 {

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.c f8587b;

    public k0(com.google.android.gms.common.api.c cVar) {
        this.f8587b = cVar;
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends a.b, R extends com.google.android.gms.common.api.g, T extends c<R, A>> T a(@NonNull T t7) {
        return (T) this.f8587b.doRead((com.google.android.gms.common.api.c) t7);
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends a.b, T extends c<? extends com.google.android.gms.common.api.g, A>> T b(@NonNull T t7) {
        return (T) this.f8587b.doWrite((com.google.android.gms.common.api.c) t7);
    }

    @Override // com.google.android.gms.common.api.d
    public final Looper c() {
        return this.f8587b.getLooper();
    }

    @Override // com.google.android.gms.common.api.d
    public final void d() {
    }

    @Override // com.google.android.gms.common.api.d
    public final void e() {
    }
}
