package s0;

import l0.f;
import m0.e;
import mp.t;

/* compiled from: CallbackWithHandler.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f30232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30233b;

    public b(t tVar, int i10) {
        this.f30232a = tVar;
        this.f30233b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.e eVar = ((e.a) this.f30232a).D0;
        if (eVar != null) {
            eVar.c(this.f30233b);
        }
    }
}
