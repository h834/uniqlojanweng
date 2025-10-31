package bt;

import bt.c0;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.d1;

/* compiled from: ThreadSafeHeap.kt */
/* loaded from: classes2.dex */
public class b0<T extends c0 & Comparable<? super T>> {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f6959b = AtomicIntegerFieldUpdater.newUpdater(b0.class, "_size");
    private volatile int _size;

    /* renamed from: a, reason: collision with root package name */
    public T[] f6960a;

    public final void a(@NotNull d1.c cVar) {
        cVar.d((d1.d) this);
        T[] tArr = this.f6960a;
        if (tArr == null) {
            tArr = (T[]) new c0[4];
            this.f6960a = tArr;
        } else if (b() >= tArr.length) {
            Object[] copyOf = Arrays.copyOf(tArr, b() * 2);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            tArr = (T[]) ((c0[]) copyOf);
            this.f6960a = tArr;
        }
        int b9 = b();
        f6959b.set(this, b9 + 1);
        tArr[b9] = cVar;
        cVar.f34924b = b9;
        d(b9);
    }

    public final int b() {
        return f6959b.get(this);
    }

    @NotNull
    public final T c(int i10) {
        T[] tArr = this.f6960a;
        Intrinsics.c(tArr);
        f6959b.set(this, b() - 1);
        if (i10 < b()) {
            e(i10, b());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t7 = tArr[i10];
                Intrinsics.c(t7);
                T t10 = tArr[i11];
                Intrinsics.c(t10);
                if (((Comparable) t7).compareTo(t10) < 0) {
                    e(i10, i11);
                    d(i11);
                }
            }
            while (true) {
                int i12 = (i10 * 2) + 1;
                if (i12 >= b()) {
                    break;
                }
                T[] tArr2 = this.f6960a;
                Intrinsics.c(tArr2);
                int i13 = i12 + 1;
                if (i13 < b()) {
                    T t11 = tArr2[i13];
                    Intrinsics.c(t11);
                    T t12 = tArr2[i12];
                    Intrinsics.c(t12);
                    if (((Comparable) t11).compareTo(t12) < 0) {
                        i12 = i13;
                    }
                }
                T t13 = tArr2[i10];
                Intrinsics.c(t13);
                T t14 = tArr2[i12];
                Intrinsics.c(t14);
                if (((Comparable) t13).compareTo(t14) <= 0) {
                    break;
                }
                e(i10, i12);
                i10 = i12;
            }
        }
        T t15 = tArr[b()];
        Intrinsics.c(t15);
        t15.d(null);
        t15.setIndex(-1);
        tArr[b()] = null;
        return t15;
    }

    public final void d(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f6960a;
            Intrinsics.c(tArr);
            int i11 = (i10 - 1) / 2;
            T t7 = tArr[i11];
            Intrinsics.c(t7);
            T t10 = tArr[i10];
            Intrinsics.c(t10);
            if (((Comparable) t7).compareTo(t10) <= 0) {
                return;
            }
            e(i10, i11);
            i10 = i11;
        }
    }

    public final void e(int i10, int i11) {
        T[] tArr = this.f6960a;
        Intrinsics.c(tArr);
        T t7 = tArr[i11];
        Intrinsics.c(t7);
        T t10 = tArr[i10];
        Intrinsics.c(t10);
        tArr[i10] = t7;
        tArr[i11] = t10;
        t7.setIndex(i10);
        t10.setIndex(i11);
    }
}
