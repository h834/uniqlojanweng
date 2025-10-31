package og;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import androidx.fragment.app.Fragment;
import h0.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FrameMetricsRecorder.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final rg.a f25848e = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final Activity f25849a;

    /* renamed from: b, reason: collision with root package name */
    public final f f25850b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<Fragment, sg.b> f25851c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f25852d;

    public d() {
        throw null;
    }

    public d(Activity activity) {
        f fVar = new f();
        HashMap hashMap = new HashMap();
        this.f25852d = false;
        this.f25849a = activity;
        this.f25850b = fVar;
        this.f25851c = hashMap;
    }

    public final com.google.firebase.perf.util.f<sg.b> a() {
        boolean z10 = this.f25852d;
        rg.a aVar = f25848e;
        if (!z10) {
            aVar.a("No recording has been started.");
            return new com.google.firebase.perf.util.f<>();
        }
        SparseIntArray[] sparseIntArrayArr = this.f25850b.f14991a.f14995b;
        if (sparseIntArrayArr == null) {
            aVar.a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return new com.google.firebase.perf.util.f<>();
        }
        SparseIntArray sparseIntArray = sparseIntArrayArr[0];
        if (sparseIntArray == null) {
            aVar.a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
            return new com.google.firebase.perf.util.f<>();
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
            int keyAt = sparseIntArray.keyAt(i13);
            int valueAt = sparseIntArray.valueAt(i13);
            i10 += valueAt;
            if (keyAt > 700) {
                i12 += valueAt;
            }
            if (keyAt > 16) {
                i11 += valueAt;
            }
        }
        return new com.google.firebase.perf.util.f<>(new sg.b(i10, i11, i12));
    }

    public final void b() {
        boolean z10 = this.f25852d;
        Activity activity = this.f25849a;
        if (z10) {
            f25848e.b("FrameMetricsAggregator is already recording %s", activity.getClass().getSimpleName());
            return;
        }
        f.a aVar = this.f25850b.f14991a;
        aVar.getClass();
        if (f.a.f14992e == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            f.a.f14992e = handlerThread;
            handlerThread.start();
            f.a.f14993f = new Handler(f.a.f14992e.getLooper());
        }
        for (int i10 = 0; i10 <= 8; i10++) {
            SparseIntArray[] sparseIntArrayArr = aVar.f14995b;
            if (sparseIntArrayArr[i10] == null && (aVar.f14994a & (1 << i10)) != 0) {
                sparseIntArrayArr[i10] = new SparseIntArray();
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener(aVar.f14997d, f.a.f14993f);
        aVar.f14996c.add(new WeakReference<>(activity));
        this.f25852d = true;
    }
}
