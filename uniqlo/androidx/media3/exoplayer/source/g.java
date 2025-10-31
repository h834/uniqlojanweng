package androidx.media3.exoplayer.source;

import android.util.Pair;
import androidx.media3.common.t;
import androidx.media3.exoplayer.source.i;
import d2.y;

/* compiled from: MaskingMediaSource.java */
/* loaded from: classes.dex */
public final class g extends t {
    public boolean A;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f5048t;
    public final t.c u;

    /* renamed from: v, reason: collision with root package name */
    public final t.b f5049v;

    /* renamed from: w, reason: collision with root package name */
    public a f5050w;

    /* renamed from: x, reason: collision with root package name */
    public f f5051x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5052y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f5053z;

    /* compiled from: MaskingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class a extends t2.i {

        /* renamed from: e, reason: collision with root package name */
        public static final Object f5054e = new Object();

        /* renamed from: c, reason: collision with root package name */
        public final Object f5055c;

        /* renamed from: d, reason: collision with root package name */
        public final Object f5056d;

        public a(androidx.media3.common.t tVar, Object obj, Object obj2) {
            super(tVar);
            this.f5055c = obj;
            this.f5056d = obj2;
        }

        @Override // t2.i, androidx.media3.common.t
        public final int b(Object obj) {
            Object obj2;
            if (f5054e.equals(obj) && (obj2 = this.f5056d) != null) {
                obj = obj2;
            }
            return this.f31418b.b(obj);
        }

        @Override // t2.i, androidx.media3.common.t
        public final t.b f(int i10, t.b bVar, boolean z10) {
            this.f31418b.f(i10, bVar, z10);
            if (y.a(bVar.f4214b, this.f5056d) && z10) {
                bVar.f4214b = f5054e;
            }
            return bVar;
        }

        @Override // t2.i, androidx.media3.common.t
        public final Object l(int i10) {
            Object l10 = this.f31418b.l(i10);
            if (y.a(l10, this.f5056d)) {
                return f5054e;
            }
            return l10;
        }

