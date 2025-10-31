package zr;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.c;

/* compiled from: SlidingWindow.kt */
/* loaded from: classes2.dex */
public final class m0<T> extends c<T> implements RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object[] f39250b;

    /* renamed from: c, reason: collision with root package name */
    public final int f39251c;

    /* renamed from: d, reason: collision with root package name */
    public int f39252d;

    /* renamed from: e, reason: collision with root package name */
    public int f39253e;

    /* compiled from: SlidingWindow.kt */
    /* loaded from: classes2.dex */
    public static final class a extends b<T> {

        /* renamed from: c, reason: collision with root package name */
        public int f39254c;

        /* renamed from: d, reason: collision with root package name */
        public int f39255d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ m0<T> f39256e;

        public a(m0<T> m0Var) {
            this.f39256e = m0Var;
            this.f39254c = m0Var.a();
            this.f39255d = m0Var.f39252d;
        }

        @Override // zr.b
        public final void a() {
            int i10 = this.f39254c;
            if (i10 == 0) {
                this.f39226a = p0.Done;
                return;
            }
            m0<T> m0Var = this.f39256e;
            Object[] objArr = m0Var.f39250b;
            int i11 = this.f39255d;
            this.f39227b = (T) objArr[i11];
            this.f39226a = p0.Ready;
            this.f39255d = (i11 + 1) % m0Var.f39251c;
            this.f39254c = i10 - 1;
        }
    }

    public m0(@NotNull Object[] buffer, int i10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.f39250b = buffer;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 <= buffer.length) {
                this.f39251c = buffer.length;
                this.f39253e = i10;
                return;
            } else {
                StringBuilder l10 = a2.p.l("ring buffer filled size: ", i10, " cannot be larger than the buffer size: ");
                l10.append(buffer.length);
                throw new IllegalArgumentException(l10.toString().toString());
            }
        }
        throw new IllegalArgumentException(ag.x.f("ring buffer filled size should not be negative but it is ", i10).toString());
    }

    @Override // zr.a
    public final int a() {
        return this.f39253e;
    }

    @Override // zr.c, java.util.List
    public final T get(int i10) {
        c.a aVar = c.f39230a;
        int i11 = this.f39253e;
        aVar.getClass();
        c.a.a(i10, i11);
        return (T) this.f39250b[(this.f39252d + i10) % this.f39251c];
    }

    public final void h(int i10) {
        boolean z10;
        boolean z11 = true;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 > this.f39253e) {
                z11 = false;
            }
            if (z11) {
                if (i10 > 0) {
                    int i11 = this.f39252d;
                    int i12 = this.f39251c;
                    int i13 = (i11 + i10) % i12;
                    Object[] objArr = this.f39250b;
                    if (i11 > i13) {
                        k.e(objArr, i11, i12);
                        k.e(objArr, 0, i13);
                    } else {
                        k.e(objArr, i11, i13);
                    }
                    this.f39252d = i13;
                    this.f39253e -= i10;
                    return;
                }
                return;
            }
            StringBuilder l10 = a2.p.l("n shouldn't be greater than the buffer size: n = ", i10, ", size = ");
            l10.append(this.f39253e);
            throw new IllegalArgumentException(l10.toString().toString());
        }
        throw new IllegalArgumentException(ag.x.f("n shouldn't be negative but it is ", i10).toString());
    }

    @Override // zr.c, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public final Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zr.a, java.util.Collection
    @NotNull
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // zr.a, java.util.Collection
    @NotNull
    public final <T> T[] toArray(@NotNull T[] array) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i10 = this.f39253e;
        if (length < i10) {
            array = (T[]) Arrays.copyOf(array, i10);
            Intrinsics.checkNotNullExpressionValue(array, "copyOf(...)");
        }
        int i11 = this.f39253e;
        int i12 = this.f39252d;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            objArr = this.f39250b;
            if (i14 >= i11 || i12 >= this.f39251c) {
                break;
            }
            array[i14] = objArr[i12];
            i14++;
            i12++;
        }
        while (i14 < i11) {
            array[i14] = objArr[i13];
            i14++;
            i13++;
        }
        Intrinsics.checkNotNullParameter(array, "array");
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }
}
