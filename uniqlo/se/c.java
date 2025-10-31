package se;

import af.g0;
import fg.a;
import h2.u0;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import se.h;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements h.c, a.InterfaceC0183a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f30726a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30727b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30728c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30729d;

    public /* synthetic */ c(Object obj, Object obj2, long j10, Object obj3) {
        this.f30727b = obj;
        this.f30728c = obj2;
        this.f30726a = j10;
        this.f30729d = obj3;
    }

    @Override // se.h.c
    public final ScheduledFuture a(h.a aVar) {
        g gVar = (g) this.f30727b;
        Runnable runnable = (Runnable) this.f30728c;
        TimeUnit timeUnit = (TimeUnit) this.f30729d;
        gVar.getClass();
        return gVar.f30744b.schedule(new u0(4, gVar, runnable, aVar), this.f30726a, timeUnit);
    }

    @Override // fg.a.InterfaceC0183a
    public final void f(fg.b bVar) {
        ((ue.a) bVar.get()).d((String) this.f30727b, (String) this.f30728c, this.f30726a, (g0) this.f30729d);
    }
}
