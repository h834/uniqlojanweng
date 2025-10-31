package androidx.media3.exoplayer.dash;

import a2.l;
import a2.o;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.activity.n;
import androidx.media3.common.ParserException;
import androidx.media3.common.k;
import androidx.media3.common.t;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.dash.a;
import androidx.media3.exoplayer.dash.c;
import androidx.media3.exoplayer.dash.d;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.exoplayer.upstream.c;
import com.facebook.stetho.websocket.CloseCodes;
import d2.y;
import e2.i;
import i2.i0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y2.a;

/* loaded from: classes.dex */
public final class DashMediaSource extends androidx.media3.exoplayer.source.a {
    public static final /* synthetic */ int X = 0;
    public final e A;
    public final Object B;
    public final SparseArray<androidx.media3.exoplayer.dash.b> C;
    public final n D;
    public final n1.g E;
    public final c F;
    public final x2.h G;
    public androidx.media3.datasource.a H;
    public Loader I;
    public i J;
    public DashManifestStaleException K;
    public Handler L;
    public k.e M;
    public Uri N;
    public final Uri O;
    public l2.c P;
    public boolean Q;
    public long R;
    public long S;
    public long T;
    public int U;
    public long V;
    public int W;

    /* renamed from: p, reason: collision with root package name */
    public final k f4495p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f4496q;

    /* renamed from: r, reason: collision with root package name */
    public final a.InterfaceC0040a f4497r;

    /* renamed from: s, reason: collision with root package name */
    public final a.InterfaceC0042a f4498s;

    /* renamed from: t, reason: collision with root package name */
    public final rg.b f4499t;
    public final androidx.media3.exoplayer.drm.c u;

    /* renamed from: v, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f4500v;

    /* renamed from: w, reason: collision with root package name */
    public final k2.b f4501w;

    /* renamed from: x, reason: collision with root package name */
    public final long f4502x;

    /* renamed from: y, reason: collision with root package name */
    public final j.a f4503y;

    /* renamed from: z, reason: collision with root package name */
    public final c.a<? extends l2.c> f4504z;

    /* loaded from: classes.dex */
    public static final class Factory implements i.a {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0042a f4505a;

        /* renamed from: b, reason: collision with root package name */
        public final a.InterfaceC0040a f4506b;

        /* renamed from: c, reason: collision with root package name */
        public m2.c f4507c = new androidx.media3.exoplayer.drm.a();

        /* renamed from: e, reason: collision with root package name */
        public androidx.media3.exoplayer.upstream.b f4509e = new androidx.media3.exoplayer.upstream.a();

        /* renamed from: f, reason: collision with root package name */
        public final long f4510f = 30000;

        /* renamed from: d, reason: collision with root package name */
        public final rg.b f4508d = new rg.b();

