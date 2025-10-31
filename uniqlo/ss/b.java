package ss;

import java.util.NoSuchElementException;
import zr.g0;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes2.dex */
public final class b extends g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f31347a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31348b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31349c;

    /* renamed from: d, reason: collision with root package name */
    public int f31350d;

    public b(int i10, int i11, int i12) {
        this.f31347a = i12;
        this.f31348b = i11;
        boolean z10 = true;
        if (i12 <= 0 ? i10 < i11 : i10 > i11) {
            z10 = false;
        }
        this.f31349c = z10;
        this.f31350d = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31349c;
    }

    @Override // zr.g0
    public final int nextInt() {
        int i10 = this.f31350d;
        if (i10 == this.f31348b) {
            if (this.f31349c) {
                this.f31349c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.f31350d = this.f31347a + i10;
        }
        return i10;
    }
}
