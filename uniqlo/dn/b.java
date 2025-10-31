package dn;

import a2.l;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.k;
import androidx.media3.common.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.n;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import com.uniqlo.sg.catalogue.R;
import d2.j;
import d2.y;
import dn.a;
import fo.u1;
import h2.a1;
import h2.b1;
import h2.d0;
import h2.d1;
import h2.i0;
import h2.k;
import h2.k1;
import h2.m;
import h2.q;
import h2.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import w2.h;
import wd.r;

/* compiled from: CustomVideoPlayer.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f12140a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f12141b;

    /* renamed from: c, reason: collision with root package name */
    public d0 f12142c;

    /* renamed from: d, reason: collision with root package name */
    public h f12143d;

    /* renamed from: e, reason: collision with root package name */
    public p.c f12144e;

    /* renamed from: f, reason: collision with root package name */
    public p.c f12145f;

    /* renamed from: g, reason: collision with root package name */
    public PlayerView f12146g;

    public b(@NotNull Context context, @NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        this.f12140a = context;
        this.f12141b = okHttpClient;
    }

    public static void a(b bVar, PlayerView view, String url, h data, boolean z10, boolean z11, p.c cVar, u1 u1Var, boolean z12, int i10) {
        boolean z13;
        boolean z14;
        p.c cVar2;
        boolean z15;
        int i11;
        String str;
        i.a factory;
        boolean z16;
        b1 f10;
        boolean z17;
        h.c cVar3;
        if ((i10 & 8) != 0) {
            z13 = true;
        } else {
            z13 = z10;
        }
        if ((i10 & 16) != 0) {
            z14 = true;
        } else {
            z14 = z11;
        }
        e eVar = null;
        if ((i10 & 32) != 0) {
            cVar2 = null;
        } else {
            cVar2 = cVar;
        }
        if ((i10 & 64) == 0) {
            eVar = u1Var;
        }
        if ((i10 & 128) != 0) {
            z15 = false;
        } else {
            z15 = z12;
        }
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(data, "data");
        if (bVar.f12146g != view) {
            bVar.e();
            bVar.f12143d = data;
            d0 d0Var = bVar.f12142c;
            Context context = bVar.f12140a;
            if (d0Var == null) {
                s sVar = new s(context);
                x2.e eVar2 = new x2.e();
                h2.i.j("bufferForPlaybackMs", 1500, 0, "0");
                h2.i.j("bufferForPlaybackAfterRebufferMs", 3000, 0, "0");
                h2.i.j("minBufferMs", 20000, 1500, "bufferForPlaybackMs");
                h2.i.j("minBufferMs", 20000, 3000, "bufferForPlaybackAfterRebufferMs");
                h2.i.j("maxBufferMs", 20000, 20000, "minBufferMs");
                h2.i iVar = new h2.i(eVar2, 20000, 20000, 1500, 3000, true);
                Intrinsics.checkNotNullExpressionValue(iVar, "build(...)");
                ac.g.i(!sVar.f15421t);
                sVar.f15408f = new m(iVar, 0);
                w2.h hVar = new w2.h(context);
                synchronized (hVar.f33759c) {
                    cVar3 = hVar.f33763g;
                }
                cVar3.getClass();
                h.c.a aVar = new h.c.a(cVar3);
                aVar.l();
                Context context2 = hVar.f33760d;
                Intrinsics.c(context2);
                aVar.n(context2);
                hVar.m(new h.c(aVar));
                ac.g.i(!sVar.f15421t);
                sVar.f15407e = new q(hVar, 0);
                final k kVar = new k(context);
                kVar.f15345c = true;
                ac.g.i(!sVar.f15421t);
                sVar.f15405c = new r() { // from class: h2.p
                    @Override // wd.r
                    public final Object get() {
                        return kVar;
                    }
                };
                ac.g.i(!sVar.f15421t);
                sVar.f15421t = true;
                bVar.f12142c = new d0(sVar);
            }
            d0 d0Var2 = bVar.f12142c;
            if (d0Var2 != null) {
                d0Var2.B0();
                final float g4 = y.g(0.0f, 0.0f, 1.0f);
                float f11 = d0Var2.f15184a0;
                j<p.c> jVar = d0Var2.f15202l;
                int i12 = 2;
                if (f11 != g4) {
                    d0Var2.f15184a0 = g4;
                    d0Var2.t0(Float.valueOf(d0Var2.A.f15180g * g4), 1, 2);
                    jVar.e(22, new j.a() { // from class: h2.u
                        @Override // d2.j.a
                        public final void invoke(Object obj) {
                            ((p.c) obj).E(g4);
                        }
                    });
                }
                d0Var2.v0(z14);
                if (z13) {
                    i11 = 2;
                } else {
                    i11 = 0;
                }
                d0Var2.I(i11);
                if (z15) {
                    view.setResizeMode(4);
                }
                if (cVar2 == null) {
                    cVar2 = new c();
                }
                bVar.f12144e = cVar2;
                jVar.a(cVar2);
                if (eVar == null) {
                    eVar = new e();
                }
                bVar.f12145f = eVar;
                jVar.a(eVar);
                a.C0164a c0164a = new a.C0164a(bVar.f12141b);
                String string = context.getString(R.string.text_app_name);
                try {
                    str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException unused) {
                    str = "?";
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append("/");
                sb2.append(str);
                sb2.append(" (Linux;Android ");
                c0164a.f12139b = a0.a.n(sb2, Build.VERSION.RELEASE, ") AndroidXMedia3/1.0.2");
                Uri parse = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(parse, "parse(this)");
                int D = y.D(parse);
                if (D != 0) {
                    if (D != 1) {
                        if (D != 2) {
                            factory = new n.b(c0164a, new b3.j());
                        } else {
                            factory = new HlsMediaSource.Factory(c0164a);
                        }
                    } else {
                        factory = new SsMediaSource.Factory(c0164a);
                    }
                } else {
                    factory = new DashMediaSource.Factory(c0164a);
                }
                i.a c10 = factory.c(new d());
                androidx.media3.common.k kVar2 = androidx.media3.common.k.f4008i;
                k.a aVar2 = new k.a();
                aVar2.f4021b = parse;
                i a10 = c10.a(aVar2.a());
                Intrinsics.checkNotNullExpressionValue(a10, "createMediaSource(...)");
                d0Var2.B0();
                List singletonList = Collections.singletonList(a10);
                d0Var2.B0();
                int l02 = d0Var2.l0();
                long Z = d0Var2.Z();
                d0Var2.H++;
                ArrayList arrayList = d0Var2.f15205o;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    for (int i13 = size - 1; i13 >= 0; i13--) {
                        d0Var2.f15205o.remove(i13);
                    }
                    d0Var2.M = d0Var2.M.b(size);
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i14 = 0; i14 < singletonList.size(); i14++) {
                    a1.c cVar4 = new a1.c((i) singletonList.get(i14), d0Var2.f15206p);
                    arrayList2.add(cVar4);
                    arrayList.add(i14 + 0, new d0.d(cVar4.f15130a.f5050w, cVar4.f15131b));
                }
                d0Var2.M = d0Var2.M.e(arrayList2.size());
                d1 d1Var = new d1(d0Var2.f15205o, d0Var2.M);
                if (!d1Var.p() && -1 >= d1Var.f15223f) {
                    throw new IllegalSeekPositionException();
                }
                b1 p02 = d0Var2.p0(d0Var2.f15197i0, d1Var, d0Var2.q0(d1Var, l02, Z));
                int i15 = p02.f15148e;
                if (l02 != -1) {
                    z16 = true;
                    if (i15 != 1) {
                        if (d1Var.p() || l02 >= d1Var.f15223f) {
                            i12 = 4;
                        }
                        f10 = p02.f(i12);
                        long K = y.K(Z);
                        t2.p pVar = d0Var2.M;
                        i0 i0Var = d0Var2.f15200k;
                        i0Var.getClass();
                        i0Var.f15296p.j(17, new i0.a(arrayList2, pVar, l02, K)).a();
                        if (d0Var2.f15197i0.f15145b.f156a.equals(f10.f15145b.f156a) && !d0Var2.f15197i0.f15144a.p()) {
                            z17 = z16;
                        } else {
                            z17 = false;
                        }
                        d0Var2.z0(f10, 0, 1, false, z17, 4, d0Var2.k0(f10), -1, false);
                        d0Var2.d0(data.f12153a, data.f12154b, false);
                        d0Var2.e();
                    }
                } else {
                    z16 = true;
                }
                i12 = i15;
                f10 = p02.f(i12);
                long K2 = y.K(Z);
                t2.p pVar2 = d0Var2.M;
                i0 i0Var2 = d0Var2.f15200k;
                i0Var2.getClass();
                i0Var2.f15296p.j(17, new i0.a(arrayList2, pVar2, l02, K2)).a();
                if (d0Var2.f15197i0.f15145b.f156a.equals(f10.f15145b.f156a)) {
                }
                z17 = false;
                d0Var2.z0(f10, 0, 1, false, z17, 4, d0Var2.k0(f10), -1, false);
                d0Var2.d0(data.f12153a, data.f12154b, false);
                d0Var2.e();
            }
            bVar.f12146g = view;
            if (view != null) {
                view.setPlayer(bVar.f12142c);
            }
        }
    }

    public final void b() {
        String str;
        int i10;
        boolean z10;
        AudioTrack audioTrack;
        e();
        d0 d0Var = this.f12142c;
        if (d0Var != null) {
            StringBuilder sb2 = new StringBuilder("Release ");
            sb2.append(Integer.toHexString(System.identityHashCode(d0Var)));
            sb2.append(" [AndroidXMedia3/1.0.2] [");
            sb2.append(y.f11365e);
            sb2.append("] [");
            HashSet<String> hashSet = l.f154a;
            synchronized (l.class) {
                str = l.f155b;
            }
            sb2.append(str);
            sb2.append("]");
            d2.k.e("ExoPlayerImpl", sb2.toString());
            d0Var.B0();
            if (y.f11361a < 21 && (audioTrack = d0Var.P) != null) {
                audioTrack.release();
                d0Var.P = null;
            }
            d0Var.f15215z.a();
            k1 k1Var = d0Var.B;
            k1.b bVar = k1Var.f15350e;
            if (bVar != null) {
                try {
                    k1Var.f15346a.unregisterReceiver(bVar);
                } catch (RuntimeException e10) {
                    d2.k.g("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
                }
                k1Var.f15350e = null;
            }
            d0Var.C.getClass();
            d0Var.D.getClass();
            h2.d dVar = d0Var.A;
            dVar.f15176c = null;
            dVar.a();
            i0 i0Var = d0Var.f15200k;
            synchronized (i0Var) {
                i10 = 7;
                int i11 = 1;
                if (!i0Var.H && i0Var.f15298r.getThread().isAlive()) {
                    i0Var.f15296p.g(7);
                    i0Var.f0(new q(i0Var, i11), i0Var.D);
                    z10 = i0Var.H;
                }
                z10 = true;
            }
            if (!z10) {
                d0Var.f15202l.e(10, new a2.b(i10));
            }
            d0Var.f15202l.d();
            d0Var.f15196i.e();
            d0Var.f15210t.h(d0Var.f15208r);
            b1 f10 = d0Var.f15197i0.f(1);
            d0Var.f15197i0 = f10;
            b1 a10 = f10.a(f10.f15145b);
            d0Var.f15197i0 = a10;
            a10.f15158p = a10.f15160r;
            d0Var.f15197i0.f15159q = 0L;
            d0Var.f15208r.a();
            d0Var.h.c();
            d0Var.s0();
            Surface surface = d0Var.R;
            if (surface != null) {
                surface.release();
                d0Var.R = null;
            }
            d0Var.f15188c0 = c2.b.f7059b;
        }
        this.f12142c = null;
    }

    public final void c() {
        d0 d0Var;
        boolean z10;
        Throwable cause;
        h hVar = this.f12143d;
        if (hVar != null && (d0Var = this.f12142c) != null && d0Var.j() && !hVar.f12155c) {
            ExoPlaybackException v4 = d0Var.v();
            boolean z11 = false;
            if (v4 != null && (cause = v4.getCause()) != null) {
                z10 = cause instanceof VideoAutoPlayException;
            } else {
                z10 = false;
            }
            hVar.f12154b = d0Var.Z();
            hVar.f12153a = d0Var.G();
            if (d0Var.z() == 4 && !z10) {
                z11 = true;
            }
            hVar.f12155c = z11;
        }
        d0 d0Var2 = this.f12142c;
        if (d0Var2 != null) {
            d0Var2.b();
        }
    }

    public final void d() {
        d0 d0Var = this.f12142c;
        if (d0Var != null) {
            d0Var.f();
        }
    }

    public final void e() {
        d0 d0Var;
        d0 d0Var2;
        c();
        this.f12143d = null;
        PlayerView playerView = this.f12146g;
        if (playerView != null) {
            playerView.setPlayer(null);
        }
        this.f12146g = null;
        p.c cVar = this.f12144e;
        if (cVar != null && (d0Var2 = this.f12142c) != null) {
            d0Var2.E(cVar);
        }
        this.f12144e = null;
        p.c cVar2 = this.f12145f;
        if (cVar2 != null && (d0Var = this.f12142c) != null) {
            d0Var.E(cVar2);
        }
        this.f12145f = null;
    }
}
