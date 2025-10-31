package androidx.media3.common;

import java.util.Collections;
import java.util.List;

/* compiled from: TrackSelectionOverride.java */
/* loaded from: classes.dex */
public final class v implements d {

    /* renamed from: c, reason: collision with root package name */
    public static final String f4257c = d2.y.G(0);

    /* renamed from: d, reason: collision with root package name */
    public static final String f4258d = d2.y.G(1);

    /* renamed from: e, reason: collision with root package name */
    public static final a2.d f4259e = new a2.d(4);

    /* renamed from: a, reason: collision with root package name */
    public final u f4260a;

    /* renamed from: b, reason: collision with root package name */
    public final xd.t<Integer> f4261b;

    public v(u uVar, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= uVar.f4240a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f4260a = uVar;
        this.f4261b = xd.t.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        if (this.f4260a.equals(vVar.f4260a) && this.f4261b.equals(vVar.f4261b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f4261b.hashCode() * 31) + this.f4260a.hashCode();
    }
}
