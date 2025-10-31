package og;

import ac.g;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.util.i;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: FragmentStateMonitor.java */
/* loaded from: classes2.dex */
public final class c extends h0.m {

    /* renamed from: f, reason: collision with root package name */
    public static final rg.a f25842f = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final WeakHashMap<Fragment, Trace> f25843a = new WeakHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    public final g f25844b;

    /* renamed from: c, reason: collision with root package name */
    public final xg.d f25845c;

    /* renamed from: d, reason: collision with root package name */
    public final a f25846d;

    /* renamed from: e, reason: collision with root package name */
    public final d f25847e;

    public c(g gVar, xg.d dVar, a aVar, d dVar2) {
        this.f25844b = gVar;
        this.f25845c = dVar;
        this.f25846d = aVar;
        this.f25847e = dVar2;
    }

    @Override // androidx.fragment.app.h0.m
    public final void f(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        f fVar;
        Object[] objArr = {fragment.getClass().getSimpleName()};
        rg.a aVar = f25842f;
        aVar.b("FragmentMonitor %s.onFragmentPaused ", objArr);
        WeakHashMap<Fragment, Trace> weakHashMap = this.f25843a;
        if (!weakHashMap.containsKey(fragment)) {
            aVar.g("FragmentMonitor: missed a fragment trace from %s", fragment.getClass().getSimpleName());
            return;
        }
        Trace trace = weakHashMap.get(fragment);
        weakHashMap.remove(fragment);
        d dVar = this.f25847e;
        boolean z10 = dVar.f25852d;
        rg.a aVar2 = d.f25848e;
        if (!z10) {
            aVar2.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
            fVar = new f();
        } else {
            Map<Fragment, sg.b> map = dVar.f25851c;
            if (!map.containsKey(fragment)) {
                aVar2.b("Sub-recording associated with key %s was not started or does not exist", fragment.getClass().getSimpleName());
                fVar = new f();
            } else {
                sg.b remove = map.remove(fragment);
                f<sg.b> a10 = dVar.a();
                if (!a10.b()) {
                    aVar2.b("stopFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
                    fVar = new f();
                } else {
                    sg.b a11 = a10.a();
                    a11.getClass();
                    fVar = new f(new sg.b(a11.f30797a - remove.f30797a, a11.f30798b - remove.f30798b, a11.f30799c - remove.f30799c));
                }
            }
        }
        if (!fVar.b()) {
            aVar.g("onFragmentPaused: recorder failed to trace %s", fragment.getClass().getSimpleName());
        } else {
            i.a(trace, (sg.b) fVar.a());
            trace.stop();
        }
    }

    @Override // androidx.fragment.app.h0.m
    public final void i(@NonNull h0 h0Var, @NonNull Fragment fragment) {
        String simpleName;
        f25842f.b("FragmentMonitor %s.onFragmentResumed", fragment.getClass().getSimpleName());
        Trace trace = new Trace("_st_".concat(fragment.getClass().getSimpleName()), this.f25845c, this.f25844b, this.f25846d);
        trace.start();
        Fragment fragment2 = fragment.D;
        if (fragment2 == null) {
            simpleName = "No parent";
        } else {
            simpleName = fragment2.getClass().getSimpleName();
        }
        trace.putAttribute("Parent_fragment", simpleName);
        if (fragment.s() != null) {
            trace.putAttribute("Hosting_activity", fragment.s().getClass().getSimpleName());
        }
        this.f25843a.put(fragment, trace);
        d dVar = this.f25847e;
        boolean z10 = dVar.f25852d;
        rg.a aVar = d.f25848e;
        if (!z10) {
            aVar.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            return;
        }
        Map<Fragment, sg.b> map = dVar.f25851c;
        if (map.containsKey(fragment)) {
            aVar.b("Cannot start sub-recording because one is already ongoing with the key %s", fragment.getClass().getSimpleName());
            return;
        }
        f<sg.b> a10 = dVar.a();
        if (!a10.b()) {
            aVar.b("startFragment(%s): snapshot() failed", fragment.getClass().getSimpleName());
        } else {
            map.put(fragment, a10.a());
        }
    }
}
