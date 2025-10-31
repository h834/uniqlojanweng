package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.b;
import com.google.android.gms.internal.base.zau;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class c0 implements b.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f8521a;

    public c0(f fVar) {
        this.f8521a = fVar;
    }

    @Override // com.google.android.gms.common.api.internal.b.a
    public final void a(boolean z10) {
        zau zauVar = this.f8521a.f8544v;
        zauVar.sendMessage(zauVar.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
