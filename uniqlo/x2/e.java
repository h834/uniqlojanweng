package x2;

import d2.y;
import java.util.Arrays;

/* compiled from: DefaultAllocator.java */
/* loaded from: classes.dex */
public final class e implements b {

    /* renamed from: c, reason: collision with root package name */
    public int f35077c;

    /* renamed from: d, reason: collision with root package name */
    public int f35078d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f35075a = true;

    /* renamed from: b, reason: collision with root package name */
    public final int f35076b = 65536;

    /* renamed from: e, reason: collision with root package name */
    public int f35079e = 0;

    /* renamed from: f, reason: collision with root package name */
    public a[] f35080f = new a[100];

    public final synchronized void a() {
        int i10 = this.f35077c;
        int i11 = this.f35076b;
        int i12 = y.f11361a;
        int max = Math.max(0, (((i10 + i11) - 1) / i11) - this.f35078d);
        int i13 = this.f35079e;
        if (max >= i13) {
            return;
        }
        Arrays.fill(this.f35080f, max, i13, (Object) null);
        this.f35079e = max;
    }
}
