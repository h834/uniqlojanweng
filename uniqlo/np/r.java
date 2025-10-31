package np;

import mp.d;
import np.q;

/* compiled from: ClientCallImpl.java */
/* loaded from: classes2.dex */
public final class r extends z {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mp.l0 f25248b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ mp.f0 f25249c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q.b f25250d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(q.b bVar, mp.l0 l0Var, mp.f0 f0Var) {
        super(q.this.f25221f);
        this.f25250d = bVar;
        this.f25248b = l0Var;
        this.f25249c = f0Var;
    }

    @Override // np.z
    public final void a() {
        aq.b.c();
        try {
            aq.c cVar = q.this.f25217b;
            aq.b.a();
            aq.a aVar = aq.b.f6223a;
            aVar.getClass();
            b();
            aVar.getClass();
        } catch (Throwable th2) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void b() {
        mp.l0 l0Var = this.f25248b;
        mp.f0 f0Var = this.f25249c;
        mp.l0 l0Var2 = this.f25250d.f25238b;
        if (l0Var2 != null) {
            f0Var = new mp.f0();
            l0Var = l0Var2;
        }
        q.this.f25225k = true;
        try {
            q.b bVar = this.f25250d;
            q qVar = q.this;
            d.a<RespT> aVar = bVar.f25237a;
            qVar.getClass();
            aVar.a(f0Var, l0Var);
            q.this.g();
            m mVar = q.this.f25220e;
            if (l0Var.f()) {
                mVar.f24997c.b();
            } else {
                mVar.f24998d.b();
            }
        } catch (Throwable th2) {
            q.this.g();
            m mVar2 = q.this.f25220e;
            if (l0Var.f()) {
                mVar2.f24997c.b();
            } else {
                mVar2.f24998d.b();
            }
            throw th2;
        }
    }
}
