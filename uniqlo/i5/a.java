package i5;

import g5.l;
import p5.s;

/* compiled from: DelayedWorkTracker.java */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f16874a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f16875b;

    public a(b bVar, s sVar) {
        this.f16875b = bVar;
        this.f16874a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l d5 = l.d();
        String str = b.f16876e;
        StringBuilder sb2 = new StringBuilder("Scheduling work ");
        s sVar = this.f16874a;
        sb2.append(sVar.f27069a);
        d5.a(str, sb2.toString());
        this.f16875b.f16877a.d(sVar);
    }
}
