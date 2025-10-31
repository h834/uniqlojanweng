package i2;

import ag.i;
import ag.k0;
import android.app.Application;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.protobuf.u;
import com.google.protobuf.w;
import d2.j;
import ee.b;
import io.grpc.b;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import mp.g0;
import mp.o;
import qf.a;
import qf.p;
import rh.c;
import rh.d;
import rh.e;
import rh.f;
import rp.b;
import sp.c;
import w2.h;
import xd.m0;
import xd.n0;
import xd.t;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements j.a, h.g.a, fq.a, fq.c, z9.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16775a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16776b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16777c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f16775a = i10;
        this.f16776b = obj;
        this.f16777c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    @Override // w2.h.g.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final n0 a(int i10, androidx.media3.common.u uVar, int[] iArr) {
        int i11;
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Point point;
        int i18;
        int i19;
        boolean z11;
        boolean z12;
        h.c cVar = (h.c) this.f16776b;
        int[] iArr2 = (int[]) this.f16777c;
        m0<Integer> m0Var = w2.h.f33757j;
        int i20 = iArr2[i10];
        int i21 = cVar.f4277q;
        int i22 = -1;
        if (i21 != Integer.MAX_VALUE && (i14 = cVar.f4278r) != Integer.MAX_VALUE) {
            int i23 = Integer.MAX_VALUE;
            for (int i24 = 0; i24 < uVar.f4240a; i24++) {
                androidx.media3.common.i iVar = uVar.f4243d[i24];
                int i25 = iVar.f3977y;
                if (i25 > 0 && (i15 = iVar.f3978z) > 0) {
                    if (cVar.f4279s) {
                        if (i25 > i15) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i21 > i14) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z11 != z12) {
                            i17 = i21;
                            i16 = i14;
                            if (i25 * i17 < i15 * i16) {
                                int i26 = d2.y.f11361a;
                                point = new Point(i16, ((r14 + i25) - 1) / i25);
                            } else {
                                int i27 = d2.y.f11361a;
                                point = new Point(((r13 + i15) - 1) / i15, i17);
                            }
                            i18 = iVar.f3977y;
                            i19 = i18 * i15;
                            if (i18 >= ((int) (point.x * 0.98f)) && i15 >= ((int) (point.y * 0.98f)) && i19 < i23) {
                                i23 = i19;
                            }
                        }
                    }
                    i16 = i21;
                    i17 = i14;
                    if (i25 * i17 < i15 * i16) {
                    }
                    i18 = iVar.f3977y;
                    i19 = i18 * i15;
                    if (i18 >= ((int) (point.x * 0.98f))) {
                        i23 = i19;
                    }
                }
            }
            i11 = i23;
        } else {
            i11 = a.e.API_PRIORITY_OTHER;
        }
        t.b bVar = xd.t.f35504b;
        t.a aVar = new t.a();
        int i28 = 0;
        while (i28 < uVar.f4240a) {
            androidx.media3.common.i iVar2 = uVar.f4243d[i28];
            int i29 = iVar2.f3977y;
            if (i29 != i22 && (i13 = iVar2.f3978z) != i22) {
                i12 = i29 * i13;
            } else {
                i12 = i22;
            }
            if (i11 != Integer.MAX_VALUE && (i12 == i22 || i12 > i11)) {
                z10 = false;
            } else {
                z10 = true;
            }
            aVar.b(new h.C0491h(i10, uVar, i28, cVar, iArr[i28], i20, z10));
            i28++;
            i22 = -1;
        }
        return aVar.e();
    }

    @Override // fq.c, ba.g
    public final Object apply(Object obj) {
        String str;
        ag.z zVar = (ag.z) this.f16776b;
        rh.b bVar = (rh.b) this.f16777c;
        ag.b0 b0Var = (ag.b0) obj;
        ag.c cVar = zVar.f978e;
        cVar.getClass();
        mp.t.E("Fetching campaigns from service.");
        k0 k0Var = cVar.f859e;
        k0Var.getClass();
        try {
            zb.a.a(k0Var.f915a);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException e10) {
            e10.printStackTrace();
        }
        ag.p pVar = cVar.f855a.get();
        d.b L = rh.d.L();
        fe.f fVar = cVar.f856b;
        fVar.a();
        String str2 = fVar.f13784c.f13798e;
        L.s();
        rh.d.G((rh.d) L.f10483b, str2);
        w.e H = bVar.H();
        L.s();
        rh.d.H((rh.d) L.f10483b, H);
        b.a K = ee.b.K();
        String valueOf = String.valueOf(Build.VERSION.SDK_INT);
        K.s();
        ee.b.I((ee.b) K.f10483b, valueOf);
        String locale = Locale.getDefault().toString();
        K.s();
        ee.b.J((ee.b) K.f10483b, locale);
        String id2 = TimeZone.getDefault().getID();
        K.s();
        ee.b.H((ee.b) K.f10483b, id2);
        Application application = cVar.f857c;
        boolean z10 = false;
        try {
            str = application.getPackageManager().getPackageInfo(application.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("FIAM.Headless", "Error finding versionName : " + e11.getMessage());
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            K.s();
            ee.b.G((ee.b) K.f10483b, str);
        }
        ee.b q10 = K.q();
        L.s();
        rh.d.I((rh.d) L.f10483b, q10);
        c.b J = rh.c.J();
        fe.f fVar2 = cVar.f856b;
        fVar2.a();
        String str3 = fVar2.f13784c.f13795b;
        J.s();
        rh.c.G((rh.c) J.f10483b, str3);
        String a10 = b0Var.a();
        J.s();
        rh.c.H((rh.c) J.f10483b, a10);
        String a11 = b0Var.b().a();
        J.s();
        rh.c.I((rh.c) J.f10483b, a11);
        rh.c q11 = J.q();
        L.s();
        rh.d.J((rh.d) L.f10483b, q11);
        rh.d q12 = L.q();
        f.a aVar = pVar.f938a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        io.grpc.b bVar2 = aVar.f31311b;
        bVar2.getClass();
        if (timeUnit != null) {
            mp.o oVar = new mp.o(timeUnit.toNanos(30000L));
            b.a b9 = io.grpc.b.b(bVar2);
            b9.f17189a = oVar;
            io.grpc.b bVar3 = new io.grpc.b(b9);
            mp.b bVar4 = aVar.f31310a;
            aj.t.t(bVar4, AppsFlyerProperties.CHANNEL);
            mp.g0<rh.d, rh.e> g0Var = rh.f.f29689a;
            if (g0Var == null) {
                synchronized (rh.f.class) {
                    g0Var = rh.f.f29689a;
                    if (g0Var == null) {
                        g0.b bVar5 = g0.b.UNARY;
                        String a12 = mp.g0.a("google.internal.firebase.inappmessaging.v1.sdkserving.InAppMessagingSdkServing", "FetchEligibleCampaigns");
                        rh.d K2 = rh.d.K();
                        com.google.protobuf.m mVar = rp.b.f30030a;
                        g0Var = new mp.g0<>(bVar5, a12, new b.a(K2), new b.a(rh.e.H()), true);
                        rh.f.f29689a = g0Var;
                    }
                }
            }
            Logger logger = sp.c.f31312a;
            c.d dVar = new c.d();
            b.a b10 = io.grpc.b.b(bVar3.c(sp.c.f31314c, c.EnumC0437c.BLOCKING));
            b10.f17190b = dVar;
            mp.d b11 = bVar4.b(g0Var, new io.grpc.b(b10));
            try {
                try {
                    c.a b12 = sp.c.b(b11, q12);
                    while (!b12.isDone()) {
                        try {
                            dVar.a();
                        } catch (InterruptedException e12) {
                            z10 = true;
                            b11.a("Thread interrupted", e12);
                        }
                    }
                    dVar.shutdown();
                    rh.e eVar = (rh.e) sp.c.c(b12);
                    long I = eVar.I();
                    dg.a aVar2 = cVar.f858d;
                    if (I >= TimeUnit.MINUTES.toMillis(1L) + aVar2.a()) {
                        if (eVar.I() <= TimeUnit.DAYS.toMillis(3L) + aVar2.a()) {
                            return eVar;
                        }
                    }
                    u.a aVar3 = (u.a) eVar.w(u.f.NEW_BUILDER);
                    aVar3.t(eVar);
                    e.b bVar6 = (e.b) aVar3;
                    long millis = TimeUnit.DAYS.toMillis(1L) + aVar2.a();
                    bVar6.s();
                    rh.e.G((rh.e) bVar6.f10483b, millis);
                    return bVar6.q();
                } finally {
                    if (0 != 0) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Error | RuntimeException e13) {
                sp.c.a(b11, e13);
                throw null;
            }
        }
        o.a aVar4 = mp.o.f23527d;
        throw new NullPointerException("units");
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16775a) {
            case 0:
                ((b) obj).getClass();
                return;
            case 1:
                ((b) obj).getClass();
                return;
            case 2:
                ((b) obj).getClass();
                return;
            default:
                androidx.media3.common.y yVar = (androidx.media3.common.y) this.f16777c;
                ((b) obj).b(yVar);
                int i10 = yVar.f4322a;
                return;
        }
    }

    @Override // fq.a
    public final void run() {
        int i10 = this.f16775a;
        Object obj = this.f16777c;
        Object obj2 = this.f16776b;
        switch (i10) {
            case 5:
                ((ag.e) obj2).f869d = (rh.e) obj;
                return;
            default:
                ag.m mVar = (ag.m) obj2;
                final p.b bVar = (p.b) obj;
                final ag.g0 g0Var = mVar.f926f;
                g0Var.getClass();
                final eg.i iVar = mVar.h;
                if (!iVar.f12938b.f12926c) {
                    g0Var.f884c.getId().addOnSuccessListener(g0Var.f888g, new OnSuccessListener() { // from class: ag.f0
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj3) {
                            g0 g0Var2 = g0.this;
                            g0Var2.getClass();
                            qf.a0 a0Var = (qf.a0) g0.h.get(bVar);
                            a.b a10 = g0Var2.a(iVar, (String) obj3);
                            a10.s();
                            qf.a.J((qf.a) a10.f10483b, a0Var);
                            ((a1.g) g0Var2.f882a).d(a10.q().p());
                        }
                    });
                }
                ag.i iVar2 = g0Var.f887f;
                for (i.c cVar : iVar2.f895d.values()) {
                    cVar.getClass();
                    iVar2.f892a.execute(new m2.b(2, cVar, iVar, bVar));
                }
                return;
        }
    }
}
