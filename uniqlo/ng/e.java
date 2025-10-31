package ng;

import an.a0;
import an.i1;
import c8.i;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import fe.f;
import q8.w;
import wq.o;
import xk.j;
import yj.h;

/* compiled from: FirebasePerformance_Factory.java */
/* loaded from: classes2.dex */
public final class e implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24423a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f24424b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f24425c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f24426d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f24427e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f24428f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f24429g;
    public final wr.a h;

    public /* synthetic */ e(lp.b bVar, lp.b bVar2, lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, int i10) {
        this.f24423a = i10;
        this.f24424b = bVar;
        this.f24425c = bVar2;
        this.f24426d = dVar;
        this.f24427e = dVar2;
        this.f24428f = dVar3;
        this.f24429g = dVar4;
        this.h = dVar5;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f24423a;
        wr.a aVar = this.h;
        wr.a aVar2 = this.f24429g;
        wr.a aVar3 = this.f24428f;
        wr.a aVar4 = this.f24427e;
        wr.a aVar5 = this.f24426d;
        wr.a aVar6 = this.f24425c;
        wr.a aVar7 = this.f24424b;
        switch (i10) {
            case 0:
                return new c((f) aVar7.get(), (fg.b) aVar6.get(), (gg.c) aVar5.get(), (fg.b) aVar4.get(), (RemoteConfigManager) aVar3.get(), (pg.a) aVar2.get(), (SessionManager) aVar.get());
            case 1:
                return new h((o) aVar7.get(), (o) aVar6.get(), (i1) aVar5.get(), (p7.a) aVar4.get(), (q8.b) aVar3.get(), (w) aVar2.get(), (hj.b) aVar.get());
            case 2:
                return new mk.e((o) aVar7.get(), (o) aVar6.get(), (i1) aVar5.get(), (i) aVar4.get(), (h8.a) aVar3.get(), (w) aVar2.get(), (hj.b) aVar.get());
            default:
                return new j((o) aVar7.get(), (o) aVar6.get(), (mk.c) aVar5.get(), (hj.j) aVar4.get(), (hj.a) aVar3.get(), (a0) aVar2.get(), (xk.a) aVar.get());
        }
    }
}
