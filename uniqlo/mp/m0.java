package mp;

import mp.o0;

/* compiled from: SynchronizationContext.java */
/* loaded from: classes2.dex */
public final class m0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0.a f23517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f23518b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f23519c;

    public m0(o0 o0Var, o0.a aVar, Runnable runnable) {
        this.f23519c = o0Var;
        this.f23517a = aVar;
        this.f23518b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23519c.execute(this.f23517a);
    }

    public final String toString() {
        return this.f23518b.toString() + "(scheduled in SynchronizationContext)";
    }
}
