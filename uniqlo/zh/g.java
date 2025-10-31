package zh;

/* compiled from: PerspectiveTransform.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final float f38402a;

    /* renamed from: b, reason: collision with root package name */
    public final float f38403b;

    /* renamed from: c, reason: collision with root package name */
    public final float f38404c;

    /* renamed from: d, reason: collision with root package name */
    public final float f38405d;

    /* renamed from: e, reason: collision with root package name */
    public final float f38406e;

    /* renamed from: f, reason: collision with root package name */
    public final float f38407f;

    /* renamed from: g, reason: collision with root package name */
    public final float f38408g;
    public final float h;

    /* renamed from: i, reason: collision with root package name */
    public final float f38409i;

    public g(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f38402a = f10;
        this.f38403b = f13;
        this.f38404c = f16;
        this.f38405d = f11;
        this.f38406e = f14;
        this.f38407f = f17;
        this.f38408g = f12;
        this.h = f15;
        this.f38409i = f18;
    }

    public static g a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        g b9 = b(f10, f11, f12, f13, f14, f15, f16, f17);
        float f26 = b9.f38406e;
        float f27 = b9.f38409i;
        float f28 = b9.f38407f;
        float f29 = b9.h;
        float f30 = (f26 * f27) - (f28 * f29);
        float f31 = b9.f38408g;
        float f32 = b9.f38405d;
        float f33 = (f28 * f31) - (f32 * f27);
        float f34 = (f32 * f29) - (f26 * f31);
        float f35 = b9.f38404c;
        float f36 = b9.f38403b;
        float f37 = (f35 * f29) - (f36 * f27);
        float f38 = b9.f38402a;
        float f39 = (f27 * f38) - (f35 * f31);
        float f40 = (f31 * f36) - (f29 * f38);
        float f41 = (f36 * f28) - (f35 * f26);
        float f42 = (f35 * f32) - (f28 * f38);
        float f43 = (f38 * f26) - (f36 * f32);
        g b10 = b(f18, f19, f20, f21, f22, f23, f24, f25);
        float f44 = b10.f38402a;
        float f45 = b10.f38405d;
        float f46 = b10.f38408g;
        float f47 = (f45 * f37) + (f44 * f30) + (f46 * f41);
        float f48 = (f46 * f42) + (f45 * f39) + (f44 * f33);
        float f49 = f46 * f43;
        float f50 = f49 + (f45 * f40) + (f44 * f34);
        float f51 = b10.f38403b;
        float f52 = b10.f38406e;
        float f53 = b10.h;
        float f54 = (f53 * f41) + (f52 * f37) + (f51 * f30);
        float f55 = (f53 * f42) + (f52 * f39) + (f51 * f33);
        float f56 = (f52 * f40) + (f51 * f34) + (f53 * f43);
        float f57 = b10.f38404c;
        float f58 = b10.f38407f;
        float f59 = f37 * f58;
        float f60 = b10.f38409i;
        return new g(f47, f48, f50, f54, f55, f56, (f41 * f60) + f59 + (f30 * f57), (f39 * f58) + (f33 * f57) + (f42 * f60), (f60 * f43) + (f58 * f40) + (f57 * f34));
    }

    public static g b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = ((f10 - f12) + f14) - f16;
        float f19 = ((f11 - f13) + f15) - f17;
        if (f18 == 0.0f && f19 == 0.0f) {
            return new g(f12 - f10, f14 - f12, f10, f13 - f11, f15 - f13, f11, 0.0f, 0.0f, 1.0f);
        }
        float f20 = f12 - f14;
        float f21 = f16 - f14;
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = (f20 * f23) - (f21 * f22);
        float f25 = ((f23 * f18) - (f21 * f19)) / f24;
        float f26 = ((f20 * f19) - (f18 * f22)) / f24;
        return new g((f25 * f12) + (f12 - f10), (f26 * f16) + (f16 - f10), f10, (f25 * f13) + (f13 - f11), (f26 * f17) + (f17 - f11), f11, f25, f26, 1.0f);
    }
}
