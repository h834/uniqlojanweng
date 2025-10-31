package androidx.media3.exoplayer.hls.playlist;

import ac.g;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.c;
import androidx.media3.exoplayer.hls.playlist.d;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import com.google.android.gms.common.api.a;
import d2.y;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import n2.h;
import xd.o0;
import xd.t;

/* compiled from: DefaultHlsPlaylistTracker.java */
/* loaded from: classes.dex */
public final class a implements HlsPlaylistTracker, Loader.a<androidx.media3.exoplayer.upstream.c<o2.c>> {

    /* renamed from: w, reason: collision with root package name */
    public static final a2.d f4721w = new a2.d(9);

    /* renamed from: a, reason: collision with root package name */
    public final h f4722a;

    /* renamed from: b, reason: collision with root package name */
    public final o2.d f4723b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f4724c;

    /* renamed from: f, reason: collision with root package name */
    public j.a f4727f;

    /* renamed from: i, reason: collision with root package name */
    public Loader f4728i;

    /* renamed from: p, reason: collision with root package name */
    public Handler f4729p;

    /* renamed from: q, reason: collision with root package name */
    public HlsPlaylistTracker.b f4730q;

    /* renamed from: r, reason: collision with root package name */
    public d f4731r;

    /* renamed from: s, reason: collision with root package name */
    public Uri f4732s;

    /* renamed from: t, reason: collision with root package name */
    public c f4733t;
    public boolean u;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList<HlsPlaylistTracker.a> f4726e = new CopyOnWriteArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap<Uri, b> f4725d = new HashMap<>();

    /* renamed from: v, reason: collision with root package name */
    public long f4734v = -9223372036854775807L;

    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* renamed from: androidx.media3.exoplayer.hls.playlist.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0045a implements HlsPlaylistTracker.a {
        public C0045a() {
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.a
        public final void b() {
            a.this.f4726e.remove(this);
        }

        @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.a
        public final boolean c(Uri uri, b.c cVar, boolean z10) {
            HashMap<Uri, b> hashMap;
            b bVar;
            a aVar = a.this;
            if (aVar.f4733t == null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                d dVar = aVar.f4731r;
                int i10 = y.f11361a;
                List<d.b> list = dVar.f4787e;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int size = list.size();
                    hashMap = aVar.f4725d;
                    if (i11 >= size) {
                        break;
                    }
                    b bVar2 = hashMap.get(list.get(i11).f4798a);
                    if (bVar2 != null && elapsedRealtime < bVar2.f4743p) {
                        i12++;
                    }
                    i11++;
                }
                b.C0052b c10 = aVar.f4724c.c(new b.a(1, 0, aVar.f4731r.f4787e.size(), i12), cVar);
                if (c10 != null && c10.f5226a == 2 && (bVar = hashMap.get(uri)) != null) {
                    b.a(bVar, c10.f5227b);
                }
            }
            return false;
        }
    }

    /* compiled from: DefaultHlsPlaylistTracker.java */
    /* loaded from: classes.dex */
    public final class b implements Loader.a<androidx.media3.exoplayer.upstream.c<o2.c>> {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f4736a;

        /* renamed from: b, reason: collision with root package name */
        public final Loader f4737b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: c, reason: collision with root package name */
        public final androidx.media3.datasource.a f4738c;

        /* renamed from: d, reason: collision with root package name */
        public c f4739d;

        /* renamed from: e, reason: collision with root package name */
        public long f4740e;

        /* renamed from: f, reason: collision with root package name */
        public long f4741f;

        /* renamed from: i, reason: collision with root package name */
        public long f4742i;

        /* renamed from: p, reason: collision with root package name */
        public long f4743p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f4744q;

        /* renamed from: r, reason: collision with root package name */
        public IOException f4745r;

        public b(Uri uri) {
            this.f4736a = uri;
            this.f4738c = a.this.f4722a.a();
        }

