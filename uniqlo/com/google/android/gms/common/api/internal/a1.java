package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.d;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class a1 extends bc.d implements d.a, d.b {
    public static final ac.b h = ac.e.f448a;

    /* renamed from: a, reason: collision with root package name */
    public final Context f8507a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f8508b;

    /* renamed from: c, reason: collision with root package name */
    public final ac.b f8509c = h;

    /* renamed from: d, reason: collision with root package name */
    public final Set f8510d;

    /* renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.common.internal.e f8511e;

    /* renamed from: f, reason: collision with root package name */
    public ac.f f8512f;

    /* renamed from: g, reason: collision with root package name */
    public z0 f8513g;

    public a1(Context context, Handler handler, @NonNull com.google.android.gms.common.internal.e eVar) {
        this.f8507a = context;
        this.f8508b = handler;
        this.f8511e = eVar;
        this.f8510d = eVar.f8690b;
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final void H() {
        this.f8512f.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.e
    public final void b(int i10) {
        j0 j0Var = (j0) this.f8513g;
        g0 g0Var = (g0) j0Var.f8583f.f8541r.get(j0Var.f8579b);
        if (g0Var != null) {
            if (g0Var.f8561i) {
                g0Var.q(new fb.b(17));
            } else {
                g0Var.b(i10);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void c(@NonNull fb.b bVar) {
        ((j0) this.f8513g).b(bVar);
    }
}
