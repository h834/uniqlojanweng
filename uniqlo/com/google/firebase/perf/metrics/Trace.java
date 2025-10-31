package com.google.firebase.perf.metrics;

import ac.g;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import og.b;
import tg.e;
import xg.d;

/* loaded from: classes2.dex */
public class Trace extends b implements Parcelable, vg.b {

    @Keep
    public static final Parcelable.Creator<Trace> CREATOR;
    public static final rg.a u = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<vg.b> f10089a;

    /* renamed from: b, reason: collision with root package name */
    public final Trace f10090b;

    /* renamed from: c, reason: collision with root package name */
    public final GaugeManager f10091c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10092d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f10093e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f10094f;

    /* renamed from: i, reason: collision with root package name */
    public final List<vg.a> f10095i;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f10096p;

    /* renamed from: q, reason: collision with root package name */
    public final d f10097q;

    /* renamed from: r, reason: collision with root package name */
    public final g f10098r;

    /* renamed from: s, reason: collision with root package name */
    public k f10099s;

    /* renamed from: t, reason: collision with root package name */
    public k f10100t;

    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator<Trace> {
        @Override // android.os.Parcelable.Creator
        public final Trace createFromParcel(@NonNull Parcel parcel) {
            return new Trace(parcel, false);
        }

        @Override // android.os.Parcelable.Creator
        public final Trace[] newArray(int i10) {
            return new Trace[i10];
        }
    }

