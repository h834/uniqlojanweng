package com.google.android.gms.common.api.internal;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class c1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.g f8522a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1 f8523b;

    public c1(f1 f1Var, com.google.android.gms.common.api.g gVar) {
        this.f8523b = f1Var;
        this.f8522a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.api.g gVar = this.f8522a;
        f1 f1Var = this.f8523b;
        try {
            try {
                BasePendingResult.zaa.set(Boolean.TRUE);
                f1Var.getClass();
                com.google.android.gms.common.internal.r.j(null);
                throw null;
            } catch (RuntimeException e10) {
                d1 d1Var = f1Var.f8552f;
                d1Var.sendMessage(d1Var.obtainMessage(1, e10));
                BasePendingResult.zaa.set(Boolean.FALSE);
                f1.e(gVar);
                com.google.android.gms.common.api.d dVar = (com.google.android.gms.common.api.d) f1Var.f8551e.get();
                if (dVar != null) {
                    dVar.e();
                }
            }
        } catch (Throwable th2) {
            BasePendingResult.zaa.set(Boolean.FALSE);
            f1.e(gVar);
            com.google.android.gms.common.api.d dVar2 = (com.google.android.gms.common.api.d) f1Var.f8551e.get();
            if (dVar2 != null) {
                dVar2.e();
            }
            throw th2;
        }
    }
}
