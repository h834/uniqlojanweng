package as;

import as.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapBuilder.kt */
/* loaded from: classes2.dex */
public final class e<K, V> extends a<Map.Entry<K, V>, K, V> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d<K, V> f6272a;

    public e(@NotNull d<K, V> backing) {
        Intrinsics.checkNotNullParameter(backing, "backing");
        this.f6272a = backing;
    }

    @Override // zr.f
    public final int a() {
        return this.f6272a.f6262q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry element = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(@NotNull Collection<? extends Map.Entry<K, V>> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f6272a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.f6272a.e(elements);
    }

    @Override // as.a
    public final boolean h(@NotNull Map.Entry<? extends K, ? extends V> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.f6272a.f(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f6272a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @NotNull
    public final Iterator<Map.Entry<K, V>> iterator() {
        d<K, V> dVar = this.f6272a;
        dVar.getClass();
        return new d.b(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // as.a
    public final boolean j(@NotNull Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "element");
        d<K, V> dVar = this.f6272a;
        dVar.getClass();
        Intrinsics.checkNotNullParameter(entry, "entry");
        dVar.d();
        int h = dVar.h(entry.getKey());
        if (h < 0) {
            return false;
        }
        V[] vArr = dVar.f6255b;
        Intrinsics.c(vArr);
        if (!Intrinsics.a(vArr[h], entry.getValue())) {
            return false;
        }
        dVar.l(h);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f6272a.d();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f6272a.d();
        return super.retainAll(elements);
    }
}
