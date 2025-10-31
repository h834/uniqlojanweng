package androidx.fragment.app;

import androidx.fragment.app.c1;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1.e f3466a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1.e f3467b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3468c;

    public j(c1.e eVar, c1.e eVar2, boolean z10, w.b bVar) {
        this.f3466a = eVar;
        this.f3467b = eVar2;
        this.f3468c = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Fragment fragment = this.f3466a.f3380c;
        Fragment fragment2 = this.f3467b.f3380c;
        v0 v0Var = t0.f3581a;
        if (this.f3468c) {
            fragment2.getClass();
        } else {
            fragment.getClass();
        }
    }
}
