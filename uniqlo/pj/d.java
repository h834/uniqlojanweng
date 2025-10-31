package pj;

import an.a0;
import an.f2;
import an.i1;
import dm.q;
import q8.w;
import wq.o;
import xm.i;
import xm.l;

/* compiled from: WithdrawalUseCaseImpl_Factory.java */
/* loaded from: classes2.dex */
public final class d implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27527a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f27528b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f27529c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f27530d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f27531e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f27532f;

    public /* synthetic */ d(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, int i10) {
        this.f27527a = i10;
        this.f27528b = dVar;
        this.f27529c = dVar2;
        this.f27530d = dVar3;
        this.f27531e = dVar4;
        this.f27532f = dVar5;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f27527a;
        wr.a aVar = this.f27532f;
        wr.a aVar2 = this.f27531e;
        wr.a aVar3 = this.f27530d;
        wr.a aVar4 = this.f27529c;
        wr.a aVar5 = this.f27528b;
        switch (i10) {
            case 0:
                return new c((o) aVar5.get(), (o) aVar4.get(), (i1) aVar3.get(), (m8.a) aVar2.get(), (q8.b) aVar.get());
            case 1:
                return new vk.c((o) aVar5.get(), (o) aVar4.get(), (i1) aVar3.get(), (f8.a) aVar2.get(), (w) aVar.get());
            case 2:
                return new q((dm.b) aVar5.get(), (hj.a) aVar4.get(), (a0) aVar3.get(), (f2) aVar2.get(), (o) aVar.get());
            default:
                l lVar = new l((cl.a) aVar5.get(), (i) aVar4.get(), (vk.b) aVar3.get());
                lVar.A = (y7.a) aVar.get();
                return lVar;
        }
    }
}
