package us;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: SequenceBuilder.kt */
/* loaded from: classes2.dex */
public final class f<T> extends g<T> implements Iterator<T>, cs.a<Unit>, ns.a {

    /* renamed from: a, reason: collision with root package name */
    public int f32804a;

    /* renamed from: b, reason: collision with root package name */
    public T f32805b;

    /* renamed from: c, reason: collision with root package name */
    public cs.a<? super Unit> f32806c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // us.g
    public final ds.a a(Object obj, @NotNull cs.a frame) {
        this.f32805b = obj;
        this.f32804a = 3;
        this.f32806c = frame;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        Intrinsics.checkNotNullParameter(frame, "frame");
        return aVar;
    }

    public final RuntimeException c() {
        int i10 = this.f32804a;
        if (i10 != 4) {
            if (i10 != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + this.f32804a);
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    @Override // cs.a
    @NotNull
    public final CoroutineContext getContext() {
        return kotlin.coroutines.e.f21798a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        while (true) {
            i10 = this.f32804a;
            if (i10 != 0) {
                break;
            }
            this.f32804a = 5;
            cs.a<? super Unit> aVar = this.f32806c;
            Intrinsics.c(aVar);
            this.f32806c = null;
            h.a aVar2 = yr.h.f37737b;
            aVar.resumeWith(Unit.f21786a);
        }
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            throw c();
        }
        Intrinsics.c(null);
        throw null;
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f32804a;
        if (i10 != 0 && i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    this.f32804a = 0;
                    T t7 = this.f32805b;
                    this.f32805b = null;
                    return t7;
                }
                throw c();
            }
            this.f32804a = 1;
            Intrinsics.c(null);
            throw null;
        }
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // cs.a
    public final void resumeWith(@NotNull Object obj) {
        yr.i.b(obj);
        this.f32804a = 4;
    }
}
