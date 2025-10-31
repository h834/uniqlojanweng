package u0;

import androidx.annotation.NonNull;

/* compiled from: Pools.java */
/* loaded from: classes.dex */
public class e<T> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f31957a;

    /* renamed from: b, reason: collision with root package name */
    public int f31958b;

    public e(int i10) {
        if (i10 > 0) {
            this.f31957a = new Object[i10];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // u0.d
    public boolean a(@NonNull T t7) {
        int i10;
        Object[] objArr;
        boolean z10;
        int i11 = 0;
        while (true) {
            i10 = this.f31958b;
            objArr = this.f31957a;
            if (i11 < i10) {
                if (objArr[i11] == t7) {
                    z10 = true;
                    break;
                }
                i11++;
            } else {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            if (i10 >= objArr.length) {
                return false;
            }
            objArr[i10] = t7;
            this.f31958b = i10 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // u0.d
    public T b() {
        int i10 = this.f31958b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f31957a;
        T t7 = (T) objArr[i11];
        objArr[i11] = null;
        this.f31958b = i10 - 1;
        return t7;
    }
}
