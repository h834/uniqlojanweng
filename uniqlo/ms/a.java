package ms;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterator.kt */
/* loaded from: classes2.dex */
public final class a<T> implements Iterator<T>, ns.a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final T[] f23694a;

    /* renamed from: b, reason: collision with root package name */
    public int f23695b;

    public a(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f23694a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f23695b < this.f23694a.length) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        try {
            T[] tArr = this.f23694a;
            int i10 = this.f23695b;
            this.f23695b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f23695b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
