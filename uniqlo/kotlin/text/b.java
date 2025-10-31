package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Strings.kt */
/* loaded from: classes2.dex */
public final class b implements Sequence<IntRange> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final CharSequence f21825a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21826b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21827c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function2<CharSequence, Integer, Pair<Integer, Integer>> f21828d;

    /* compiled from: Strings.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<IntRange>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        public int f21829a = -1;

        /* renamed from: b, reason: collision with root package name */
        public int f21830b;

        /* renamed from: c, reason: collision with root package name */
        public int f21831c;

        /* renamed from: d, reason: collision with root package name */
        public IntRange f21832d;

        /* renamed from: e, reason: collision with root package name */
        public int f21833e;

        public a() {
            int a10 = kotlin.ranges.f.a(b.this.f21826b, 0, b.this.f21825a.length());
            this.f21830b = a10;
            this.f21831c = a10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
        
            if (r6 < r3) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a() {
            int i10 = this.f21831c;
            int i11 = 0;
            if (i10 < 0) {
                this.f21829a = 0;
                this.f21832d = null;
                return;
            }
            b bVar = b.this;
            int i12 = bVar.f21827c;
            if (i12 > 0) {
                int i13 = this.f21833e + 1;
                this.f21833e = i13;
            }
            if (i10 <= bVar.f21825a.length()) {
                Pair<Integer, Integer> invoke = bVar.f21828d.invoke(bVar.f21825a, Integer.valueOf(this.f21831c));
                if (invoke == null) {
                    this.f21832d = new IntRange(this.f21830b, r.t(bVar.f21825a));
                    this.f21831c = -1;
                } else {
                    int intValue = invoke.f21784a.intValue();
                    int intValue2 = invoke.f21785b.intValue();
                    this.f21832d = kotlin.ranges.f.c(this.f21830b, intValue);
                    int i14 = intValue + intValue2;
                    this.f21830b = i14;
                    if (intValue2 == 0) {
                        i11 = 1;
                    }
                    this.f21831c = i14 + i11;
                }
                this.f21829a = 1;
            }
            this.f21832d = new IntRange(this.f21830b, r.t(bVar.f21825a));
            this.f21831c = -1;
            this.f21829a = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f21829a == -1) {
                a();
            }
            if (this.f21829a == 1) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final IntRange next() {
            if (this.f21829a == -1) {
                a();
            }
            if (this.f21829a != 0) {
                IntRange intRange = this.f21832d;
                Intrinsics.d(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f21832d = null;
                this.f21829a = -1;
                return intRange;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull CharSequence input, int i10, int i11, @NotNull Function2<? super CharSequence, ? super Integer, Pair<Integer, Integer>> getNextMatch) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(getNextMatch, "getNextMatch");
        this.f21825a = input;
        this.f21826b = i10;
        this.f21827c = i11;
        this.f21828d = getNextMatch;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<IntRange> iterator() {
        return new a();
    }
}