        public static boolean a(b bVar, long j10) {
            boolean z10;
            bVar.f4743p = SystemClock.elapsedRealtime() + j10;
            a aVar = a.this;
            if (!bVar.f4736a.equals(aVar.f4732s)) {
                return false;
            }
            List<d.b> list = aVar.f4731r.f4787e;
            int size = list.size();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    b bVar2 = aVar.f4725d.get(list.get(i10).f4798a);
                    bVar2.getClass();
                    if (elapsedRealtime > bVar2.f4743p) {
                        Uri uri = bVar2.f4736a;
                        aVar.f4732s = uri;
                        bVar2.c(aVar.n(uri));
                        z10 = true;
                        break;
                    }
                    i10++;
                } else {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                return false;
            }
            return true;
        }

        public final void b(Uri uri) {
            a aVar = a.this;
            androidx.media3.exoplayer.upstream.c cVar = new androidx.media3.exoplayer.upstream.c(this.f4738c, uri, 4, aVar.f4723b.a(aVar.f4731r, this.f4739d));
            androidx.media3.exoplayer.upstream.b bVar = aVar.f4724c;
            int i10 = cVar.f5232c;
            aVar.f4727f.m(new t2.j(cVar.f5230a, cVar.f5231b, this.f4737b.f(cVar, this, bVar.b(i10))), i10);
        }

