package com.google.android.gms.common.api.internal;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class y extends p1 {

    /* renamed from: e, reason: collision with root package name */
    public final w.d f8662e;

    /* renamed from: f, reason: collision with root package name */
    public final f f8663f;

    public y(i iVar, f fVar, fb.e eVar) {
        super(iVar, eVar);
        this.f8662e = new w.d();
        this.f8663f = fVar;
        this.mLifecycleFragment.c("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onResume() {
        super.onResume();
        if (!this.f8662e.isEmpty()) {
            this.f8663f.a(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.p1, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        if (!this.f8662e.isEmpty()) {
            this.f8663f.a(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.p1, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        super.onStop();
        f fVar = this.f8663f;
        fVar.getClass();
        synchronized (f.f8531z) {
            if (fVar.f8542s == this) {
                fVar.f8542s = null;
                fVar.f8543t.clear();
            }
        }
    }
}
