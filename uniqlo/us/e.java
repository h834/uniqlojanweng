package us;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
@Metadata
/* loaded from: classes2.dex */
public final class e<T> implements Sequence<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Sequence<T> f32797a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f32798b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function1<T, Boolean> f32799c;

    /* compiled from: Sequences.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<T>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Iterator<T> f32800a;

        /* renamed from: b, reason: collision with root package name */
        public int f32801b = -1;

        /* renamed from: c, reason: collision with root package name */
        public T f32802c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e<T> f32803d;

        public a(e<T> eVar) {
            this.f32803d = eVar;
            this.f32800a = eVar.f32797a.iterator();
        }

        public final void a() {
            T next;
            e<T> eVar;
            do {
                Iterator<T> it = this.f32800a;
                if (it.hasNext()) {
                    next = it.next();
                    eVar = this.f32803d;
                } else {
                    this.f32801b = 0;
                    return;
                }
            } while (eVar.f32799c.invoke(next).booleanValue() != eVar.f32798b);
            this.f32802c = next;
            this.f32801b = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f32801b == -1) {
                a();
            }
            if (this.f32801b == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f32801b == -1) {
                a();
            }
            if (this.f32801b != 0) {
                T t7 = this.f32802c;
                this.f32802c = null;
                this.f32801b = -1;
                return t7;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Sequence<? extends T> sequence, boolean z10, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f32797a = sequence;
        this.f32798b = z10;
        this.f32799c = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
