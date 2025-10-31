package t2;

import android.net.Uri;
import androidx.media3.common.k;
import androidx.media3.common.t;

/* compiled from: SinglePeriodTimeline.java */
/* loaded from: classes.dex */
public final class q extends t {

    /* renamed from: w, reason: collision with root package name */
    public static final Object f31446w = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final long f31447b;

    /* renamed from: c, reason: collision with root package name */
    public final long f31448c;

    /* renamed from: d, reason: collision with root package name */
    public final long f31449d;

    /* renamed from: e, reason: collision with root package name */
    public final long f31450e;

    /* renamed from: f, reason: collision with root package name */
    public final long f31451f;

    /* renamed from: i, reason: collision with root package name */
    public final long f31452i;

    /* renamed from: p, reason: collision with root package name */
    public final long f31453p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f31454q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f31455r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f31456s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f31457t;
    public final androidx.media3.common.k u;

    /* renamed from: v, reason: collision with root package name */
    public final k.e f31458v;

    static {
        k.a aVar = new k.a();
        aVar.f4020a = "SinglePeriodTimeline";
        aVar.f4021b = Uri.EMPTY;
        aVar.a();
    }

    public q(long j10, boolean z10, boolean z11, androidx.media3.common.k kVar) {
        this(j10, j10, 0L, 0L, z10, false, z11, null, kVar);
    }

    @Override // androidx.media3.common.t
    public final int b(Object obj) {
        if (f31446w.equals(obj)) {
            return 0;
        }
        return -1;
    }

    @Override // androidx.media3.common.t
    public final t.b f(int i10, t.b bVar, boolean z10) {
        Object obj;
        ac.g.e(i10, 1);
        if (z10) {
            obj = f31446w;
        } else {
            obj = null;
        }
        long j10 = this.f31450e;
        long j11 = -this.f31452i;
        bVar.getClass();
        bVar.h(null, obj, 0, j10, j11, androidx.media3.common.a.f3872i, false);
        return bVar;
    }

    @Override // androidx.media3.common.t
    public final int h() {
        return 1;
    }

    @Override // androidx.media3.common.t
    public final Object l(int i10) {
        ac.g.e(i10, 1);
        return f31446w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1 > r3) goto L13;
     */
    @Override // androidx.media3.common.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t.c n(int i10, t.c cVar, long j10) {
        long j11;
        ac.g.e(i10, 1);
        boolean z10 = this.f31455r;
        long j12 = this.f31453p;
        if (z10 && !this.f31456s && j10 != 0) {
            long j13 = this.f31451f;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
            }
            j11 = -9223372036854775807L;
            cVar.b(t.c.f4220z, this.u, this.f31457t, this.f31447b, this.f31448c, this.f31449d, this.f31454q, z10, this.f31458v, j11, this.f31451f, 0, 0, this.f31452i);
            return cVar;
        }
        j11 = j12;
        cVar.b(t.c.f4220z, this.u, this.f31457t, this.f31447b, this.f31448c, this.f31449d, this.f31454q, z10, this.f31458v, j11, this.f31451f, 0, 0, this.f31452i);
        return cVar;
    }

    @Override // androidx.media3.common.t
    public final int o() {
        return 1;
    }

    public q(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, androidx.media3.exoplayer.smoothstreaming.manifest.a aVar, androidx.media3.common.k kVar) {
        this(-9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, aVar, kVar, z12 ? kVar.f4016c : null);
    }

    public q(long j10, long j11, long j12, long j13, long j14, long j15, boolean z10, boolean z11, boolean z12, Object obj, androidx.media3.common.k kVar, k.e eVar) {
        this.f31447b = j10;
        this.f31448c = j11;
        this.f31449d = -9223372036854775807L;
        this.f31450e = j12;
        this.f31451f = j13;
        this.f31452i = j14;
        this.f31453p = j15;
        this.f31454q = z10;
        this.f31455r = z11;
        this.f31456s = z12;
        this.f31457t = obj;
        kVar.getClass();
        this.u = kVar;
        this.f31458v = eVar;
    }
}
