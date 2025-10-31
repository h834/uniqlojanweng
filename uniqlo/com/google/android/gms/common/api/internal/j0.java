package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.c;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class j0 implements c.InterfaceC0107c, z0 {

    /* renamed from: a, reason: collision with root package name */
    public final a.f f8578a;

    /* renamed from: b, reason: collision with root package name */
    public final a f8579b;

    /* renamed from: c, reason: collision with root package name */
    public com.google.android.gms.common.internal.k f8580c = null;

    /* renamed from: d, reason: collision with root package name */
    public Set f8581d = null;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8582e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f8583f;

    public j0(f fVar, a.f fVar2, a aVar) {
        this.f8583f = fVar;
        this.f8578a = fVar2;
        this.f8579b = aVar;
    }

    @Override // com.google.android.gms.common.internal.c.InterfaceC0107c
    public final void a(@NonNull fb.b bVar) {
        this.f8583f.f8544v.post(new i0(this, bVar));
    }

    public final void b(fb.b bVar) {
        g0 g0Var = (g0) this.f8583f.f8541r.get(this.f8579b);
        if (g0Var != null) {
            g0Var.q(bVar);
        }
    }
}
