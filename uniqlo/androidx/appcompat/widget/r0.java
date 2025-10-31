package androidx.appcompat.widget;

/* compiled from: RtlSpacingHelper.java */
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public int f2678a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f2679b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f2680c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f2681d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public int f2682e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f2683f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2684g = false;
    public boolean h = false;

    public final void a(int i10, int i11) {
        this.f2680c = i10;
        this.f2681d = i11;
        this.h = true;
        if (this.f2684g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f2678a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f2679b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f2678a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f2679b = i11;
        }
    }
}
