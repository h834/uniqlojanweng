package en;

import kotlin.ranges.IntRange;
import kotlin.ranges.f;

/* compiled from: OnPageChangeListenerHelper.kt */
/* loaded from: classes2.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public int f13343a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f13344b = -1;

    public abstract int a();

    public final void b(int i10, float f10) {
        boolean z10;
        float f11 = i10 + f10;
        float a10 = a() - 1;
        if (f11 == a10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f11 = a10 - 1.0E-4f;
        }
        int i11 = (int) f11;
        int i12 = i11 + 1;
        if (i12 <= a10 && i11 != -1) {
            c(f11 % 1, i11, i12);
            int i13 = this.f13343a;
            if (i13 != -1) {
                if (i11 > i13) {
                    ss.b it = f.c(i13, i11).iterator();
                    while (it.f31349c) {
                        d(it.nextInt());
                    }
                }
                int i14 = this.f13344b;
                if (i12 < i14) {
                    d(i14);
                    ss.b it2 = new IntRange(i12 + 1, this.f13344b).iterator();
                    while (it2.f31349c) {
                        d(it2.nextInt());
                    }
                }
            }
            this.f13343a = i11;
            this.f13344b = i12;
        }
    }

    public abstract void c(float f10, int i10, int i11);

    public abstract void d(int i10);
}
