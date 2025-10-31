package n6;

import n6.c;

/* compiled from: ActiveResources.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f24109a;

    public b(c cVar) {
        this.f24109a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.f24109a;
        cVar.getClass();
        while (true) {
            try {
                cVar.b((c.a) cVar.f24112c.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
