package mp;

import mp.o0;
import tp.i;

/* compiled from: SynchronizationContext.java */
/* loaded from: classes2.dex */
public final class n0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0.a f23523a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f23524b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f23525c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f23526d;

    public n0(o0 o0Var, o0.a aVar, i.d dVar, long j10) {
        this.f23526d = o0Var;
        this.f23523a = aVar;
        this.f23524b = dVar;
        this.f23525c = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23526d.execute(this.f23523a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f23524b.toString());
        sb2.append("(scheduled in SynchronizationContext with delay of ");
        return a2.p.j(sb2, this.f23525c, ")");
    }
}