        public Factory(a.InterfaceC0040a interfaceC0040a) {
            this.f4505a = new c.a(interfaceC0040a);
            this.f4506b = interfaceC0040a;
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final androidx.media3.exoplayer.source.i a(k kVar) {
            c.a aVar;
            k.g gVar = kVar.f4015b;
            gVar.getClass();
            c.a dVar = new l2.d();
            List<o> list = gVar.f4082d;
            if (!list.isEmpty()) {
                aVar = new r2.c(dVar, list);
            } else {
                aVar = dVar;
            }
            return new DashMediaSource(kVar, this.f4506b, aVar, this.f4505a, this.f4508d, this.f4507c.a(kVar), this.f4509e, this.f4510f);
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a b(m2.c cVar) {
            if (cVar != null) {
                this.f4507c = cVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a c(androidx.media3.exoplayer.upstream.b bVar) {
            if (bVar != null) {
                this.f4509e = bVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        }
    }

    /* loaded from: classes.dex */
    public class a implements a.InterfaceC0525a {
        public a() {
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends t {

        /* renamed from: b, reason: collision with root package name */
        public final long f4512b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4513c;

        /* renamed from: d, reason: collision with root package name */
        public final long f4514d;

        /* renamed from: e, reason: collision with root package name */
        public final int f4515e;

        /* renamed from: f, reason: collision with root package name */
        public final long f4516f;

        /* renamed from: i, reason: collision with root package name */
        public final long f4517i;

        /* renamed from: p, reason: collision with root package name */
        public final long f4518p;

        /* renamed from: q, reason: collision with root package name */
        public final l2.c f4519q;

        /* renamed from: r, reason: collision with root package name */
        public final k f4520r;

        /* renamed from: s, reason: collision with root package name */
        public final k.e f4521s;

        public b(long j10, long j11, long j12, int i10, long j13, long j14, long j15, l2.c cVar, k kVar, k.e eVar) {
            boolean z10;
            boolean z11 = cVar.f22061d;
            if (eVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.i(z11 == z10);
            this.f4512b = j10;
            this.f4513c = j11;
            this.f4514d = j12;
            this.f4515e = i10;
            this.f4516f = j13;
            this.f4517i = j14;
            this.f4518p = j15;
            this.f4519q = cVar;
            this.f4520r = kVar;
            this.f4521s = eVar;
        }

        @Override // androidx.media3.common.t
        public final int b(Object obj) {
            int intValue;
            if (!(obj instanceof Integer) || (intValue = ((Integer) obj).intValue() - this.f4515e) < 0 || intValue >= h()) {
                return -1;
            }
            return intValue;
        }

        @Override // androidx.media3.common.t
        public final t.b f(int i10, t.b bVar, boolean z10) {
            String str;
            ac.g.e(i10, h());
            Integer num = null;
            l2.c cVar = this.f4519q;
            if (z10) {
                str = cVar.b(i10).f22090a;
            } else {
                str = null;
            }
            if (z10) {
                num = Integer.valueOf(this.f4515e + i10);
            }
            long e10 = cVar.e(i10);
            long K = y.K(cVar.b(i10).f22091b - cVar.b(0).f22091b) - this.f4516f;
            bVar.getClass();
            bVar.h(str, num, 0, e10, K, androidx.media3.common.a.f3872i, false);
            return bVar;
        }

        @Override // androidx.media3.common.t
        public final int h() {
            return this.f4519q.c();
        }

        @Override // androidx.media3.common.t
        public final Object l(int i10) {
            ac.g.e(i10, h());
            return Integer.valueOf(this.f4515e + i10);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x00b7  */
        @Override // androidx.media3.common.t
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final t.c n(int i10, t.c cVar, long j10) {
            boolean z10;
            k2.c d5;
            long b9;
            boolean z11;
            ac.g.e(i10, 1);
            l2.c cVar2 = this.f4519q;
            if (cVar2.f22061d && cVar2.f22062e != -9223372036854775807L && cVar2.f22059b == -9223372036854775807L) {
                z10 = true;
            } else {
                z10 = false;
            }
            long j11 = this.f4518p;
            if (z10) {
                if (j10 > 0) {
                    j11 += j10;
                    if (j11 > this.f4517i) {
                        b9 = -9223372036854775807L;
                        Object obj = t.c.f4220z;
                        k kVar = this.f4520r;
                        long j12 = this.f4512b;
                        long j13 = this.f4513c;
                        long j14 = this.f4514d;
                        if (!cVar2.f22061d && cVar2.f22062e != -9223372036854775807L && cVar2.f22059b == -9223372036854775807L) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        cVar.b(obj, kVar, cVar2, j12, j13, j14, true, z11, this.f4521s, b9, this.f4517i, 0, h() - 1, this.f4516f);
                        return cVar;
                    }
                }
                long j15 = this.f4516f + j11;
                long e10 = cVar2.e(0);
                int i11 = 0;
                while (i11 < cVar2.c() - 1 && j15 >= e10) {
                    j15 -= e10;
                    i11++;
                    e10 = cVar2.e(i11);
                }
                l2.g b10 = cVar2.b(i11);
                List<l2.a> list = b10.f22092c;
                int size = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size) {
                        if (list.get(i12).f22049b == 2) {
                            break;
                        }
                        i12++;
                    } else {
                        i12 = -1;
                        break;
                    }
                }
                if (i12 != -1 && (d5 = b10.f22092c.get(i12).f22050c.get(0).d()) != null && d5.k(e10) != 0) {
                    b9 = (d5.b(d5.h(j15, e10)) + j11) - j15;
                    Object obj2 = t.c.f4220z;
                    k kVar2 = this.f4520r;
                    long j122 = this.f4512b;
                    long j132 = this.f4513c;
                    long j142 = this.f4514d;
                    if (!cVar2.f22061d) {
                    }
                    z11 = false;
                    cVar.b(obj2, kVar2, cVar2, j122, j132, j142, true, z11, this.f4521s, b9, this.f4517i, 0, h() - 1, this.f4516f);
                    return cVar;
                }
            }
            b9 = j11;
            Object obj22 = t.c.f4220z;
            k kVar22 = this.f4520r;
            long j1222 = this.f4512b;
            long j1322 = this.f4513c;
            long j1422 = this.f4514d;
            if (!cVar2.f22061d) {
            }
            z11 = false;
            cVar.b(obj22, kVar22, cVar2, j1222, j1322, j1422, true, z11, this.f4521s, b9, this.f4517i, 0, h() - 1, this.f4516f);
            return cVar;
        }

        @Override // androidx.media3.common.t
        public final int o() {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public final class c implements d.b {
        public c() {
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements c.a<Long> {

        /* renamed from: a, reason: collision with root package name */
        public static final Pattern f4523a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        @Override // androidx.media3.exoplayer.upstream.c.a
        public final Object a(Uri uri, e2.c cVar) {
            long j10;
            long parseLong;
            String readLine = new BufferedReader(new InputStreamReader(cVar, wd.d.f34170c)).readLine();
            try {
                Matcher matcher = f4523a.matcher(readLine);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    long time = simpleDateFormat.parse(group).getTime();
                    if (!"Z".equals(matcher.group(2))) {
                        if ("+".equals(matcher.group(4))) {
                            j10 = 1;
                        } else {
                            j10 = -1;
                        }
                        long parseLong2 = Long.parseLong(matcher.group(5));
                        String group2 = matcher.group(7);
                        if (TextUtils.isEmpty(group2)) {
                            parseLong = 0;
                        } else {
                            parseLong = Long.parseLong(group2);
                        }
                        time -= ((((parseLong2 * 60) + parseLong) * 60) * 1000) * j10;
                    }
                    return Long.valueOf(time);
                }
                throw ParserException.b("Couldn't parse timestamp: " + readLine, null);
            } catch (ParseException e10) {
                throw ParserException.b(null, e10);
            }
        }
    }

    /* loaded from: classes.dex */
    public final class e implements Loader.a<androidx.media3.exoplayer.upstream.c<l2.c>> {
        public e() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final Loader.b k(androidx.media3.exoplayer.upstream.c<l2.c> cVar, long j10, long j11, IOException iOException, int i10) {
            Loader.b bVar;
            androidx.media3.exoplayer.upstream.c<l2.c> cVar2 = cVar;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            dashMediaSource.getClass();
            long j12 = cVar2.f5230a;
            e2.h hVar = cVar2.f5233d;
            Uri uri = hVar.f12425c;
            t2.j jVar = new t2.j(hVar.f12426d);
            long a10 = dashMediaSource.f4500v.a(new b.c(iOException, i10));
            if (a10 == -9223372036854775807L) {
                bVar = Loader.f5204f;
            } else {
                bVar = new Loader.b(0, a10);
            }
            dashMediaSource.f4503y.k(jVar, cVar2.f5232c, iOException, !bVar.a());
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
        @Override // androidx.media3.exoplayer.upstream.Loader.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void s(androidx.media3.exoplayer.upstream.c<l2.c> cVar, long j10, long j11) {
            int c10;
            boolean z10;
            androidx.media3.exoplayer.upstream.c<l2.c> cVar2 = cVar;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            dashMediaSource.getClass();
            long j12 = cVar2.f5230a;
            e2.h hVar = cVar2.f5233d;
            Uri uri = hVar.f12425c;
            t2.j jVar = new t2.j(hVar.f12426d);
            dashMediaSource.f4500v.getClass();
            dashMediaSource.f4503y.g(jVar, cVar2.f5232c);
            l2.c cVar3 = cVar2.f5235f;
            l2.c cVar4 = dashMediaSource.P;
            boolean z11 = false;
            if (cVar4 == null) {
                c10 = 0;
            } else {
                c10 = cVar4.c();
            }
            long j13 = cVar3.b(0).f22091b;
            int i10 = 0;
            while (i10 < c10 && dashMediaSource.P.b(i10).f22091b < j13) {
                i10++;
            }
            if (cVar3.f22061d) {
                if (c10 - i10 > cVar3.c()) {
                    d2.k.f("DashMediaSource", "Loaded out of sync manifest");
                } else {
                    long j14 = dashMediaSource.V;
                    if (j14 != -9223372036854775807L && cVar3.h * 1000 <= j14) {
                        d2.k.f("DashMediaSource", "Loaded stale dynamic manifest: " + cVar3.h + ", " + dashMediaSource.V);
                    } else {
                        z10 = false;
                        if (!z10) {
                            int i11 = dashMediaSource.U;
                            dashMediaSource.U = i11 + 1;
                            if (i11 < dashMediaSource.f4500v.b(cVar2.f5232c)) {
                                dashMediaSource.L.postDelayed(dashMediaSource.D, Math.min((dashMediaSource.U - 1) * CloseCodes.NORMAL_CLOSURE, 5000));
                                return;
                            } else {
                                dashMediaSource.K = new DashManifestStaleException();
                                return;
                            }
                        }
                        dashMediaSource.U = 0;
                    }
                }
                z10 = true;
                if (!z10) {
                }
            }
            dashMediaSource.P = cVar3;
            dashMediaSource.Q = cVar3.f22061d & dashMediaSource.Q;
            dashMediaSource.R = j10 - j11;
            dashMediaSource.S = j10;
            synchronized (dashMediaSource.B) {
                if (cVar2.f5231b.f12412a == dashMediaSource.N) {
                    z11 = true;
                }
                if (z11) {
                    Uri uri2 = dashMediaSource.P.f22067k;
                    if (uri2 == null) {
                        uri2 = cVar2.f5233d.f12425c;
                    }
                    dashMediaSource.N = uri2;
                }
            }
            if (c10 == 0) {
                l2.c cVar5 = dashMediaSource.P;
                if (cVar5.f22061d) {
                    l2.o oVar = cVar5.f22065i;
                    if (oVar != null) {
                        String str = (String) oVar.f22141b;
                        if (!y.a(str, "urn:mpeg:dash:utc:direct:2014") && !y.a(str, "urn:mpeg:dash:utc:direct:2012")) {
                            if (!y.a(str, "urn:mpeg:dash:utc:http-iso:2014") && !y.a(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                                if (!y.a(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !y.a(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                                    if (!y.a(str, "urn:mpeg:dash:utc:ntp:2014") && !y.a(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                        d2.k.d("DashMediaSource", "Failed to resolve time offset.", new IOException("Unsupported UTC timing scheme"));
                                        dashMediaSource.A(true);
                                        return;
                                    } else {
                                        dashMediaSource.y();
                                        return;
                                    }
                                }
                                androidx.media3.exoplayer.upstream.c cVar6 = new androidx.media3.exoplayer.upstream.c(dashMediaSource.H, Uri.parse((String) oVar.f22142c), 5, new h());
                                dashMediaSource.f4503y.m(new t2.j(cVar6.f5230a, cVar6.f5231b, dashMediaSource.I.f(cVar6, new g(), 1)), cVar6.f5232c);
                                return;
                            }
                            androidx.media3.exoplayer.upstream.c cVar7 = new androidx.media3.exoplayer.upstream.c(dashMediaSource.H, Uri.parse((String) oVar.f22142c), 5, new d());
                            dashMediaSource.f4503y.m(new t2.j(cVar7.f5230a, cVar7.f5231b, dashMediaSource.I.f(cVar7, new g(), 1)), cVar7.f5232c);
                            return;
                        }
                        try {
                            dashMediaSource.T = y.N((String) oVar.f22142c) - dashMediaSource.S;
                            dashMediaSource.A(true);
                            return;
                        } catch (ParserException e10) {
                            d2.k.d("DashMediaSource", "Failed to resolve time offset.", e10);
                            dashMediaSource.A(true);
                            return;
                        }
                    }
                    dashMediaSource.y();
                    return;
                }
                dashMediaSource.A(true);
                return;
            }
            dashMediaSource.W += i10;
            dashMediaSource.A(true);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final void v(androidx.media3.exoplayer.upstream.c<l2.c> cVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.z(cVar, j10, j11);
        }
    }

    /* loaded from: classes.dex */
    public final class f implements x2.h {
        public f() {
        }

        @Override // x2.h
        public final void c() {
            DashMediaSource dashMediaSource = DashMediaSource.this;
            dashMediaSource.I.c();
            DashManifestStaleException dashManifestStaleException = dashMediaSource.K;
            if (dashManifestStaleException == null) {
            } else {
                throw dashManifestStaleException;
            }
        }
    }

    /* loaded from: classes.dex */
    public final class g implements Loader.a<androidx.media3.exoplayer.upstream.c<Long>> {
        public g() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final Loader.b k(androidx.media3.exoplayer.upstream.c<Long> cVar, long j10, long j11, IOException iOException, int i10) {
            androidx.media3.exoplayer.upstream.c<Long> cVar2 = cVar;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            dashMediaSource.getClass();
            long j12 = cVar2.f5230a;
            e2.h hVar = cVar2.f5233d;
            Uri uri = hVar.f12425c;
            dashMediaSource.f4503y.k(new t2.j(hVar.f12426d), cVar2.f5232c, iOException, true);
            dashMediaSource.f4500v.getClass();
            d2.k.d("DashMediaSource", "Failed to resolve time offset.", iOException);
            dashMediaSource.A(true);
            return Loader.f5203e;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final void s(androidx.media3.exoplayer.upstream.c<Long> cVar, long j10, long j11) {
            androidx.media3.exoplayer.upstream.c<Long> cVar2 = cVar;
            DashMediaSource dashMediaSource = DashMediaSource.this;
            dashMediaSource.getClass();
            long j12 = cVar2.f5230a;
            e2.h hVar = cVar2.f5233d;
            Uri uri = hVar.f12425c;
            t2.j jVar = new t2.j(hVar.f12426d);
            dashMediaSource.f4500v.getClass();
            dashMediaSource.f4503y.g(jVar, cVar2.f5232c);
            dashMediaSource.T = cVar2.f5235f.longValue() - j10;
            dashMediaSource.A(true);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.a
        public final void v(androidx.media3.exoplayer.upstream.c<Long> cVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.z(cVar, j10, j11);
        }
    }

    /* loaded from: classes.dex */
    public static final class h implements c.a<Long> {
        @Override // androidx.media3.exoplayer.upstream.c.a
        public final Object a(Uri uri, e2.c cVar) {
            return Long.valueOf(y.N(new BufferedReader(new InputStreamReader(cVar)).readLine()));
        }
    }

    static {
        l.a("media3.exoplayer.dash");
    }

    public DashMediaSource(k kVar, a.InterfaceC0040a interfaceC0040a, c.a aVar, a.InterfaceC0042a interfaceC0042a, rg.b bVar, androidx.media3.exoplayer.drm.c cVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        this.f4495p = kVar;
        this.M = kVar.f4016c;
        k.g gVar = kVar.f4015b;
        gVar.getClass();
        Uri uri = gVar.f4079a;
        this.N = uri;
        this.O = uri;
        this.P = null;
        this.f4497r = interfaceC0040a;
        this.f4504z = aVar;
        this.f4498s = interfaceC0042a;
        this.u = cVar;
        this.f4500v = bVar2;
        this.f4502x = j10;
        this.f4499t = bVar;
        this.f4501w = new k2.b();
        this.f4496q = false;
        this.f4503y = p(null);
        this.B = new Object();
        this.C = new SparseArray<>();
        this.F = new c();
        this.V = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.A = new e();
        this.G = new f();
        this.D = new n(this, 2);
        this.E = new n1.g(this, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(l2.g gVar) {
        int i10 = 0;
        while (true) {
            List<l2.a> list = gVar.f22092c;
            if (i10 >= list.size()) {
                return false;
            }
            int i11 = list.get(i10).f22049b;
            if (i11 == 1 || i11 == 2) {
                break;
            }
            i10++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02cf, code lost:
    
        if (r5 != (-9223372036854775807L)) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x047e, code lost:
    
        if (r11 > 0) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0481, code lost:
    
        if (r11 < 0) goto L231;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:204:0x0453. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:107:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x019c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(boolean z10) {
        long j10;
        List<l2.a> list;
        boolean z11;
        l2.c cVar;
        boolean z12;
        l2.g gVar;
        long j11;
        long j12;
        l2.c cVar2;
        k.e eVar;
        long j13;
        boolean z13;
        k2.c d5;
        boolean z14;
        long j14;
        long j15;
        long j16;
        float f10;
        float f11;
        l2.l lVar;
        boolean z15;
        boolean z16;
        k2.c d10;
        long j17;
        long j18;
        long j19;
        boolean z17;
        long j20;
        boolean z18;
        int i10 = 0;
        while (true) {
            SparseArray<androidx.media3.exoplayer.dash.b> sparseArray = this.C;
            if (i10 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i10);
            if (keyAt >= this.W) {
                androidx.media3.exoplayer.dash.b valueAt = sparseArray.valueAt(i10);
                l2.c cVar3 = this.P;
                int i11 = keyAt - this.W;
                valueAt.D = cVar3;
                valueAt.E = i11;
                androidx.media3.exoplayer.dash.d dVar = valueAt.u;
                dVar.f4578p = false;
                dVar.f4576f = cVar3;
                Iterator<Map.Entry<Long, Long>> it = dVar.f4575e.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getKey().longValue() < dVar.f4576f.h) {
                        it.remove();
                    }
                }
                u2.h<androidx.media3.exoplayer.dash.a>[] hVarArr = valueAt.A;
                if (hVarArr != null) {
                    for (u2.h<androidx.media3.exoplayer.dash.a> hVar : hVarArr) {
                        hVar.f32005e.g(cVar3, i11);
                    }
                    valueAt.f4543z.c(valueAt);
                }
                valueAt.F = cVar3.b(i11).f22093d;
                for (k2.f fVar : valueAt.B) {
                    Iterator<l2.f> it2 = valueAt.F.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            l2.f next = it2.next();
                            if (next.a().equals(fVar.f20573e.a())) {
                                int c10 = cVar3.c() - 1;
                                if (cVar3.f22061d && i11 == c10) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                fVar.d(next, z18);
                            }
                        }
                    }
                }
            }
            i10++;
        }
        l2.g b9 = this.P.b(0);
        int c11 = this.P.c() - 1;
        l2.g b10 = this.P.b(c11);
        long e10 = this.P.e(c11);
        long K = y.K(y.u(this.T));
        long e11 = this.P.e(0);
        long K2 = y.K(b9.f22091b);
        boolean x10 = x(b9);
        int i12 = 0;
        long j21 = K2;
        while (true) {
            List<l2.a> list2 = b9.f22092c;
            long j22 = j21;
            j10 = e10;
            if (i12 < list2.size()) {
                l2.a aVar = list2.get(i12);
                List<l2.j> list3 = aVar.f22050c;
                int i13 = aVar.f22049b;
                if (i13 != 1 && i13 != 2) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if ((x10 && z17) || list3.isEmpty()) {
                    j20 = e11;
                    j21 = j22;
                } else {
                    k2.c d11 = list3.get(0).d();
                    if (d11 == null || d11.l(e11, K) == 0) {
                        break;
                    }
                    j20 = e11;
                    j21 = Math.max(j22, d11.b(d11.e(e11, K)) + K2);
                }
                i12++;
                e10 = j10;
                e11 = j20;
            } else {
                K2 = j22;
                break;
            }
        }
        long K3 = y.K(b10.f22091b);
        boolean x11 = x(b10);
        long j23 = Long.MAX_VALUE;
        int i14 = 0;
        while (true) {
            list = b10.f22092c;
            if (i14 >= list.size()) {
                break;
            }
            l2.a aVar2 = list.get(i14);
            List<l2.j> list4 = aVar2.f22050c;
            int i15 = aVar2.f22049b;
            l2.g gVar2 = b10;
            if (i15 != 1 && i15 != 2) {
                z16 = true;
                if ((!x11 && z16) || list4.isEmpty()) {
                    j18 = K3;
                    j19 = j10;
                } else {
                    d10 = list4.get(0).d();
                    if (d10 != null) {
                        j17 = K3 + j10;
                        break;
                    }
                    j18 = K3;
                    j19 = j10;
                    long l10 = d10.l(j19, K);
                    if (l10 == 0) {
                        j17 = j18;
                        break;
                    } else {
                        long e12 = (d10.e(j19, K) + l10) - 1;
                        j23 = Math.min(j23, d10.c(e12, j19) + d10.b(e12) + j18);
                    }
                }
                i14++;
                j10 = j19;
                K3 = j18;
                b10 = gVar2;
            }
            z16 = false;
            if (!x11) {
            }
            d10 = list4.get(0).d();
            if (d10 != null) {
            }
        }
        j23 = j17;
        if (this.P.f22061d) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                k2.c d12 = list.get(i16).f22050c.get(0).d();
                if (d12 == null || d12.i()) {
                    z15 = true;
                    break;
                }
            }
            z15 = false;
            if (!z15) {
                z11 = true;
                if (z11) {
                    long j24 = this.P.f22063f;
                    if (j24 != -9223372036854775807L) {
                        K2 = Math.max(K2, j23 - y.K(j24));
                    }
                }
                long j25 = j23 - K2;
                cVar = this.P;
                if (!cVar.f22061d) {
                    if (cVar.f22058a != -9223372036854775807L) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    ac.g.i(z14);
                    long K4 = (K - y.K(this.P.f22058a)) - K2;
                    long U = y.U(K4);
                    k kVar = this.f4495p;
                    long j26 = kVar.f4016c.f4071c;
                    if (j26 != -9223372036854775807L) {
                        j14 = Math.min(U, j26);
                    } else {
                        l2.l lVar2 = this.P.f22066j;
                        if (lVar2 != null) {
                            long j27 = lVar2.f22132c;
                            if (j27 != -9223372036854775807L) {
                                j14 = Math.min(U, j27);
                            }
                        }
                        j14 = U;
                    }
                    long U2 = y.U(K4 - j25);
                    if (U2 < 0 && j14 > 0) {
                        z12 = z11;
                        U2 = 0;
                    } else {
                        z12 = z11;
                    }
                    long j28 = this.P.f22060c;
                    if (j28 != -9223372036854775807L) {
                        j15 = Math.min(U2 + j28, U);
                    } else {
                        j15 = U2;
                    }
                    k.e eVar2 = kVar.f4016c;
                    long j29 = eVar2.f4070b;
                    if (j29 != -9223372036854775807L) {
                        j15 = y.i(j29, j15, U);
                    } else {
                        l2.l lVar3 = this.P.f22066j;
                        if (lVar3 != null) {
                            long j30 = lVar3.f22131b;
                            if (j30 != -9223372036854775807L) {
                                j15 = y.i(j30, j15, U);
                            }
                        }
                    }
                    long j31 = j15;
                    if (j31 > j14) {
                        j16 = j31;
                    } else {
                        j16 = j14;
                    }
                    long j32 = this.M.f4069a;
                    if (j32 == -9223372036854775807L) {
                        l2.c cVar4 = this.P;
                        l2.l lVar4 = cVar4.f22066j;
                        if (lVar4 != null) {
                            j32 = lVar4.f22130a;
                        }
                        j32 = cVar4.f22064g;
                        if (j32 == -9223372036854775807L) {
                            j32 = this.f4502x;
                        }
                    }
                    if (j32 < j31) {
                        j32 = j31;
                    }
                    if (j32 > j16) {
                        j32 = y.i(y.U(K4 - Math.min(5000000L, j25 / 2)), j31, j16);
                    }
                    long j33 = j32;
                    float f12 = eVar2.f4072d;
                    if (f12 == -3.4028235E38f) {
                        l2.l lVar5 = this.P.f22066j;
                        if (lVar5 != null) {
                            f12 = lVar5.f22133d;
                        } else {
                            f12 = -3.4028235E38f;
                        }
                    }
                    float f13 = eVar2.f4073e;
                    if (f13 == -3.4028235E38f) {
                        l2.l lVar6 = this.P.f22066j;
                        if (lVar6 != null) {
                            f13 = lVar6.f22134e;
                        } else {
                            f13 = -3.4028235E38f;
                        }
                    }
                    if (f12 == -3.4028235E38f && f13 == -3.4028235E38f && ((lVar = this.P.f22066j) == null || lVar.f22130a == -9223372036854775807L)) {
                        f11 = 1.0f;
                        f10 = 1.0f;
                    } else {
                        f10 = f13;
                        f11 = f12;
                    }
                    this.M = new k.e(j33, j31, j16, f11, f10);
                    long U3 = y.U(K2) + this.P.f22058a;
                    long K5 = K4 - y.K(this.M.f4069a);
                    long min = Math.min(5000000L, j25 / 2);
                    if (K5 >= min) {
                        min = K5;
                    }
                    j12 = min;
                    j11 = U3;
                    gVar = b9;
                } else {
                    z12 = z11;
                    gVar = b9;
                    j11 = -9223372036854775807L;
                    j12 = 0;
                }
                long K6 = K2 - y.K(gVar.f22091b);
                cVar2 = this.P;
                long j34 = cVar2.f22058a;
                long j35 = this.T;
                int i17 = this.W;
                k kVar2 = this.f4495p;
                if (!cVar2.f22061d) {
                    eVar = this.M;
                } else {
                    eVar = null;
                }
                u(new b(j34, j11, j35, i17, K6, j25, j12, cVar2, kVar2, eVar));
                if (this.f4496q) {
                    Handler handler = this.L;
                    n1.g gVar3 = this.E;
                    handler.removeCallbacks(gVar3);
                    if (z12) {
                        Handler handler2 = this.L;
                        l2.c cVar5 = this.P;
                        long u = y.u(this.T);
                        int c12 = cVar5.c() - 1;
                        l2.g b11 = cVar5.b(c12);
                        long K7 = y.K(b11.f22091b);
                        long e13 = cVar5.e(c12);
                        long K8 = y.K(u);
                        long K9 = y.K(cVar5.f22058a);
                        long K10 = y.K(5000L);
                        int i18 = 0;
                        while (true) {
                            List<l2.a> list5 = b11.f22092c;
                            if (i18 >= list5.size()) {
                                break;
                            }
                            List<l2.j> list6 = list5.get(i18).f22050c;
                            if (!list6.isEmpty() && (d5 = list6.get(0).d()) != null) {
                                long f14 = (d5.f(e13, K8) + (K9 + K7)) - K8;
                                if (f14 < K10 - 100000 || (f14 > K10 && f14 < K10 + 100000)) {
                                    K10 = f14;
                                }
                            }
                            i18++;
                        }
                        boolean z19 = false;
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        roundingMode.getClass();
                        long j36 = K10 / 1000;
                        long j37 = K10 - (j36 * 1000);
                        if (j37 != 0) {
                            int i19 = ((int) ((K10 ^ 1000) >> 63)) | 1;
                            switch (zd.c.f38314a[roundingMode.ordinal()]) {
                                case 1:
                                    if (j37 == 0) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (!z13) {
                                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                                    }
                                    if (z19) {
                                        j36 += i19;
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (z19) {
                                    }
                                    break;
                                case 3:
                                    break;
                                case 4:
                                    z19 = true;
                                    if (z19) {
                                    }
                                    break;
                                case 5:
                                    break;
                                case 6:
                                case 7:
                                case 8:
                                    long abs = Math.abs(j37);
                                    long abs2 = abs - (Math.abs(1000L) - abs);
                                    if (abs2 != 0) {
                                        if (z19) {
                                        }
                                    } else {
                                        if (z19) {
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    throw new AssertionError();
                            }
                        }
                        handler2.postDelayed(gVar3, j36);
                    }
                    if (this.Q) {
                        B();
                        return;
                    }
                    if (z10) {
                        l2.c cVar6 = this.P;
                        if (cVar6.f22061d) {
                            long j38 = cVar6.f22062e;
                            if (j38 != -9223372036854775807L) {
                                if (j38 == 0) {
                                    j13 = 5000;
                                } else {
                                    j13 = j38;
                                }
                                this.L.postDelayed(this.D, Math.max(0L, (this.R + j13) - SystemClock.elapsedRealtime()));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z11 = false;
        if (z11) {
        }
        long j252 = j23 - K2;
        cVar = this.P;
        if (!cVar.f22061d) {
        }
        long K62 = K2 - y.K(gVar.f22091b);
        cVar2 = this.P;
        long j342 = cVar2.f22058a;
        long j352 = this.T;
        int i172 = this.W;
        k kVar22 = this.f4495p;
        if (!cVar2.f22061d) {
        }
        u(new b(j342, j11, j352, i172, K62, j252, j12, cVar2, kVar22, eVar));
        if (this.f4496q) {
        }
    }

    public final void B() {
        Uri uri;
        this.L.removeCallbacks(this.D);
        if (this.I.b()) {
            return;
        }
        if (this.I.d()) {
            this.Q = true;
            return;
        }
        synchronized (this.B) {
            uri = this.N;
        }
        this.Q = false;
        androidx.media3.exoplayer.upstream.c cVar = new androidx.media3.exoplayer.upstream.c(this.H, uri, 4, this.f4504z);
        this.f4503y.m(new t2.j(cVar.f5230a, cVar.f5231b, this.I.f(cVar, this.A, this.f4500v.b(4))), cVar.f5232c);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.exoplayer.source.h c(i.b bVar, x2.b bVar2, long j10) {
        int intValue = ((Integer) bVar.f156a).intValue() - this.W;
        j.a aVar = new j.a(this.f4996c.f5060c, 0, bVar, this.P.b(intValue).f22091b);
        b.a aVar2 = new b.a(this.f4997d.f4655c, 0, bVar);
        int i10 = this.W + intValue;
        l2.c cVar = this.P;
        k2.b bVar3 = this.f4501w;
        a.InterfaceC0042a interfaceC0042a = this.f4498s;
        e2.i iVar = this.J;
        androidx.media3.exoplayer.drm.c cVar2 = this.u;
        androidx.media3.exoplayer.upstream.b bVar4 = this.f4500v;
        long j11 = this.T;
        x2.h hVar = this.G;
        rg.b bVar5 = this.f4499t;
        c cVar3 = this.F;
        i0 i0Var = this.f5000i;
        ac.g.j(i0Var);
        androidx.media3.exoplayer.dash.b bVar6 = new androidx.media3.exoplayer.dash.b(i10, cVar, bVar3, intValue, interfaceC0042a, iVar, cVar2, aVar2, bVar4, aVar, j11, hVar, bVar2, bVar5, cVar3, i0Var);
        this.C.put(i10, bVar6);
        return bVar6;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final k g() {
        return this.f4495p;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void h() {
        this.G.c();
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(androidx.media3.exoplayer.source.h hVar) {
        androidx.media3.exoplayer.dash.b bVar = (androidx.media3.exoplayer.dash.b) hVar;
        androidx.media3.exoplayer.dash.d dVar = bVar.u;
        dVar.f4579q = true;
        dVar.f4574d.removeCallbacksAndMessages(null);
        for (u2.h<androidx.media3.exoplayer.dash.a> hVar2 : bVar.A) {
            hVar2.B(bVar);
        }
        bVar.f4543z = null;
        this.C.remove(bVar.f4527a);
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void t(e2.i iVar) {
        this.J = iVar;
        Looper myLooper = Looper.myLooper();
        i0 i0Var = this.f5000i;
        ac.g.j(i0Var);
        androidx.media3.exoplayer.drm.c cVar = this.u;
        cVar.b(myLooper, i0Var);
        cVar.e();
        if (this.f4496q) {
            A(false);
            return;
        }
        this.H = this.f4497r.a();
        this.I = new Loader("DashMediaSource");
        this.L = y.k(null);
        B();
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void w() {
        l2.c cVar;
        this.Q = false;
        this.H = null;
        Loader loader = this.I;
        if (loader != null) {
            loader.e(null);
            this.I = null;
        }
        this.R = 0L;
        this.S = 0L;
        if (this.f4496q) {
            cVar = this.P;
        } else {
            cVar = null;
        }
        this.P = cVar;
        this.N = this.O;
        this.K = null;
        Handler handler = this.L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.L = null;
        }
        this.T = -9223372036854775807L;
        this.U = 0;
        this.V = -9223372036854775807L;
        this.W = 0;
        this.C.clear();
        k2.b bVar = this.f4501w;
        bVar.f20563a.clear();
        bVar.f20564b.clear();
        bVar.f20565c.clear();
        this.u.a();
    }

    public final void y() {
        boolean z10;
        long j10;
        Loader loader = this.I;
        a aVar = new a();
        Object obj = y2.a.f36477b;
        synchronized (obj) {
            z10 = y2.a.f36478c;
        }
        if (z10) {
            synchronized (obj) {
                if (y2.a.f36478c) {
                    j10 = y2.a.f36479d;
                } else {
                    j10 = -9223372036854775807L;
                }
            }
            this.T = j10;
            A(true);
            return;
        }
        if (loader == null) {
            loader = new Loader("SntpClient");
        }
        loader.f(new a.c(), new a.b(aVar), 1);
    }

    public final void z(androidx.media3.exoplayer.upstream.c<?> cVar, long j10, long j11) {
        long j12 = cVar.f5230a;
        e2.h hVar = cVar.f5233d;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f4500v.getClass();
        this.f4503y.d(jVar, cVar.f5232c);
    }
}