        public final void c(Uri uri) {
            this.f4743p = 0L;
            if (!this.f4744q) {
                Loader loader = this.f4737b;
                if (!loader.d() && !loader.b()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j10 = this.f4742i;
                    if (elapsedRealtime < j10) {
                        this.f4744q = true;
                        a.this.f4729p.postDelayed(new s1.a(6, this, uri), j10 - elapsedRealtime);
                    } else {
                        b(uri);
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x018c  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0226  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0247  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0255  */
        /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0231  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01c4  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x00af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d(c cVar) {
            boolean z10;
            long j10;
            long j11;
            c.C0046c c0046c;
            long j12;
            long j13;
            int i10;
            boolean z11;
            int i11;
            c.C0046c c0046c2;
            c cVar2;
            HlsPlaylistTracker.PlaylistStuckException playlistStuckException;
            boolean z12;
            IOException iOException;
            boolean z13;
            c cVar3;
            long j14;
            boolean z14;
            String str;
            int size;
            int size2;
            int size3;
            c cVar4 = this.f4739d;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f4740e = elapsedRealtime;
            a aVar = a.this;
            aVar.getClass();
            if (cVar4 != null) {
                long j15 = cVar.f4753k;
                long j16 = cVar4.f4753k;
                if (j15 <= j16 && (j15 < j16 || ((size = cVar.f4760r.size() - cVar4.f4760r.size()) == 0 ? !((size2 = cVar.f4761s.size()) > (size3 = cVar4.f4761s.size()) || (size2 == size3 && cVar.f4757o && !cVar4.f4757o)) : size <= 0))) {
                    z10 = false;
                    if (z10) {
                        if (cVar.f4757o && !cVar4.f4757o) {
                            cVar2 = new c(cVar4.f4747d, cVar4.f25543a, cVar4.f25544b, cVar4.f4748e, cVar4.f4750g, cVar4.h, cVar4.f4751i, cVar4.f4752j, cVar4.f4753k, cVar4.f4754l, cVar4.f4755m, cVar4.f4756n, cVar4.f25545c, true, cVar4.f4758p, cVar4.f4759q, cVar4.f4760r, cVar4.f4761s, cVar4.f4763v, cVar4.f4762t);
                        } else {
                            cVar2 = cVar4;
                        }
                        z11 = false;
                    } else {
                        boolean z15 = cVar.f4758p;
                        long j17 = cVar.f4753k;
                        if (z15) {
                            j13 = cVar.h;
                        } else {
                            c cVar5 = aVar.f4733t;
                            if (cVar5 != null) {
                                j10 = cVar5.h;
                            } else {
                                j10 = 0;
                            }
                            if (cVar4 == null) {
                                j11 = j10;
                            } else {
                                t tVar = cVar4.f4760r;
                                int size4 = tVar.size();
                                j11 = j10;
                                long j18 = cVar4.f4753k;
                                int i12 = (int) (j17 - j18);
                                if (i12 < tVar.size()) {
                                    c0046c = (c.C0046c) tVar.get(i12);
                                } else {
                                    c0046c = null;
                                }
                                if (c0046c != null) {
                                    j12 = c0046c.f4773e;
                                } else if (size4 == j17 - j18) {
                                    j12 = cVar4.u;
                                }
                                j13 = j12 + cVar4.h;
                            }
                            j13 = j11;
                        }
                        t tVar2 = cVar.f4760r;
                        if (cVar.f4751i) {
                            i11 = cVar.f4752j;
                            z11 = false;
                        } else {
                            c cVar6 = aVar.f4733t;
                            if (cVar6 != null) {
                                i10 = cVar6.f4752j;
                            } else {
                                i10 = 0;
                            }
                            if (cVar4 != null) {
                                int i13 = (int) (j17 - cVar4.f4753k);
                                t tVar3 = cVar4.f4760r;
                                if (i13 < tVar3.size()) {
                                    c0046c2 = (c.C0046c) tVar3.get(i13);
                                } else {
                                    c0046c2 = null;
                                }
                                if (c0046c2 != null) {
                                    int i14 = cVar4.f4752j + c0046c2.f4772d;
                                    z11 = false;
                                    i10 = i14 - ((c.C0046c) tVar2.get(0)).f4772d;
                                    i11 = i10;
                                }
                            }
                            z11 = false;
                            i11 = i10;
                        }
                        cVar2 = new c(cVar.f4747d, cVar.f25543a, cVar.f25544b, cVar.f4748e, cVar.f4750g, j13, true, i11, cVar.f4753k, cVar.f4754l, cVar.f4755m, cVar.f4756n, cVar.f25545c, cVar.f4757o, cVar.f4758p, cVar.f4759q, tVar2, cVar.f4761s, cVar.f4763v, cVar.f4762t);
                    }
                    this.f4739d = cVar2;
                    CopyOnWriteArrayList<HlsPlaylistTracker.a> copyOnWriteArrayList = aVar.f4726e;
                    Uri uri = this.f4736a;
                    if (cVar2 == cVar4) {
                        this.f4745r = null;
                        this.f4741f = elapsedRealtime;
                        if (uri.equals(aVar.f4732s)) {
                            if (aVar.f4733t == null) {
                                aVar.u = !cVar2.f4757o;
                                aVar.f4734v = cVar2.h;
                            }
                            aVar.f4733t = cVar2;
                            ((HlsMediaSource) aVar.f4730q).y(cVar2);
                        }
                        Iterator<HlsPlaylistTracker.a> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().b();
                        }
                    } else if (!cVar2.f4757o) {
                        if (cVar.f4753k + cVar.f4760r.size() < this.f4739d.f4753k) {
                            iOException = new HlsPlaylistTracker.PlaylistResetException();
                            z12 = true;
                        } else {
                            if (elapsedRealtime - this.f4741f > y.U(r1.f4755m) * 3.5d) {
                                playlistStuckException = new HlsPlaylistTracker.PlaylistStuckException();
                            } else {
                                playlistStuckException = null;
                            }
                            z12 = z11;
                            iOException = playlistStuckException;
                        }
                        if (iOException != null) {
                            this.f4745r = iOException;
                            z13 = true;
                            b.c cVar7 = new b.c(iOException, 1);
                            Iterator<HlsPlaylistTracker.a> it2 = copyOnWriteArrayList.iterator();
                            while (it2.hasNext()) {
                                it2.next().c(uri, cVar7, z12);
                            }
                            cVar3 = this.f4739d;
                            if (!cVar3.f4763v.f4784e) {
                                long j19 = cVar3.f4755m;
                                if (cVar3 != cVar4) {
                                    j14 = j19;
                                } else {
                                    j14 = j19 / 2;
                                }
                            } else {
                                j14 = 0;
                            }
                            this.f4742i = y.U(j14) + elapsedRealtime;
                            if (this.f4739d.f4756n != -9223372036854775807L && !uri.equals(aVar.f4732s)) {
                                z14 = z11;
                            } else {
                                z14 = z13;
                            }
                            if (z14) {
                                c cVar8 = this.f4739d;
                                if (!cVar8.f4757o) {
                                    c.e eVar = cVar8.f4763v;
                                    if (eVar.f4780a != -9223372036854775807L || eVar.f4784e) {
                                        Uri.Builder buildUpon = uri.buildUpon();
                                        c cVar9 = this.f4739d;
                                        if (cVar9.f4763v.f4784e) {
                                            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar9.f4753k + cVar9.f4760r.size()));
                                            c cVar10 = this.f4739d;
                                            if (cVar10.f4756n != -9223372036854775807L) {
                                                t tVar4 = cVar10.f4761s;
                                                int size5 = tVar4.size();
                                                if (!tVar4.isEmpty() && ((c.a) aj.t.N(tVar4)).u) {
                                                    size5--;
                                                }
                                                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size5));
                                            }
                                        }
                                        c.e eVar2 = this.f4739d.f4763v;
                                        if (eVar2.f4780a != -9223372036854775807L) {
                                            if (eVar2.f4781b) {
                                                str = "v2";
                                            } else {
                                                str = "YES";
                                            }
                                            buildUpon.appendQueryParameter("_HLS_skip", str);
                                        }
                                        uri = buildUpon.build();
                                    }
                                    c(uri);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    z13 = true;
                    cVar3 = this.f4739d;
                    if (!cVar3.f4763v.f4784e) {
                    }
                    this.f4742i = y.U(j14) + elapsedRealtime;
                    if (this.f4739d.f4756n != -9223372036854775807L) {
                    }
                    z14 = z13;
                    if (z14) {
                    }
                }
            } else {
                cVar.getClass();
            }
            z10 = true;
            if (z10) {
            }
            this.f4739d = cVar2;
            CopyOnWriteArrayList<HlsPlaylistTracker.a> copyOnWriteArrayList2 = aVar.f4726e;
            Uri uri2 = this.f4736a;
            if (cVar2 == cVar4) {
            }
            z13 = true;
            cVar3 = this.f4739d;
            if (!cVar3.f4763v.f4784e) {
            }
            this.f4742i = y.U(j14) + elapsedRealtime;
            if (this.f4739d.f4756n != -9223372036854775807L) {
            }
            z14 = z13;
            if (z14) {
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final Loader.b k(androidx.media3.exoplayer.upstream.c<o2.c> cVar, long j10, long j11, IOException iOException, int i10) {
            boolean z10;
            int i11;
            androidx.media3.exoplayer.upstream.c<o2.c> cVar2 = cVar;
            long j12 = cVar2.f5230a;
            e2.h hVar = cVar2.f5233d;
            Uri uri = hVar.f12425c;
            t2.j jVar = new t2.j(hVar.f12426d);
            if (uri.getQueryParameter("_HLS_msn") != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = iOException instanceof HlsPlaylistParser.DeltaUpdateException;
            Loader.b bVar = Loader.f5203e;
            Uri uri2 = this.f4736a;
            a aVar = a.this;
            int i12 = cVar2.f5232c;
            if (z10 || z11) {
                if (iOException instanceof HttpDataSource.InvalidResponseCodeException) {
                    i11 = ((HttpDataSource.InvalidResponseCodeException) iOException).f4341d;
                } else {
                    i11 = a.e.API_PRIORITY_OTHER;
                }
                if (z11 || i11 == 400 || i11 == 503) {
                    this.f4742i = SystemClock.elapsedRealtime();
                    c(uri2);
                    j.a aVar2 = aVar.f4727f;
                    int i13 = y.f11361a;
                    aVar2.k(jVar, i12, iOException, true);
                    return bVar;
                }
            }
            b.c cVar3 = new b.c(iOException, i10);
            Iterator<HlsPlaylistTracker.a> it = aVar.f4726e.iterator();
            boolean z12 = false;
            while (it.hasNext()) {
                z12 |= !it.next().c(uri2, cVar3, false);
            }
            androidx.media3.exoplayer.upstream.b bVar2 = aVar.f4724c;
            if (z12) {
                long a10 = bVar2.a(cVar3);
                if (a10 != -9223372036854775807L) {
                    bVar = new Loader.b(0, a10);
                } else {
                    bVar = Loader.f5204f;
                }
            }
            boolean z13 = !bVar.a();
            aVar.f4727f.k(jVar, i12, iOException, z13);
            if (z13) {
                bVar2.getClass();
            }
            return bVar;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final void s(androidx.media3.exoplayer.upstream.c<o2.c> cVar, long j10, long j11) {
            androidx.media3.exoplayer.upstream.c<o2.c> cVar2 = cVar;
            o2.c cVar3 = cVar2.f5235f;
            e2.h hVar = cVar2.f5233d;
            Uri uri = hVar.f12425c;
            t2.j jVar = new t2.j(hVar.f12426d);
            if (cVar3 instanceof c) {
                d((c) cVar3);
                a.this.f4727f.g(jVar, 4);
            } else {
                ParserException b9 = ParserException.b("Loaded playlist has unexpected type.", null);
                this.f4745r = b9;
                a.this.f4727f.k(jVar, 4, b9, true);
            }
            a.this.f4724c.getClass();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final void v(androidx.media3.exoplayer.upstream.c<o2.c> cVar, long j10, long j11, boolean z10) {
            androidx.media3.exoplayer.upstream.c<o2.c> cVar2 = cVar;
            long j12 = cVar2.f5230a;
            e2.h hVar = cVar2.f5233d;
            Uri uri = hVar.f12425c;
            t2.j jVar = new t2.j(hVar.f12426d);
            a aVar = a.this;
            aVar.f4724c.getClass();
            aVar.f4727f.d(jVar, 4);
        }
    }

    public a(h hVar, androidx.media3.exoplayer.upstream.b bVar, o2.d dVar) {
        this.f4722a = hVar;
        this.f4723b = dVar;
        this.f4724c = bVar;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void a(Uri uri, j.a aVar, HlsPlaylistTracker.b bVar) {
        boolean z10;
        this.f4729p = y.k(null);
        this.f4727f = aVar;
        this.f4730q = bVar;
        androidx.media3.exoplayer.upstream.c cVar = new androidx.media3.exoplayer.upstream.c(this.f4722a.a(), uri, 4, this.f4723b.b());
        if (this.f4728i == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        this.f4728i = loader;
        androidx.media3.exoplayer.upstream.b bVar2 = this.f4724c;
        int i10 = cVar.f5232c;
        aVar.m(new t2.j(cVar.f5230a, cVar.f5231b, loader.f(cVar, this, bVar2.b(i10))), i10);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final boolean b(Uri uri) {
        int i10;
        b bVar = this.f4725d.get(uri);
        if (bVar.f4739d == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, y.U(bVar.f4739d.u));
        c cVar = bVar.f4739d;
        if (!cVar.f4757o && (i10 = cVar.f4747d) != 2 && i10 != 1 && bVar.f4740e + max <= elapsedRealtime) {
            return false;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void c(Uri uri) {
        b bVar = this.f4725d.get(uri);
        bVar.f4737b.c();
        IOException iOException = bVar.f4745r;
        if (iOException == null) {
        } else {
            throw iOException;
        }
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void d(HlsPlaylistTracker.a aVar) {
        this.f4726e.remove(aVar);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void e(HlsPlaylistTracker.a aVar) {
        aVar.getClass();
        this.f4726e.add(aVar);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final long f() {
        return this.f4734v;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final boolean g() {
        return this.u;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final d h() {
        return this.f4731r;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final boolean i(Uri uri, long j10) {
        if (this.f4725d.get(uri) != null) {
            return !b.a(r2, j10);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void j() {
        Loader loader = this.f4728i;
        if (loader != null) {
            loader.c();
        }
        Uri uri = this.f4732s;
        if (uri != null) {
            c(uri);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final Loader.b k(androidx.media3.exoplayer.upstream.c<o2.c> cVar, long j10, long j11, IOException iOException, int i10) {
        boolean z10;
        androidx.media3.exoplayer.upstream.c<o2.c> cVar2 = cVar;
        long j12 = cVar2.f5230a;
        e2.h hVar = cVar2.f5233d;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        long a10 = this.f4724c.a(new b.c(iOException, i10));
        if (a10 == -9223372036854775807L) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f4727f.k(jVar, cVar2.f5232c, iOException, z10);
        if (z10) {
            return Loader.f5204f;
        }
        return new Loader.b(0, a10);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void l(Uri uri) {
        b bVar = this.f4725d.get(uri);
        bVar.c(bVar.f4736a);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final c m(boolean z10, Uri uri) {
        c cVar;
        HashMap<Uri, b> hashMap = this.f4725d;
        c cVar2 = hashMap.get(uri).f4739d;
        if (cVar2 != null && z10 && !uri.equals(this.f4732s)) {
            List<d.b> list = this.f4731r.f4787e;
            boolean z11 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= list.size()) {
                    break;
                }
                if (uri.equals(list.get(i10).f4798a)) {
                    z11 = true;
                    break;
                }
                i10++;
            }
            if (z11 && ((cVar = this.f4733t) == null || !cVar.f4757o)) {
                this.f4732s = uri;
                b bVar = hashMap.get(uri);
                c cVar3 = bVar.f4739d;
                if (cVar3 != null && cVar3.f4757o) {
                    this.f4733t = cVar3;
                    ((HlsMediaSource) this.f4730q).y(cVar3);
                } else {
                    bVar.c(n(uri));
                }
            }
        }
        return cVar2;
    }

    public final Uri n(Uri uri) {
        c.b bVar;
        c cVar = this.f4733t;
        if (cVar != null && cVar.f4763v.f4784e && (bVar = (c.b) ((o0) cVar.f4762t).get(uri)) != null) {
            Uri.Builder buildUpon = uri.buildUpon();
            buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(bVar.f4766b));
            int i10 = bVar.f4767c;
            if (i10 != -1) {
                buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
            }
            return buildUpon.build();
        }
        return uri;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void s(androidx.media3.exoplayer.upstream.c<o2.c> cVar, long j10, long j11) {
        d dVar;
        androidx.media3.exoplayer.upstream.c<o2.c> cVar2 = cVar;
        o2.c cVar3 = cVar2.f5235f;
        boolean z10 = cVar3 instanceof c;
        if (z10) {
            String str = cVar3.f25543a;
            d dVar2 = d.f4785n;
            Uri parse = Uri.parse(str);
            i.a aVar = new i.a();
            aVar.f3979a = "0";
            aVar.f3987j = "application/x-mpegURL";
            dVar = new d("", Collections.emptyList(), Collections.singletonList(new d.b(parse, new i(aVar), null, null, null, null)), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
        } else {
            dVar = (d) cVar3;
        }
        this.f4731r = dVar;
        this.f4732s = dVar.f4787e.get(0).f4798a;
        this.f4726e.add(new C0045a());
        List<Uri> list = dVar.f4786d;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Uri uri = list.get(i10);
            this.f4725d.put(uri, new b(uri));
        }
        e2.h hVar = cVar2.f5233d;
        Uri uri2 = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        b bVar = this.f4725d.get(this.f4732s);
        if (z10) {
            bVar.d((c) cVar3);
        } else {
            bVar.c(bVar.f4736a);
        }
        this.f4724c.getClass();
        this.f4727f.g(jVar, 4);
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker
    public final void stop() {
        this.f4732s = null;
        this.f4733t = null;
        this.f4731r = null;
        this.f4734v = -9223372036854775807L;
        this.f4728i.e(null);
        this.f4728i = null;
        HashMap<Uri, b> hashMap = this.f4725d;
        Iterator<b> it = hashMap.values().iterator();
        while (it.hasNext()) {
            it.next().f4737b.e(null);
        }
        this.f4729p.removeCallbacksAndMessages(null);
        this.f4729p = null;
        hashMap.clear();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void v(androidx.media3.exoplayer.upstream.c<o2.c> cVar, long j10, long j11, boolean z10) {
        androidx.media3.exoplayer.upstream.c<o2.c> cVar2 = cVar;
        long j12 = cVar2.f5230a;
        e2.h hVar = cVar2.f5233d;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f4724c.getClass();
        this.f4727f.d(jVar, 4);
    }
}