    static {
        new ConcurrentHashMap();
        CREATOR = new a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Trace(@NonNull String str, @NonNull d dVar, @NonNull g gVar, @NonNull og.a aVar) {
        super(aVar);
        GaugeManager gaugeManager = GaugeManager.getInstance();
        this.f10089a = new WeakReference<>(this);
        this.f10090b = null;
        this.f10092d = str.trim();
        this.f10096p = new ArrayList();
        this.f10093e = new ConcurrentHashMap();
        this.f10094f = new ConcurrentHashMap();
        this.f10098r = gVar;
        this.f10097q = dVar;
        this.f10095i = Collections.synchronizedList(new ArrayList());
        this.f10091c = gaugeManager;
    }

    @Override // vg.b
    public final void a(vg.a aVar) {
        boolean z10;
        if (aVar == null) {
            u.f("Unable to add new SessionId to the Trace. Continuing without it.");
            return;
        }
        if (this.f10099s != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !c()) {
            this.f10095i.add(aVar);
        }
    }

    public final void b(@NonNull String str, @NonNull String str2) {
        if (!c()) {
            ConcurrentHashMap concurrentHashMap = this.f10094f;
            if (!concurrentHashMap.containsKey(str) && concurrentHashMap.size() >= 5) {
                throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
            }
            e.b(str, str2);
            return;
        }
        throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.f10092d));
    }

    public final boolean c() {
        if (this.f10100t != null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    public final void finalize() {
        boolean z10;
        boolean z11;
        try {
            if (this.f10099s != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && !c()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                u.g("Trace '%s' is started but not stopped when it is destructed!", this.f10092d);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    @Keep
    public String getAttribute(@NonNull String str) {
        return (String) this.f10094f.get(str);
    }

    @NonNull
    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.f10094f);
    }

    @Keep
    public long getLongMetric(@NonNull String str) {
        sg.a aVar;
        if (str != null) {
            aVar = (sg.a) this.f10093e.get(str.trim());
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return 0L;
        }
        return aVar.f30796b.get();
    }

    @Keep
    public void incrementMetric(@NonNull String str, long j10) {
        boolean z10;
        String c10 = e.c(str);
        rg.a aVar = u;
        if (c10 != null) {
            aVar.c("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, c10);
            return;
        }
        if (this.f10099s != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = this.f10092d;
        if (!z10) {
            aVar.g("Cannot increment metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (c()) {
            aVar.g("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String trim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.f10093e;
        sg.a aVar2 = (sg.a) concurrentHashMap.get(trim);
        if (aVar2 == null) {
            aVar2 = new sg.a(trim);
            concurrentHashMap.put(trim, aVar2);
        }
        AtomicLong atomicLong = aVar2.f30796b;
        atomicLong.addAndGet(j10);
        aVar.b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(atomicLong.get()), str2);
    }

    @Keep
    public void putAttribute(@NonNull String str, @NonNull String str2) {
        rg.a aVar = u;
        boolean z10 = false;
        try {
            str = str.trim();
            str2 = str2.trim();
            b(str, str2);
            aVar.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.f10092d);
            z10 = true;
        } catch (Exception e10) {
            aVar.c("Can not set attribute '%s' with value '%s' (%s)", str, str2, e10.getMessage());
        }
        if (z10) {
            this.f10094f.put(str, str2);
        }
    }

    @Keep
    public void putMetric(@NonNull String str, long j10) {
        boolean z10;
        String c10 = e.c(str);
        rg.a aVar = u;
        if (c10 != null) {
            aVar.c("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, c10);
            return;
        }
        if (this.f10099s != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = this.f10092d;
        if (!z10) {
            aVar.g("Cannot set value for metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (c()) {
            aVar.g("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String trim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.f10093e;
        sg.a aVar2 = (sg.a) concurrentHashMap.get(trim);
        if (aVar2 == null) {
            aVar2 = new sg.a(trim);
            concurrentHashMap.put(trim, aVar2);
        }
        aVar2.f30796b.set(j10);
        aVar.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j10), str2);
    }

    @Keep
    public void removeAttribute(@NonNull String str) {
        if (c()) {
            rg.a aVar = u;
            if (aVar.f29678b) {
                aVar.f29677a.getClass();
                Log.e("FirebasePerformance", "Can't remove a attribute from a Trace that's stopped.");
                return;
            }
            return;
        }
        this.f10094f.remove(str);
    }

    @Keep
    public void start() {
        String str;
        boolean p10 = pg.a.e().p();
        rg.a aVar = u;
        if (!p10) {
            aVar.a("Trace feature is disabled.");
            return;
        }
        String str2 = this.f10092d;
        if (str2 == null) {
            str = "Trace name must not be null";
        } else if (str2.length() > 100) {
            str = String.format(Locale.US, "Trace name must not exceed %d characters", 100);
        } else {
            if (str2.startsWith("_")) {
                com.google.firebase.perf.util.b[] values = com.google.firebase.perf.util.b.values();
                int length = values.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        if (values[i10].toString().equals(str2)) {
                            break;
                        } else {
                            i10++;
                        }
                    } else if (!str2.startsWith("_st_")) {
                        str = "Trace name must not start with '_'";
                    }
                }
            }
            str = null;
        }
        if (str != null) {
            aVar.c("Cannot start trace '%s'. Trace name is invalid.(%s)", str2, str);
            return;
        }
        if (this.f10099s != null) {
            aVar.c("Trace '%s' has already started, should not start again!", str2);
            return;
        }
        this.f10098r.getClass();
        this.f10099s = new k();
        registerForAppState();
        vg.a perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f10089a);
        a(perfSession);
        if (perfSession.f33431c) {
            this.f10091c.collectGaugeMetricOnce(perfSession.f33430b);
        }
    }

    @Keep
    public void stop() {
        boolean z10;
        if (this.f10099s != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str = this.f10092d;
        rg.a aVar = u;
        if (!z10) {
            aVar.c("Trace '%s' has not been started so unable to stop!", str);
            return;
        }
        if (c()) {
            aVar.c("Trace '%s' has already stopped, should not stop again!", str);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.f10089a);
        unregisterForAppState();
        this.f10098r.getClass();
        k kVar = new k();
        this.f10100t = kVar;
        if (this.f10090b == null) {
            ArrayList arrayList = this.f10096p;
            if (!arrayList.isEmpty()) {
                Trace trace = (Trace) arrayList.get(arrayList.size() - 1);
                if (trace.f10100t == null) {
                    trace.f10100t = kVar;
                }
            }
            if (!str.isEmpty()) {
                this.f10097q.c(new sg.d(this).a(), getAppState());
                if (SessionManager.getInstance().perfSession().f33431c) {
                    this.f10091c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().f33430b);
                    return;
                }
                return;
            }
            if (aVar.f29678b) {
                aVar.f29677a.getClass();
                Log.e("FirebasePerformance", "Trace name is empty, no log is sent to server");
            }
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.f10090b, 0);
        parcel.writeString(this.f10092d);
        parcel.writeList(this.f10096p);
        parcel.writeMap(this.f10093e);
        parcel.writeParcelable(this.f10099s, 0);
        parcel.writeParcelable(this.f10100t, 0);
        synchronized (this.f10095i) {
            parcel.writeList(this.f10095i);
        }
    }

    public Trace(Parcel parcel, boolean z10) {
        super(z10 ? null : og.a.a());
        this.f10089a = new WeakReference<>(this);
        this.f10090b = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.f10092d = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f10096p = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f10093e = concurrentHashMap;
        this.f10094f = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, sg.a.class.getClassLoader());
        this.f10099s = (k) parcel.readParcelable(k.class.getClassLoader());
        this.f10100t = (k) parcel.readParcelable(k.class.getClassLoader());
        List synchronizedList = Collections.synchronizedList(new ArrayList());
        this.f10095i = synchronizedList;
        parcel.readList(synchronizedList, vg.a.class.getClassLoader());
        if (z10) {
            this.f10097q = null;
            this.f10098r = null;
            this.f10091c = null;
        } else {
            this.f10097q = d.A;
            this.f10098r = new g();
            this.f10091c = GaugeManager.getInstance();
        }
    }
}
