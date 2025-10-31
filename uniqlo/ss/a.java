package ss;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import zr.n;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes2.dex */
public final class a extends n {

    /* renamed from: a, reason: collision with root package name */
    public final int f31343a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31344b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31345c;

    /* renamed from: d, reason: collision with root package name */
    public int f31346d;

    public a(char c10, char c11, int i10) {
        this.f31343a = i10;
        this.f31344b = c11;
        boolean z10 = true;
        if (i10 <= 0 ? Intrinsics.f(c10, c11) < 0 : Intrinsics.f(c10, c11) > 0) {
            z10 = false;
        }
        this.f31345c = z10;
        this.f31346d = z10 ? c10 : c11;
    }

    @Override // zr.n
    public final char a() {
        int i10 = this.f31346d;
        if (i10 == this.f31344b) {
            if (this.f31345c) {
                this.f31345c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.f31346d = this.f31343a + i10;
        }
        return (char) i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31345c;
    }
}
