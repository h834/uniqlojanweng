package f0;

import java.util.ArrayList;
import java.util.HashSet;
import u0.e;
import w.h;

/* compiled from: DirectedAcyclicGraph.java */
/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final e f13452a = new e(10);

    /* renamed from: b, reason: collision with root package name */
    public final h<T, ArrayList<T>> f13453b = new h<>();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<T> f13454c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public final HashSet<T> f13455d = new HashSet<>();

    public final void a(T t7, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t7)) {
            return;
        }
        if (!hashSet.contains(t7)) {
            hashSet.add(t7);
            ArrayList<T> orDefault = this.f13453b.getOrDefault(t7, null);
            if (orDefault != null) {
                int size = orDefault.size();
                for (int i10 = 0; i10 < size; i10++) {
                    a(orDefault.get(i10), arrayList, hashSet);
                }
            }
            hashSet.remove(t7);
            arrayList.add(t7);
            return;
        }
        throw new RuntimeException("This graph contains cyclic dependencies");
    }
}
