package pm;

import java.util.Comparator;

/* compiled from: Comparisons.kt */
/* loaded from: classes2.dex */
public final class z<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t7, T t10) {
        return bs.a.a(Integer.valueOf(((gk.z) t7).getSortNumber()), Integer.valueOf(((gk.z) t10).getSortNumber()));
    }
}
