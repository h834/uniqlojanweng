package xg;

import android.content.Context;
import android.text.TextUtils;
import androidx.activity.n;
import ba.i;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import com.google.protobuf.u;
import fe.f;
import h2.u0;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import og.a;
import pg.e;
import pg.u;
import yg.c;
import yg.g;
import yg.h;
import yg.i;
import yg.j;
import yg.m;

/* compiled from: TransportManager.java */
/* loaded from: classes2.dex */
public final class d implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f35710a;

    /* renamed from: d, reason: collision with root package name */
    public f f35713d;

    /* renamed from: e, reason: collision with root package name */
    public ng.c f35714e;

    /* renamed from: f, reason: collision with root package name */
    public gg.c f35715f;

    /* renamed from: i, reason: collision with root package name */
    public fg.b<i> f35716i;

    /* renamed from: p, reason: collision with root package name */
    public a f35717p;

    /* renamed from: r, reason: collision with root package name */
    public Context f35719r;

    /* renamed from: s, reason: collision with root package name */
    public pg.a f35720s;

    /* renamed from: t, reason: collision with root package name */
    public c f35721t;
    public og.a u;

    /* renamed from: v, reason: collision with root package name */
    public c.b f35722v;

    /* renamed from: w, reason: collision with root package name */
    public String f35723w;

    /* renamed from: x, reason: collision with root package name */
    public String f35724x;

    /* renamed from: z, reason: collision with root package name */
    public static final rg.a f35709z = rg.a.d();
    public static final d A = new d();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue<b> f35711b = new ConcurrentLinkedQueue<>();

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f35712c = new AtomicBoolean(false);

    /* renamed from: y, reason: collision with root package name */
    public boolean f35725y = false;

    /* renamed from: q, reason: collision with root package name */
    public final ThreadPoolExecutor f35718q = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public d() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f35710a = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    public static String a(j jVar) {
        long j10;
        String str;
        if (jVar.k()) {
            return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", jVar.l().V(), new DecimalFormat("#.####").format(r11.U() / 1000.0d));
        }
        if (jVar.m()) {
            h n10 = jVar.n();
            if (n10.k0()) {
                j10 = n10.b0();
            } else {
                j10 = 0;
            }
            if (n10.g0()) {
                str = String.valueOf(n10.W());
            } else {
                str = "UNKNOWN";
            }
            return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", n10.d0(), str, new DecimalFormat("#.####").format(j10 / 1000.0d));
        }
        if (jVar.i()) {
            g o10 = jVar.o();
            return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(o10.O()), Integer.valueOf(o10.L()), Integer.valueOf(o10.K()));
        }
        return "log";
    }

    public final void b(yg.i iVar) {
        if (iVar.k()) {
            this.u.b(com.google.firebase.perf.util.a.TRACE_EVENT_RATE_LIMITED.toString());
        } else if (iVar.m()) {
            this.u.b(com.google.firebase.perf.util.a.NETWORK_TRACE_EVENT_RATE_LIMITED.toString());
        }
    }

    public final void c(m mVar, yg.d dVar) {
        this.f35718q.execute(new u0(6, this, mVar, dVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x031d, code lost:
    
        if (xg.c.a(r0.l().W()) == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x04be, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x037b, code lost:
    
        if (pg.a.q(r9) != false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03fe, code lost:
    
        if (xg.c.a(r0.l().W()) == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x04bc, code lost:
    
        if (xg.c.a(r0.n().X()) == false) goto L192;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(i.b bVar, yg.d dVar) {
        ng.c cVar;
        Object emptyMap;
        boolean z10;
        boolean z11;
        pg.i iVar;
        double doubleValue;
        boolean z12;
        e eVar;
        double doubleValue2;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean a10;
        boolean z16;
        u uVar;
        double doubleValue3;
        boolean z17;
        String format;
        String str;
        boolean z18;
        boolean z19 = true;
        if (!this.f35712c.get()) {
            ConcurrentHashMap concurrentHashMap = this.f35710a;
            int intValue = ((Integer) concurrentHashMap.get("KEY_AVAILABLE_TRACES_FOR_CACHING")).intValue();
            int intValue2 = ((Integer) concurrentHashMap.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING")).intValue();
            int intValue3 = ((Integer) concurrentHashMap.get("KEY_AVAILABLE_GAUGES_FOR_CACHING")).intValue();
            if (bVar.k() && intValue > 0) {
                concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(intValue - 1));
            } else if (bVar.m() && intValue2 > 0) {
                concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(intValue2 - 1));
            } else if (bVar.i() && intValue3 > 0) {
                concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(intValue3 - 1));
            } else {
                f35709z.b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", a(bVar), Integer.valueOf(intValue), Integer.valueOf(intValue2), Integer.valueOf(intValue3));
                z18 = false;
                if (!z18) {
                    f35709z.b("Transport is not initialized yet, %s will be queued for to be dispatched later", a(bVar));
                    this.f35711b.add(new b(bVar, dVar));
                    return;
                }
                return;
            }
            z18 = true;
            if (!z18) {
            }
        } else {
            rg.a aVar = f35709z;
            if (this.f35720s.p() && (!((yg.c) this.f35722v.f10483b).O() || this.f35725y)) {
                try {
                    str = (String) Tasks.await(this.f35715f.getId(), 60000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e10) {
                    aVar.c("Task to retrieve Installation Id is interrupted: %s", e10.getMessage());
                    str = null;
                    if (TextUtils.isEmpty(str)) {
                    }
                    c.b bVar2 = this.f35722v;
                    bVar2.s();
                    yg.c.H((yg.c) bVar2.f10483b, dVar);
                    if (!bVar.k()) {
                    }
                    MessageType messagetype = bVar2.f10482a;
                    messagetype.getClass();
                    u.a aVar2 = (u.a) messagetype.w(u.f.NEW_BUILDER);
                    aVar2.f10483b = bVar2.r();
                    bVar2 = (c.b) aVar2;
                    if (this.f35714e == null) {
                        rg.a aVar3 = ng.c.f24417e;
                        this.f35714e = (ng.c) f.d().b(ng.c.class);
                    }
                    cVar = this.f35714e;
                    if (cVar == null) {
                    }
                    bVar2.s();
                    yg.c.I((yg.c) bVar2.f10483b).putAll(emptyMap);
                    bVar.s();
                    yg.i.G((yg.i) bVar.f10483b, bVar2.q());
                    yg.i q10 = bVar.q();
                    if (this.f35720s.p()) {
                    }
                    z16 = false;
                    if (z16) {
                    }
                } catch (ExecutionException e11) {
                    aVar.c("Unable to retrieve Installation Id: %s", e11.getMessage());
                    str = null;
                    if (TextUtils.isEmpty(str)) {
                    }
                    c.b bVar22 = this.f35722v;
                    bVar22.s();
                    yg.c.H((yg.c) bVar22.f10483b, dVar);
                    if (!bVar.k()) {
                    }
                    MessageType messagetype2 = bVar22.f10482a;
                    messagetype2.getClass();
                    u.a aVar22 = (u.a) messagetype2.w(u.f.NEW_BUILDER);
                    aVar22.f10483b = bVar22.r();
                    bVar22 = (c.b) aVar22;
                    if (this.f35714e == null) {
                    }
                    cVar = this.f35714e;
                    if (cVar == null) {
                    }
                    bVar22.s();
                    yg.c.I((yg.c) bVar22.f10483b).putAll(emptyMap);
                    bVar.s();
                    yg.i.G((yg.i) bVar.f10483b, bVar22.q());
                    yg.i q102 = bVar.q();
                    if (this.f35720s.p()) {
                    }
                    z16 = false;
                    if (z16) {
                    }
                } catch (TimeoutException e12) {
                    aVar.c("Task to retrieve Installation Id is timed out: %s", e12.getMessage());
                    str = null;
                    if (TextUtils.isEmpty(str)) {
                    }
                    c.b bVar222 = this.f35722v;
                    bVar222.s();
                    yg.c.H((yg.c) bVar222.f10483b, dVar);
                    if (!bVar.k()) {
                    }
                    MessageType messagetype22 = bVar222.f10482a;
                    messagetype22.getClass();
                    u.a aVar222 = (u.a) messagetype22.w(u.f.NEW_BUILDER);
                    aVar222.f10483b = bVar222.r();
                    bVar222 = (c.b) aVar222;
                    if (this.f35714e == null) {
                    }
                    cVar = this.f35714e;
                    if (cVar == null) {
                    }
                    bVar222.s();
                    yg.c.I((yg.c) bVar222.f10483b).putAll(emptyMap);
                    bVar.s();
                    yg.i.G((yg.i) bVar.f10483b, bVar222.q());
                    yg.i q1022 = bVar.q();
                    if (this.f35720s.p()) {
                    }
                    z16 = false;
                    if (z16) {
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    c.b bVar3 = this.f35722v;
                    bVar3.s();
                    yg.c.J((yg.c) bVar3.f10483b, str);
                } else {
                    aVar.f("Firebase Installation Id is empty, contact Firebase Support for debugging.");
                }
            }
            c.b bVar2222 = this.f35722v;
            bVar2222.s();
            yg.c.H((yg.c) bVar2222.f10483b, dVar);
            if (!bVar.k() || bVar.m()) {
                MessageType messagetype222 = bVar2222.f10482a;
                messagetype222.getClass();
                u.a aVar2222 = (u.a) messagetype222.w(u.f.NEW_BUILDER);
                aVar2222.f10483b = bVar2222.r();
                bVar2222 = (c.b) aVar2222;
                if (this.f35714e == null && this.f35712c.get()) {
                    rg.a aVar32 = ng.c.f24417e;
                    this.f35714e = (ng.c) f.d().b(ng.c.class);
                }
                cVar = this.f35714e;
                if (cVar == null) {
                    emptyMap = new HashMap(cVar.f24418a);
                } else {
                    emptyMap = Collections.emptyMap();
                }
                bVar2222.s();
                yg.c.I((yg.c) bVar2222.f10483b).putAll(emptyMap);
            }
            bVar.s();
            yg.i.G((yg.i) bVar.f10483b, bVar2222.q());
            yg.i q10222 = bVar.q();
            if (this.f35720s.p()) {
                f35709z.e("Performance collection is not enabled, dropping %s", a(q10222));
            } else if (!q10222.K().O()) {
                f35709z.g("App Instance ID is null or empty, dropping %s", a(q10222));
            } else {
                Context context = this.f35719r;
                ArrayList arrayList = new ArrayList();
                if (q10222.k()) {
                    arrayList.add(new tg.d(q10222.l()));
                }
                if (q10222.m()) {
                    arrayList.add(new tg.c(q10222.n(), context));
                }
                if (q10222.L()) {
                    arrayList.add(new tg.a(q10222.K()));
                }
                if (q10222.i()) {
                    arrayList.add(new tg.b(q10222.o()));
                }
                if (arrayList.isEmpty()) {
                    rg.a.d().a("No validators found for PerfMetric.");
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((tg.e) it.next()).a()) {
                        }
                    }
                    z10 = true;
                    if (z10) {
                        f35709z.g("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", a(q10222));
                    } else {
                        c cVar2 = this.f35721t;
                        cVar2.getClass();
                        if (q10222.k()) {
                            pg.a aVar4 = cVar2.f35693a;
                            aVar4.getClass();
                            synchronized (pg.u.class) {
                                if (pg.u.f27488b == null) {
                                    pg.u.f27488b = new pg.u();
                                }
                                uVar = pg.u.f27488b;
                            }
                            RemoteConfigManager remoteConfigManager = aVar4.f27465a;
                            uVar.getClass();
                            com.google.firebase.perf.util.f<Double> fVar = remoteConfigManager.getDouble("fpr_vc_trace_sampling_rate");
                            if (fVar.b() && pg.a.q(fVar.a().doubleValue())) {
                                aVar4.f27467c.d("com.google.firebase.perf.TraceSamplingRate", fVar.a().doubleValue());
                                doubleValue3 = fVar.a().doubleValue();
                            } else {
                                com.google.firebase.perf.util.f<Double> b9 = aVar4.b(uVar);
                                if (b9.b() && pg.a.q(b9.a().doubleValue())) {
                                    doubleValue3 = b9.a().doubleValue();
                                } else if (aVar4.f27465a.isLastFetchFailed()) {
                                    doubleValue3 = Double.valueOf(Double.valueOf(1.0d).doubleValue() / 1000.0d).doubleValue();
                                } else {
                                    doubleValue3 = Double.valueOf(1.0d).doubleValue();
                                }
                            }
                            if (cVar2.f35694b < doubleValue3) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (!z17) {
                            }
                        }
                        if (q10222.k() && q10222.l().V().startsWith("_st_") && q10222.l().P()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            pg.a aVar5 = cVar2.f35693a;
                            aVar5.getClass();
                            synchronized (e.class) {
                                if (e.f27471b == null) {
                                    e.f27471b = new e();
                                }
                                eVar = e.f27471b;
                            }
                            com.google.firebase.perf.util.f<Double> i10 = aVar5.i(eVar);
                            if (i10.b()) {
                                doubleValue2 = i10.a().doubleValue() / 100.0d;
                            }
                            com.google.firebase.perf.util.f<Double> fVar2 = aVar5.f27465a.getDouble("fpr_vc_fragment_sampling_rate");
                            if (fVar2.b() && pg.a.q(fVar2.a().doubleValue())) {
                                aVar5.f27467c.d("com.google.firebase.perf.FragmentSamplingRate", fVar2.a().doubleValue());
                                doubleValue2 = fVar2.a().doubleValue();
                            } else {
                                com.google.firebase.perf.util.f<Double> b10 = aVar5.b(eVar);
                                if (b10.b() && pg.a.q(b10.a().doubleValue())) {
                                    doubleValue2 = b10.a().doubleValue();
                                } else {
                                    doubleValue2 = Double.valueOf(0.0d).doubleValue();
                                }
                            }
                            if (cVar2.f35695c < doubleValue2) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                            }
                        }
                        if (q10222.m()) {
                            pg.a aVar6 = cVar2.f35693a;
                            aVar6.getClass();
                            synchronized (pg.i.class) {
                                if (pg.i.f27476b == null) {
                                    pg.i.f27476b = new pg.i();
                                }
                                iVar = pg.i.f27476b;
                            }
                            RemoteConfigManager remoteConfigManager2 = aVar6.f27465a;
                            iVar.getClass();
                            com.google.firebase.perf.util.f<Double> fVar3 = remoteConfigManager2.getDouble("fpr_vc_network_request_sampling_rate");
                            if (fVar3.b() && pg.a.q(fVar3.a().doubleValue())) {
                                aVar6.f27467c.d("com.google.firebase.perf.NetworkRequestSamplingRate", fVar3.a().doubleValue());
                                doubleValue = fVar3.a().doubleValue();
                            } else {
                                com.google.firebase.perf.util.f<Double> b11 = aVar6.b(iVar);
                                if (b11.b() && pg.a.q(b11.a().doubleValue())) {
                                    doubleValue = b11.a().doubleValue();
                                } else if (aVar6.f27465a.isLastFetchFailed()) {
                                    doubleValue = Double.valueOf(Double.valueOf(1.0d).doubleValue() / 1000.0d).doubleValue();
                                } else {
                                    doubleValue = Double.valueOf(1.0d).doubleValue();
                                }
                            }
                            if (cVar2.f35694b < doubleValue) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (!z12) {
                            }
                        }
                        boolean z20 = true;
                        if (!z20) {
                            b(q10222);
                            f35709z.e("Event dropped due to device sampling - %s", a(q10222));
                        } else {
                            c cVar3 = this.f35721t;
                            cVar3.getClass();
                            if ((q10222.k() && ((q10222.l().V().equals(com.google.firebase.perf.util.b.FOREGROUND_TRACE_NAME.toString()) || q10222.l().V().equals(com.google.firebase.perf.util.b.BACKGROUND_TRACE_NAME.toString())) && q10222.l().Q() > 0)) || q10222.i()) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (!z14) {
                                z15 = false;
                            } else {
                                if (q10222.m()) {
                                    a10 = cVar3.f35697e.a();
                                } else if (q10222.k()) {
                                    a10 = cVar3.f35696d.a();
                                } else {
                                    z15 = true;
                                }
                                z15 = !a10;
                            }
                            if (z15) {
                                b(q10222);
                                f35709z.e("Rate limited (per device) - %s", a(q10222));
                            } else {
                                z16 = true;
                                if (z16) {
                                    boolean k10 = q10222.k();
                                    rg.a aVar7 = f35709z;
                                    if (k10) {
                                        Object[] objArr = new Object[2];
                                        objArr[0] = a(q10222);
                                        String V = q10222.l().V();
                                        if (V.startsWith("_st_")) {
                                            format = String.format("%s/troubleshooting/trace/SCREEN_TRACE/%s?utm_source=%s&utm_medium=%s", ac.g.p(this.f35724x, this.f35723w), V, "perf-android-sdk", "android-ide");
                                        } else {
                                            format = String.format("%s/troubleshooting/trace/DURATION_TRACE/%s?utm_source=%s&utm_medium=%s", ac.g.p(this.f35724x, this.f35723w), V, "perf-android-sdk", "android-ide");
                                        }
                                        objArr[1] = format;
                                        aVar7.e("Logging %s. In a minute, visit the Firebase console to view your data: %s", objArr);
                                    } else {
                                        aVar7.e("Logging %s", a(q10222));
                                    }
                                    a aVar8 = this.f35717p;
                                    ba.h<yg.i> hVar = aVar8.f35690c;
                                    rg.a aVar9 = a.f35687d;
                                    if (hVar == null) {
                                        ba.i iVar2 = aVar8.f35689b.get();
                                        if (iVar2 != null) {
                                            aVar8.f35690c = iVar2.a(aVar8.f35688a, new ba.c("proto"), new a2.d(22));
                                        } else {
                                            aVar9.f("Flg TransportFactory is not available at the moment");
                                        }
                                    }
                                    ba.h<yg.i> hVar2 = aVar8.f35690c;
                                    if (hVar2 == null) {
                                        z19 = false;
                                    }
                                    if (!z19) {
                                        aVar9.f("Unable to dispatch event because Flg Transport is not available");
                                    } else {
                                        ba.a aVar10 = new ba.a(q10222, ba.e.DEFAULT, null);
                                        ea.u uVar2 = (ea.u) hVar2;
                                        uVar2.getClass();
                                        uVar2.a(aVar10, new a2.d(11));
                                    }
                                    SessionManager.getInstance().stopGaugeCollectionIfSessionRunningTooLong();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                z10 = false;
                if (z10) {
                }
            }
            z16 = false;
            if (z16) {
            }
        }
    }

    @Override // og.a.b
    public final void onUpdateAppState(yg.d dVar) {
        boolean z10;
        if (dVar == yg.d.FOREGROUND) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f35725y = z10;
        if (this.f35712c.get()) {
            this.f35718q.execute(new n(this, 13));
        }
    }
}
