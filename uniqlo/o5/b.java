package o5;

import h5.r;
import h5.r0;
import l5.h;
import p5.s;
import p5.v;

/* compiled from: SystemForegroundDispatcher.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25584a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.foreground.a f25585b;

    public b(androidx.work.impl.foreground.a aVar, String str) {
        this.f25585b = aVar;
        this.f25584a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar;
        r rVar = this.f25585b.f6072a.f15497f;
        String str = this.f25584a;
        synchronized (rVar.f15527k) {
            r0 c10 = rVar.c(str);
            if (c10 != null) {
                sVar = c10.f15531c;
            } else {
                sVar = null;
            }
        }
        if (sVar != null && sVar.b()) {
            synchronized (this.f25585b.f6074c) {
                this.f25585b.f6077f.put(v.a(sVar), sVar);
                androidx.work.impl.foreground.a aVar = this.f25585b;
                this.f25585b.f6078i.put(v.a(sVar), h.a(aVar.f6079p, sVar, aVar.f6073b.a(), this.f25585b));
            }
        }
    }
}
