package xd;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MultimapBuilder.java */
/* loaded from: classes2.dex */
public final class i0<V> implements wd.r<List<V>>, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int f35438a;

    public i0(int i10) {
        c0.b(i10, "expectedValuesPerKey");
        this.f35438a = i10;
    }

    @Override // wd.r
    public final Object get() {
        return new ArrayList(this.f35438a);
    }
}
