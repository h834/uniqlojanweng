package sg;

import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import h2.p0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import yg.h;
import yg.k;

/* compiled from: NetworkRequestMetricBuilder.java */
/* loaded from: classes2.dex */
public final class c extends og.b implements vg.b {

    /* renamed from: p, reason: collision with root package name */
    public static final rg.a f30800p = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final List<vg.a> f30801a;

    /* renamed from: b, reason: collision with root package name */
    public final GaugeManager f30802b;

    /* renamed from: c, reason: collision with root package name */
    public final xg.d f30803c;

    /* renamed from: d, reason: collision with root package name */
    public final h.b f30804d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference<vg.b> f30805e;

    /* renamed from: f, reason: collision with root package name */
    public String f30806f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f30807i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(xg.d dVar) {
        super(r0);
        og.a a10 = og.a.a();
        GaugeManager gaugeManager = GaugeManager.getInstance();
        this.f30804d = h.m0();
        this.f30805e = new WeakReference<>(this);
        this.f30803c = dVar;
        this.f30802b = gaugeManager;
        this.f30801a = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }

    public static c c(xg.d dVar) {
        return new c(dVar);
    }

    @Override // vg.b
    public final void a(vg.a aVar) {
        if (aVar == null) {
            f30800p.f("Unable to add new SessionId to the Network Trace. Continuing without it.");
            return;
        }
        h.b bVar = this.f30804d;
        if (((h) bVar.f10483b).e0() && !((h) bVar.f10483b).k0()) {
            this.f30801a.add(aVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        List unmodifiableList;
        boolean z10;
        SessionManager.getInstance().unregisterForSessionUpdates(this.f30805e);
        unregisterForAppState();
        synchronized (this.f30801a) {
            ArrayList arrayList = new ArrayList();
            for (vg.a aVar : this.f30801a) {
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        k[] b9 = vg.a.b(unmodifiableList);
        if (b9 != null) {
            h.b bVar = this.f30804d;
            List asList = Arrays.asList(b9);
            bVar.s();
            h.P((h) bVar.f10483b, asList);
        }
        h q10 = this.f30804d.q();
        String str = this.f30806f;
        if (str != null) {
            if (ug.h.f32591a.matcher(str).matches()) {
                z10 = false;
                if (z10) {
                    f30800p.a("Dropping network request from a 'User-Agent' that is not allowed");
                    return;
                } else {
                    if (!this.f30807i) {
                        xg.d dVar = this.f30803c;
                        dVar.f35718q.execute(new p0(6, dVar, q10, getAppState()));
                        this.f30807i = true;
                        return;
                    }
                    return;
                }
            }
        } else {
            Pattern pattern = ug.h.f32591a;
        }
        z10 = true;
        if (z10) {
        }
    }

    public final void d(String str) {
        h.d dVar;
        if (str != null) {
            h.d dVar2 = h.d.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            char c10 = 65535;
            switch (upperCase.hashCode()) {
                case -531492226:
                    if (upperCase.equals("OPTIONS")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 70454:
                    if (upperCase.equals("GET")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 79599:
                    if (upperCase.equals("PUT")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 2213344:
                    if (upperCase.equals("HEAD")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 2461856:
                    if (upperCase.equals("POST")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 75900968:
                    if (upperCase.equals("PATCH")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 80083237:
                    if (upperCase.equals("TRACE")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1669334218:
                    if (upperCase.equals("CONNECT")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 2012838315:
                    if (upperCase.equals("DELETE")) {
                        c10 = '\b';
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    dVar = h.d.OPTIONS;
                    break;
                case 1:
                    dVar = h.d.GET;
                    break;
                case 2:
                    dVar = h.d.PUT;
                    break;
                case 3:
                    dVar = h.d.HEAD;
                    break;
                case 4:
                    dVar = h.d.POST;
                    break;
                case 5:
                    dVar = h.d.PATCH;
                    break;
                case 6:
                    dVar = h.d.TRACE;
                    break;
                case 7:
                    dVar = h.d.CONNECT;
                    break;
                case '\b':
                    dVar = h.d.DELETE;
                    break;
                default:
                    dVar = h.d.HTTP_METHOD_UNKNOWN;
                    break;
            }
            h.b bVar = this.f30804d;
            bVar.s();
            h.Q((h) bVar.f10483b, dVar);
        }
    }

    public final void e(int i10) {
        h.b bVar = this.f30804d;
        bVar.s();
        h.I((h) bVar.f10483b, i10);
    }

    public final void f(long j10) {
        h.b bVar = this.f30804d;
        bVar.s();
        h.R((h) bVar.f10483b, j10);
    }

    public final void g(long j10) {
        vg.a perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f30805e);
        h.b bVar = this.f30804d;
        bVar.s();
        h.L((h) bVar.f10483b, j10);
        a(perfSession);
        if (perfSession.f33431c) {
            this.f30802b.collectGaugeMetricOnce(perfSession.f33430b);
        }
    }

    public final void h(String str) {
        h.b bVar = this.f30804d;
        if (str == null) {
            bVar.s();
            h.K((h) bVar.f10483b);
            return;
        }
        boolean z10 = false;
        if (str.length() <= 128) {
            int i10 = 0;
            while (true) {
                if (i10 < str.length()) {
                    char charAt = str.charAt(i10);
                    if (charAt <= 31 || charAt > 127) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            bVar.s();
            h.J((h) bVar.f10483b, str);
        } else {
            f30800p.f("The content type of the response is not a valid content-type:".concat(str));
        }
    }

    public final void k(long j10) {
        h.b bVar = this.f30804d;
        bVar.s();
        h.S((h) bVar.f10483b, j10);
    }

    public final void o(long j10) {
        h.b bVar = this.f30804d;
        bVar.s();
        h.O((h) bVar.f10483b, j10);
        if (SessionManager.getInstance().perfSession().f33431c) {
            this.f30802b.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().f33430b);
        }
    }

    public final void s(String str) {
        int lastIndexOf;
        if (str != null) {
            HttpUrl.Companion companion = HttpUrl.f26028k;
            companion.getClass();
            HttpUrl e10 = HttpUrl.Companion.e(str);
            if (e10 != null) {
                HttpUrl.Builder f10 = e10.f();
                Intrinsics.checkNotNullParameter("", "username");
                String a10 = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
                Intrinsics.checkNotNullParameter(a10, "<set-?>");
                f10.f26041b = a10;
                Intrinsics.checkNotNullParameter("", "password");
                String a11 = HttpUrl.Companion.a(companion, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
                Intrinsics.checkNotNullParameter(a11, "<set-?>");
                f10.f26042c = a11;
                f10.f26046g = null;
                f10.h = null;
                str = f10.toString();
            }
            if (str.length() > 2000) {
                if (str.charAt(2000) == '/') {
                    str = str.substring(0, 2000);
                } else {
                    HttpUrl e11 = HttpUrl.Companion.e(str);
                    if (e11 == null) {
                        str = str.substring(0, 2000);
                    } else if (e11.b().lastIndexOf(47) >= 0 && (lastIndexOf = str.lastIndexOf(47, 1999)) >= 0) {
                        str = str.substring(0, lastIndexOf);
                    } else {
                        str = str.substring(0, 2000);
                    }
                }
            }
            h.b bVar = this.f30804d;
            bVar.s();
            h.G((h) bVar.f10483b, str);
        }
    }
}
