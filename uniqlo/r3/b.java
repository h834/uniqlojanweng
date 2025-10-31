package r3;

import b3.d0;
import b3.e0;
import d2.l;
import d2.y;

/* compiled from: IndexSeeker.java */
/* loaded from: classes.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final long f28968a;

    /* renamed from: b, reason: collision with root package name */
    public final l f28969b;

    /* renamed from: c, reason: collision with root package name */
    public final l f28970c;

    /* renamed from: d, reason: collision with root package name */
    public long f28971d;

    public b(long j10, long j11, long j12) {
        this.f28971d = j10;
        this.f28968a = j12;
        l lVar = new l(0);
        this.f28969b = lVar;
        l lVar2 = new l(0);
        this.f28970c = lVar2;
        lVar.a(0L);
        lVar2.a(j11);
    }

    public final boolean a(long j10) {
        l lVar = this.f28969b;
        if (j10 - lVar.b(lVar.f11327a - 1) < 100000) {
            return true;
        }
        return false;
    }

    @Override // r3.e
    public final long b(long j10) {
        return this.f28969b.b(y.c(this.f28970c, j10));
    }

    @Override // r3.e
    public final long d() {
        return this.f28968a;
    }

    @Override // b3.d0
    public final boolean e() {
        return true;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        l lVar = this.f28969b;
        int c10 = y.c(lVar, j10);
        long b9 = lVar.b(c10);
        l lVar2 = this.f28970c;
        e0 e0Var = new e0(b9, lVar2.b(c10));
        if (b9 != j10 && c10 != lVar.f11327a - 1) {
            int i10 = c10 + 1;
            return new d0.a(e0Var, new e0(lVar.b(i10), lVar2.b(i10)));
        }
        return new d0.a(e0Var, e0Var);
    }

    @Override // b3.d0
    public final long j() {
        return this.f28971d;
    }
}
