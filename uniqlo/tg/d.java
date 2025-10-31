package tg;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import yg.m;

/* compiled from: FirebasePerfTraceValidator.java */
/* loaded from: classes2.dex */
public final class d extends e {

    /* renamed from: b, reason: collision with root package name */
    public static final rg.a f31697b = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final m f31698a;

    public d(@NonNull m mVar) {
        this.f31698a = mVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(m mVar, int i10) {
        boolean z10;
        boolean z11;
        if (mVar == null) {
            return false;
        }
        rg.a aVar = f31697b;
        if (i10 > 1) {
            aVar.f("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry<String, Long> entry : mVar.R().entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                String trim = key.trim();
                if (trim.isEmpty()) {
                    aVar.f("counterId is empty");
                } else if (trim.length() > 100) {
                    aVar.f("counterId exceeded max length 100");
                } else {
                    z10 = true;
                    if (z10) {
                        aVar.f("invalid CounterId:" + entry.getKey());
                        return false;
                    }
                    if (entry.getValue() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        aVar.f("invalid CounterValue:" + entry.getValue());
                        return false;
                    }
                }
            }
            z10 = false;
            if (z10) {
            }
        }
        Iterator<E> it = mVar.X().iterator();
        while (it.hasNext()) {
            if (!d((m) it.next(), i10 + 1)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean e(m mVar, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        rg.a aVar = f31697b;
        if (mVar == null) {
            aVar.f("TraceMetric is null");
            return false;
        }
        if (i10 > 1) {
            aVar.f("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        String V = mVar.V();
        if (V != null) {
            String trim = V.trim();
            if (!trim.isEmpty() && trim.length() <= 100) {
                z10 = true;
                if (z10) {
                    aVar.f("invalid TraceId:" + mVar.V());
                    return false;
                }
                if (mVar.U() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    aVar.f("invalid TraceDuration:" + mVar.U());
                    return false;
                }
                if (!mVar.Y()) {
                    aVar.f("clientStartTimeUs is null.");
                    return false;
                }
                if (mVar.V().startsWith("_st_")) {
                    Long l10 = mVar.R().get(com.google.firebase.perf.util.a.FRAMES_TOTAL.toString());
                    if (l10 != null && l10.compareTo((Long) 0L) > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z13) {
                        aVar.f("non-positive totalFrames in screen trace " + mVar.V());
                        return false;
                    }
                }
                Iterator<E> it = mVar.X().iterator();
                while (it.hasNext()) {
                    if (!e((m) it.next(), i10 + 1)) {
                        return false;
                    }
                }
                for (Map.Entry<String, String> entry : mVar.S().entrySet()) {
                    try {
                        e.b(entry.getKey(), entry.getValue());
                    } catch (IllegalArgumentException e10) {
                        aVar.f(e10.getLocalizedMessage());
                        z12 = false;
                    }
                }
                z12 = true;
                if (!z12) {
                    return false;
                }
                return true;
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    @Override // tg.e
    public final boolean a() {
        boolean z10;
        boolean z11;
        boolean z12;
        m mVar = this.f31698a;
        boolean e10 = e(mVar, 0);
        rg.a aVar = f31697b;
        if (!e10) {
            aVar.f("Invalid Trace:" + mVar.V());
            return false;
        }
        if (mVar.Q() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Iterator<E> it = mVar.X().iterator();
            while (it.hasNext()) {
                if (((m) it.next()).Q() > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                }
            }
            z11 = false;
            if (z11 || d(mVar, 0)) {
                return true;
            }
            aVar.f("Invalid Counters for Trace:" + mVar.V());
            return false;
        }
        z11 = true;
        if (z11) {
        }
        return true;
    }
}
