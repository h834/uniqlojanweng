package h5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StartStopToken.kt */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f15559a = new Object();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f15560b = new LinkedHashMap();

    public final boolean a(@NotNull p5.l id2) {
        boolean containsKey;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f15559a) {
            containsKey = this.f15560b.containsKey(id2);
        }
        return containsKey;
    }

    public final w b(@NotNull p5.l id2) {
        w wVar;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f15559a) {
            wVar = (w) this.f15560b.remove(id2);
        }
        return wVar;
    }

    @NotNull
    public final List<w> c(@NotNull String workSpecId) {
        List<w> M;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.f15559a) {
            LinkedHashMap linkedHashMap = this.f15560b;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (Intrinsics.a(((p5.l) entry.getKey()).f27060a, workSpecId)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap2.keySet().iterator();
            while (it.hasNext()) {
                this.f15560b.remove((p5.l) it.next());
            }
            M = zr.z.M(linkedHashMap2.values());
        }
        return M;
    }

    @NotNull
    public final w d(@NotNull p5.l id2) {
        w wVar;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f15559a) {
            LinkedHashMap linkedHashMap = this.f15560b;
            Object obj = linkedHashMap.get(id2);
            if (obj == null) {
                obj = new w(id2);
                linkedHashMap.put(id2, obj);
            }
            wVar = (w) obj;
        }
        return wVar;
    }
}
