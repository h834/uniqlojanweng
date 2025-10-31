package g3;

import b3.d0;
import b3.e0;
import b3.f0;
import b3.p;

/* compiled from: StartOffsetExtractorOutput.java */
/* loaded from: classes.dex */
public final class d implements p {

    /* renamed from: a, reason: collision with root package name */
    public final long f14587a;

    /* renamed from: b, reason: collision with root package name */
    public final p f14588b;

    /* compiled from: StartOffsetExtractorOutput.java */
    /* loaded from: classes.dex */
    public class a implements d0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d0 f14589a;

        public a(d0 d0Var) {
            this.f14589a = d0Var;
        }

        @Override // b3.d0
        public final boolean e() {
            return this.f14589a.e();
        }

        @Override // b3.d0
        public final d0.a i(long j10) {
            d0.a i10 = this.f14589a.i(j10);
            e0 e0Var = i10.f6440a;
            long j11 = e0Var.f6467a;
            long j12 = e0Var.f6468b;
            long j13 = d.this.f14587a;
            e0 e0Var2 = new e0(j11, j12 + j13);
            e0 e0Var3 = i10.f6441b;
            return new d0.a(e0Var2, new e0(e0Var3.f6467a, e0Var3.f6468b + j13));
        }

        @Override // b3.d0
        public final long j() {
            return this.f14589a.j();
        }
    }

    public d(long j10, p pVar) {
        this.f14587a = j10;
        this.f14588b = pVar;
    }

    @Override // b3.p
    public final void l(d0 d0Var) {
        this.f14588b.l(new a(d0Var));
    }

    @Override // b3.p
    public final void o() {
        this.f14588b.o();
    }

    @Override // b3.p
    public final f0 t(int i10, int i11) {
        return this.f14588b.t(i10, i11);
    }
}