        @Override // t2.i, androidx.media3.common.t
        public final t.c n(int i10, t.c cVar, long j10) {
            this.f31418b.n(i10, cVar, j10);
            if (y.a(cVar.f4221a, this.f5055c)) {
                cVar.f4221a = t.c.f4220z;
            }
            return cVar;
        }
    }

    /* compiled from: MaskingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b extends androidx.media3.common.t {

        /* renamed from: b, reason: collision with root package name */
        public final androidx.media3.common.k f5057b;

        public b(androidx.media3.common.k kVar) {
            this.f5057b = kVar;
        }

        @Override // androidx.media3.common.t
        public final int b(Object obj) {
            if (obj == a.f5054e) {
                return 0;
            }
            return -1;
        }

        @Override // androidx.media3.common.t
        public final t.b f(int i10, t.b bVar, boolean z10) {
            Integer num;
            Object obj = null;
            if (z10) {
                num = 0;
            } else {
                num = null;
            }
            if (z10) {
                obj = a.f5054e;
            }
            bVar.h(num, obj, 0, -9223372036854775807L, 0L, androidx.media3.common.a.f3872i, true);
            return bVar;
        }

        @Override // androidx.media3.common.t
        public final int h() {
            return 1;
        }

        @Override // androidx.media3.common.t
        public final Object l(int i10) {
            return a.f5054e;
        }

        @Override // androidx.media3.common.t
        public final t.c n(int i10, t.c cVar, long j10) {
            cVar.b(t.c.f4220z, this.f5057b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f4232t = true;
            return cVar;
        }

        @Override // androidx.media3.common.t
        public final int o() {
            return 1;
        }
    }

    public g(i iVar, boolean z10) {
        super(iVar);
        boolean z11;
        if (z10 && iVar.i()) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f5048t = z11;
        this.u = new t.c();
        this.f5049v = new t.b();
        androidx.media3.common.t j10 = iVar.j();
        if (j10 != null) {
            this.f5050w = new a(j10, null, null);
            this.A = true;
        } else {
            this.f5050w = new a(new b(iVar.g()), t.c.f4220z, a.f5054e);
        }
    }

    @Override // androidx.media3.exoplayer.source.t
    public final i.b C(i.b bVar) {
        Object obj = bVar.f156a;
        Object obj2 = this.f5050w.f5056d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = a.f5054e;
        }
        return bVar.b(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c8  */
    @Override // androidx.media3.exoplayer.source.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(androidx.media3.common.t tVar) {
        long j10;
        a aVar;
        f fVar;
        i.b b9;
        a aVar2;
        if (this.f5053z) {
            a aVar3 = this.f5050w;
            this.f5050w = new a(tVar, aVar3.f5055c, aVar3.f5056d);
            f fVar2 = this.f5051x;
            if (fVar2 != null) {
                G(fVar2.f5047i);
            }
        } else if (tVar.p()) {
            if (this.A) {
                a aVar4 = this.f5050w;
                aVar2 = new a(tVar, aVar4.f5055c, aVar4.f5056d);
            } else {
                aVar2 = new a(tVar, t.c.f4220z, a.f5054e);
            }
            this.f5050w = aVar2;
        } else {
            t.c cVar = this.u;
            tVar.m(0, cVar);
            long j11 = cVar.u;
            Object obj = cVar.f4221a;
            f fVar3 = this.f5051x;
            if (fVar3 != null) {
                a aVar5 = this.f5050w;
                Object obj2 = fVar3.f5041a.f156a;
                t.b bVar = this.f5049v;
                aVar5.g(obj2, bVar);
                long j12 = bVar.f4217e + fVar3.f5042b;
                if (j12 != this.f5050w.m(0, cVar).u) {
                    j10 = j12;
                    Pair<Object, Long> i10 = tVar.i(this.u, this.f5049v, 0, j10);
                    Object obj3 = i10.first;
                    long longValue = ((Long) i10.second).longValue();
                    if (!this.A) {
                        a aVar6 = this.f5050w;
                        aVar = new a(tVar, aVar6.f5055c, aVar6.f5056d);
                    } else {
                        aVar = new a(tVar, obj, obj3);
                    }
                    this.f5050w = aVar;
                    fVar = this.f5051x;
                    if (fVar != null) {
                        G(longValue);
                        i.b bVar2 = fVar.f5041a;
                        Object obj4 = bVar2.f156a;
                        if (this.f5050w.f5056d != null && obj4.equals(a.f5054e)) {
                            obj4 = this.f5050w.f5056d;
                        }
                        b9 = bVar2.b(obj4);
                        this.A = true;
                        this.f5053z = true;
                        u(this.f5050w);
                        if (b9 == null) {
                            f fVar4 = this.f5051x;
                            fVar4.getClass();
                            fVar4.i(b9);
                            return;
                        }
                        return;
                    }
                }
            }
            j10 = j11;
            Pair<Object, Long> i102 = tVar.i(this.u, this.f5049v, 0, j10);
            Object obj32 = i102.first;
            long longValue2 = ((Long) i102.second).longValue();
            if (!this.A) {
            }
            this.f5050w = aVar;
            fVar = this.f5051x;
            if (fVar != null) {
            }
        }
        b9 = null;
        this.A = true;
        this.f5053z = true;
        u(this.f5050w);
        if (b9 == null) {
        }
    }

    @Override // androidx.media3.exoplayer.source.t
    public final void E() {
        if (!this.f5048t) {
            this.f5052y = true;
            B(null, this.f5201s);
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final f c(i.b bVar, x2.b bVar2, long j10) {
        boolean z10;
        f fVar = new f(bVar, bVar2, j10);
        if (fVar.f5044d == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        i iVar = this.f5201s;
        fVar.f5044d = iVar;
        if (this.f5053z) {
            Object obj = this.f5050w.f5056d;
            Object obj2 = bVar.f156a;
            if (obj != null && obj2.equals(a.f5054e)) {
                obj2 = this.f5050w.f5056d;
            }
            fVar.i(bVar.b(obj2));
        } else {
            this.f5051x = fVar;
            if (!this.f5052y) {
                this.f5052y = true;
                B(null, iVar);
            }
        }
        return fVar;
    }

    public final void G(long j10) {
        f fVar = this.f5051x;
        int b9 = this.f5050w.b(fVar.f5041a.f156a);
        if (b9 == -1) {
            return;
        }
        a aVar = this.f5050w;
        t.b bVar = this.f5049v;
        aVar.f(b9, bVar, false);
        long j11 = bVar.f4216d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        fVar.f5047i = j10;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(h hVar) {
        ((f) hVar).k();
        if (hVar == this.f5051x) {
            this.f5051x = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public final void w() {
        this.f5053z = false;
        this.f5052y = false;
        super.w();
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.i
    public final void h() {
    }
}
