package us;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes2.dex */
public final class q<T, R> implements Sequence<R> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Sequence<T> f32811a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<T, R> f32812b;

    /* compiled from: Sequences.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<R>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Iterator<T> f32813a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q<T, R> f32814b;

        public a(q<T, R> qVar) {
            this.f32814b = qVar;
            this.f32813a = qVar.f32811a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f32813a.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.f32814b.f32812b.invoke(this.f32813a.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends R> transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f32811a = sequence;
        this.f32812b = transformer;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
