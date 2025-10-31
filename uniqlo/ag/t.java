package ag;

import hq.a;

/* compiled from: ImpressionStorageClient.java */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: c, reason: collision with root package name */
    public static final rh.b f954c = rh.b.I();

    /* renamed from: a, reason: collision with root package name */
    public final j0 f955a;

    /* renamed from: b, reason: collision with root package name */
    public bq.i<rh.b> f956b = bq.i.c();

    public t(j0 j0Var) {
        this.f955a = j0Var;
    }

    public final bq.i<rh.b> a() {
        bq.i<rh.b> iVar = this.f956b;
        mq.i a10 = this.f955a.a(rh.b.L());
        fq.b bVar = new fq.b() { // from class: ag.r
            @Override // fq.b
            public final void accept(Object obj) {
                t tVar = t.this;
                tVar.getClass();
                tVar.f956b = bq.i.e((rh.b) obj);
            }
        };
        a.c cVar = hq.a.f16138d;
        return new mq.q(iVar.h(new mq.q(a10, bVar, cVar)), cVar, new a1.d(this, 2));
    }
}
