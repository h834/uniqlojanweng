package sg;

import androidx.annotation.NonNull;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import yg.m;

/* compiled from: TraceMetricBuilder.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Trace f30808a;

    public d(@NonNull Trace trace) {
        this.f30808a = trace;
    }

    public final m a() {
        List unmodifiableList;
        m.b Z = m.Z();
        Z.z(this.f30808a.f10092d);
        Z.x(this.f30808a.f10099s.f10119a);
        Trace trace = this.f30808a;
        k kVar = trace.f10099s;
        k kVar2 = trace.f10100t;
        kVar.getClass();
        Z.y(kVar2.f10120b - kVar.f10120b);
        for (a aVar : this.f30808a.f10093e.values()) {
            Z.w(aVar.f30796b.get(), aVar.f30795a);
        }
        ArrayList arrayList = this.f30808a.f10096p;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Z.v(new d((Trace) it.next()).a());
            }
        }
        Map<String, String> attributes = this.f30808a.getAttributes();
        Z.s();
        m.K((m) Z.f10483b).putAll(attributes);
        Trace trace2 = this.f30808a;
        synchronized (trace2.f10095i) {
            ArrayList arrayList2 = new ArrayList();
            for (vg.a aVar2 : trace2.f10095i) {
                if (aVar2 != null) {
                    arrayList2.add(aVar2);
                }
            }
            unmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        yg.k[] b9 = vg.a.b(unmodifiableList);
        if (b9 != null) {
            List asList = Arrays.asList(b9);
            Z.s();
            m.M((m) Z.f10483b, asList);
        }
        return Z.q();
    }
}
