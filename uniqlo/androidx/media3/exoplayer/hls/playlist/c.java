package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.g;
import java.util.List;
import java.util.Map;
import xd.n0;
import xd.t;
import xd.u;

/* compiled from: HlsMediaPlaylist.java */
/* loaded from: classes.dex */
public final class c extends o2.c {

    /* renamed from: d, reason: collision with root package name */
    public final int f4747d;

    /* renamed from: e, reason: collision with root package name */
    public final long f4748e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4749f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f4750g;
    public final long h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f4751i;

    /* renamed from: j, reason: collision with root package name */
    public final int f4752j;

    /* renamed from: k, reason: collision with root package name */
    public final long f4753k;

    /* renamed from: l, reason: collision with root package name */
    public final int f4754l;

    /* renamed from: m, reason: collision with root package name */
    public final long f4755m;

    /* renamed from: n, reason: collision with root package name */
    public final long f4756n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f4757o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f4758p;

    /* renamed from: q, reason: collision with root package name */
    public final g f4759q;

    /* renamed from: r, reason: collision with root package name */
    public final t f4760r;

    /* renamed from: s, reason: collision with root package name */
    public final t f4761s;

    /* renamed from: t, reason: collision with root package name */
    public final u f4762t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final e f4763v;

    /* compiled from: HlsMediaPlaylist.java */
    /* loaded from: classes.dex */
    public static final class a extends d {

        /* renamed from: t, reason: collision with root package name */
        public final boolean f4764t;
        public final boolean u;

        public a(String str, C0046c c0046c, long j10, int i10, long j11, g gVar, String str2, String str3, long j12, long j13, boolean z10, boolean z11, boolean z12) {
            super(str, c0046c, j10, i10, j11, gVar, str2, str3, j12, j13, z10);
            this.f4764t = z11;
            this.u = z12;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f4765a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4766b;

        /* renamed from: c, reason: collision with root package name */
        public final int f4767c;

        public b(Uri uri, long j10, int i10) {
            this.f4765a = uri;
            this.f4766b = j10;
            this.f4767c = i10;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* loaded from: classes.dex */
    public static class d implements Comparable<Long> {

        /* renamed from: a, reason: collision with root package name */
        public final String f4769a;

        /* renamed from: b, reason: collision with root package name */
        public final C0046c f4770b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4771c;

        /* renamed from: d, reason: collision with root package name */
        public final int f4772d;

        /* renamed from: e, reason: collision with root package name */
        public final long f4773e;

        /* renamed from: f, reason: collision with root package name */
        public final g f4774f;

        /* renamed from: i, reason: collision with root package name */
        public final String f4775i;

        /* renamed from: p, reason: collision with root package name */
        public final String f4776p;

        /* renamed from: q, reason: collision with root package name */
        public final long f4777q;

        /* renamed from: r, reason: collision with root package name */
        public final long f4778r;

        /* renamed from: s, reason: collision with root package name */
        public final boolean f4779s;

        public d(String str, C0046c c0046c, long j10, int i10, long j11, g gVar, String str2, String str3, long j12, long j13, boolean z10) {
            this.f4769a = str;
            this.f4770b = c0046c;
            this.f4771c = j10;
            this.f4772d = i10;
            this.f4773e = j11;
            this.f4774f = gVar;
            this.f4775i = str2;
            this.f4776p = str3;
            this.f4777q = j12;
            this.f4778r = j13;
            this.f4779s = z10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Long l10) {
            Long l11 = l10;
            long longValue = l11.longValue();
            long j10 = this.f4773e;
            if (j10 > longValue) {
                return 1;
            }
            if (j10 < l11.longValue()) {
                return -1;
            }
            return 0;
        }
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final long f4780a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f4781b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4782c;

        /* renamed from: d, reason: collision with root package name */
        public final long f4783d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f4784e;

        public e(long j10, boolean z10, long j11, long j12, boolean z11) {
            this.f4780a = j10;
            this.f4781b = z10;
            this.f4782c = j11;
            this.f4783d = j12;
            this.f4784e = z11;
        }
    }

    public c(int i10, String str, List<String> list, long j10, boolean z10, long j11, boolean z11, int i11, long j12, int i12, long j13, long j14, boolean z12, boolean z13, boolean z14, g gVar, List<C0046c> list2, List<a> list3, e eVar, Map<Uri, b> map) {
        super(str, list, z12);
        this.f4747d = i10;
        this.h = j11;
        this.f4750g = z10;
        this.f4751i = z11;
        this.f4752j = i11;
        this.f4753k = j12;
        this.f4754l = i12;
        this.f4755m = j13;
        this.f4756n = j14;
        this.f4757o = z13;
        this.f4758p = z14;
        this.f4759q = gVar;
        this.f4760r = t.q(list2);
        this.f4761s = t.q(list3);
        this.f4762t = u.d(map);
        if (!list3.isEmpty()) {
            a aVar = (a) aj.t.N(list3);
            this.u = aVar.f4773e + aVar.f4771c;
        } else if (!list2.isEmpty()) {
            C0046c c0046c = (C0046c) aj.t.N(list2);
            this.u = c0046c.f4773e + c0046c.f4771c;
        } else {
            this.u = 0L;
        }
        long j15 = -9223372036854775807L;
        if (j10 != -9223372036854775807L) {
            if (j10 >= 0) {
                j15 = Math.min(this.u, j10);
            } else {
                j15 = Math.max(0L, this.u + j10);
            }
        }
        this.f4748e = j15;
        this.f4749f = j10 >= 0;
        this.f4763v = eVar;
    }

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0046c extends d {

        /* renamed from: t, reason: collision with root package name */
        public final String f4768t;
        public final t u;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C0046c(long j10, long j11, String str, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j10, j11, false, n0.f35468e);
            t.b bVar = t.f35504b;
        }

        public C0046c(String str, C0046c c0046c, String str2, long j10, int i10, long j11, g gVar, String str3, String str4, long j12, long j13, boolean z10, List<a> list) {
            super(str, c0046c, j10, i10, j11, gVar, str3, str4, j12, j13, z10);
            this.f4768t = str2;
            this.u = t.q(list);
        }
    }

    @Override // r2.b
    public final o2.c a(List list) {
        return this;
    }
}
