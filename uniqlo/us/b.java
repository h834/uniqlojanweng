package us;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes2.dex */
public final class b<T> implements Sequence<T>, c<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Sequence<T> f32792a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32793b;

    /* compiled from: Sequences.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<T>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Iterator<T> f32794a;

        /* renamed from: b, reason: collision with root package name */
        public int f32795b;

        public a(b<T> bVar) {
            this.f32794a = bVar.f32792a.iterator();
            this.f32795b = bVar.f32793b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Iterator<T> it;
            while (true) {
                int i10 = this.f32795b;
                it = this.f32794a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f32795b--;
            }
            return it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            Iterator<T> it;
            while (true) {
                int i10 = this.f32795b;
                it = this.f32794a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f32795b--;
            }
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Sequence<? extends T> sequence, int i10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f32792a = sequence;
        this.f32793b = i10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // us.c
    @NotNull
    public final Sequence<T> a(int i10) {
        int i11 = this.f32793b + i10;
        if (i11 < 0) {
            return new b(this, i10);
        }
        return new b(this.f32792a, i11);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
