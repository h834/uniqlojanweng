package zr;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractIterator.kt */
/* loaded from: classes2.dex */
public abstract class b<T> implements Iterator<T>, ns.a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public p0 f39226a = p0.NotReady;

    /* renamed from: b, reason: collision with root package name */
    public T f39227b;

    /* compiled from: AbstractIterator.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39228a;

        static {
            int[] iArr = new int[p0.values().length];
            try {
                iArr[p0.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p0.Ready.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f39228a = iArr;
        }
    }

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        boolean z10;
        p0 p0Var = this.f39226a;
        p0 p0Var2 = p0.Failed;
        if (p0Var != p0Var2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i10 = a.f39228a[p0Var.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 != 2) {
                this.f39226a = p0Var2;
                a();
                if (this.f39226a != p0.Ready) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f39226a = p0.NotReady;
            return this.f39227b;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
