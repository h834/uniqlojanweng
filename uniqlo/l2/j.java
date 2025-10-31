package l2;

import android.net.Uri;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l2.k;
import xd.t;

/* compiled from: Representation.java */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.common.i f22103a;

    /* renamed from: b, reason: collision with root package name */
    public final t<l2.b> f22104b;

    /* renamed from: c, reason: collision with root package name */
    public final long f22105c;

    /* renamed from: d, reason: collision with root package name */
    public final List<e> f22106d;

    /* renamed from: e, reason: collision with root package name */
    public final List<e> f22107e;

    /* renamed from: f, reason: collision with root package name */
    public final List<e> f22108f;

    /* renamed from: i, reason: collision with root package name */
    public final i f22109i;

    /* compiled from: Representation.java */
    /* loaded from: classes.dex */
    public static class b extends j {

        /* renamed from: p, reason: collision with root package name */
        public final String f22111p;

        /* renamed from: q, reason: collision with root package name */
        public final i f22112q;

        /* renamed from: r, reason: collision with root package name */
        public final m f22113r;

        /* JADX WARN: Multi-variable type inference failed */
        public b(long j10, androidx.media3.common.i iVar, t tVar, k.e eVar, ArrayList arrayList, List list, List list2) {
            super(iVar, tVar, eVar, arrayList, list, list2);
            i iVar2;
            Uri.parse(((l2.b) tVar.get(0)).f22054a);
            long j11 = eVar.f22129e;
            if (j11 <= 0) {
                iVar2 = null;
            } else {
                iVar2 = new i(eVar.f22128d, j11, null);
            }
            this.f22112q = iVar2;
            this.f22111p = null;
            this.f22113r = iVar2 == null ? new m(new i(0L, -1L, null)) : null;
        }

        @Override // l2.j
        public final String a() {
            return this.f22111p;
        }

        @Override // l2.j
        public final k2.c d() {
            return this.f22113r;
        }

        @Override // l2.j
        public final i m() {
            return this.f22112q;
        }
    }

    public j() {
        throw null;
    }

    public j(androidx.media3.common.i iVar, t tVar, k kVar, ArrayList arrayList, List list, List list2) {
        ac.g.c(!tVar.isEmpty());
        this.f22103a = iVar;
        this.f22104b = t.q(tVar);
        this.f22106d = Collections.unmodifiableList(arrayList);
        this.f22107e = list;
        this.f22108f = list2;
        this.f22109i = kVar.a(this);
        this.f22105c = y.Q(kVar.f22116c, 1000000L, kVar.f22115b);
    }

    public abstract String a();

    public abstract k2.c d();

    public abstract i m();

    /* compiled from: Representation.java */
    /* loaded from: classes.dex */
    public static class a extends j implements k2.c {

        /* renamed from: p, reason: collision with root package name */
        public final k.a f22110p;

        public a(long j10, androidx.media3.common.i iVar, t tVar, k.a aVar, ArrayList arrayList, List list, List list2) {
            super(iVar, tVar, aVar, arrayList, list, list2);
            this.f22110p = aVar;
        }

        @Override // l2.j
        public final String a() {
            return null;
        }

        @Override // k2.c
        public final long b(long j10) {
            return this.f22110p.g(j10);
        }

        @Override // k2.c
        public final long c(long j10, long j11) {
            return this.f22110p.e(j10, j11);
        }

        @Override // k2.c
        public final long e(long j10, long j11) {
            return this.f22110p.c(j10, j11);
        }

        @Override // k2.c
        public final long f(long j10, long j11) {
            k.a aVar = this.f22110p;
            if (aVar.f22119f != null) {
                return -9223372036854775807L;
            }
            long b9 = aVar.b(j10, j11) + aVar.c(j10, j11);
            return (aVar.e(b9, j10) + aVar.g(b9)) - aVar.f22121i;
        }

        @Override // k2.c
        public final i g(long j10) {
            return this.f22110p.h(j10, this);
        }

        @Override // k2.c
        public final long h(long j10, long j11) {
            return this.f22110p.f(j10, j11);
        }

        @Override // k2.c
        public final boolean i() {
            return this.f22110p.i();
        }

        @Override // k2.c
        public final long j() {
            return this.f22110p.f22117d;
        }

        @Override // k2.c
        public final long k(long j10) {
            return this.f22110p.d(j10);
        }

        @Override // k2.c
        public final long l(long j10, long j11) {
            return this.f22110p.b(j10, j11);
        }

        @Override // l2.j
        public final i m() {
            return null;
        }

        @Override // l2.j
        public final k2.c d() {
            return this;
        }
    }
}
