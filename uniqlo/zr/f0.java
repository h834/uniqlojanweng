package zr;

import java.util.Iterator;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterators.kt */
/* loaded from: classes2.dex */
public final class f0<T> implements Iterator<IndexedValue<? extends T>>, ns.a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Iterator<T> f39240a;

    /* renamed from: b, reason: collision with root package name */
    public int f39241b;

    /* JADX WARN: Multi-variable type inference failed */
    public f0(@NotNull Iterator<? extends T> iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f39240a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39240a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f39241b;
        this.f39241b = i10 + 1;
        if (i10 >= 0) {
            return new IndexedValue(i10, this.f39240a.next());
        }
        p.h();
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
