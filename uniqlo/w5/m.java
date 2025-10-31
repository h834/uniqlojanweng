package w5;

import android.graphics.Path;
import android.graphics.PointF;
import b6.i;
import b6.q;
import java.util.ArrayList;
import java.util.List;
import x5.a;

/* compiled from: PolystarContent.java */
/* loaded from: classes.dex */
public final class m implements l, a.InterfaceC0510a, j {

    /* renamed from: b, reason: collision with root package name */
    public final String f34013b;

    /* renamed from: c, reason: collision with root package name */
    public final u5.i f34014c;

    /* renamed from: d, reason: collision with root package name */
    public final i.a f34015d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f34016e;

    /* renamed from: f, reason: collision with root package name */
    public final x5.c f34017f;

    /* renamed from: g, reason: collision with root package name */
    public final x5.a<?, PointF> f34018g;
    public final x5.c h;

    /* renamed from: i, reason: collision with root package name */
    public final x5.c f34019i;

    /* renamed from: j, reason: collision with root package name */
    public final x5.c f34020j;

    /* renamed from: k, reason: collision with root package name */
    public final x5.c f34021k;

    /* renamed from: l, reason: collision with root package name */
    public final x5.c f34022l;

    /* renamed from: n, reason: collision with root package name */
    public boolean f34024n;

    /* renamed from: a, reason: collision with root package name */
    public final Path f34012a = new Path();

    /* renamed from: m, reason: collision with root package name */
    public final n2.p f34023m = new n2.p(1);

    /* compiled from: PolystarContent.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34025a;

        static {
            int[] iArr = new int[i.a.values().length];
            f34025a = iArr;
            try {
                iArr[i.a.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34025a[i.a.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public m(u5.i iVar, c6.b bVar, b6.i iVar2) {
        this.f34014c = iVar;
        this.f34013b = iVar2.f6611a;
        i.a aVar = iVar2.f6612b;
        this.f34015d = aVar;
        this.f34016e = iVar2.f6619j;
        x5.a<?, ?> b9 = iVar2.f6613c.b();
        this.f34017f = (x5.c) b9;
        x5.a<PointF, PointF> b10 = iVar2.f6614d.b();
        this.f34018g = b10;
        x5.a<?, ?> b11 = iVar2.f6615e.b();
        this.h = (x5.c) b11;
        x5.a<?, ?> b12 = iVar2.f6617g.b();
        this.f34020j = (x5.c) b12;
        x5.a<?, ?> b13 = iVar2.f6618i.b();
        this.f34022l = (x5.c) b13;
        i.a aVar2 = i.a.STAR;
        if (aVar == aVar2) {
            this.f34019i = (x5.c) iVar2.f6616f.b();
            this.f34021k = (x5.c) iVar2.h.b();
        } else {
            this.f34019i = null;
            this.f34021k = null;
        }
        bVar.e(b9);
        bVar.e(b10);
        bVar.e(b11);
        bVar.e(b12);
        bVar.e(b13);
        if (aVar == aVar2) {
            bVar.e(this.f34019i);
            bVar.e(this.f34021k);
        }
        b9.a(this);
        b10.a(this);
        b11.a(this);
        b12.a(this);
        b13.a(this);
        if (aVar == aVar2) {
            this.f34019i.a(this);
            this.f34021k.a(this);
        }
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f34024n = false;
        this.f34014c.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 < arrayList.size()) {
                b bVar = (b) arrayList.get(i10);
                if (bVar instanceof r) {
                    r rVar = (r) bVar;
                    if (rVar.f34057c == q.a.SIMULTANEOUSLY) {
                        ((List) this.f34023m.f23956a).add(rVar);
                        rVar.c(this);
                    }
                }
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // z5.f
    public final void c(h6.c cVar, Object obj) {
        x5.c cVar2;
        x5.c cVar3;
        if (obj == u5.n.f32145s) {
            this.f34017f.j(cVar);
            return;
        }
        if (obj == u5.n.f32146t) {
            this.h.j(cVar);
            return;
        }
        if (obj == u5.n.f32136j) {
            this.f34018g.j(cVar);
            return;
        }
        if (obj == u5.n.u && (cVar3 = this.f34019i) != null) {
            cVar3.j(cVar);
            return;
        }
        if (obj == u5.n.f32147v) {
            this.f34020j.j(cVar);
            return;
        }
        if (obj == u5.n.f32148w && (cVar2 = this.f34021k) != null) {
            cVar2.j(cVar);
        } else if (obj == u5.n.f32149x) {
            this.f34022l.j(cVar);
        }
    }

    @Override // w5.l
    public final Path g() {
        double floatValue;
        float f10;
        float f11;
        float f12;
        float cos;
        float f13;
        double d5;
        float f14;
        m mVar;
        Path path;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        Path path2;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        float f27;
        double floatValue2;
        int i10;
        x5.a<?, PointF> aVar;
        double d10;
        double d11;
        float f28;
        double d12;
        boolean z10 = this.f34024n;
        Path path3 = this.f34012a;
        if (z10) {
            return path3;
        }
        path3.reset();
        if (this.f34016e) {
            this.f34024n = true;
            return path3;
        }
        int i11 = a.f34025a[this.f34015d.ordinal()];
        x5.a<?, PointF> aVar2 = this.f34018g;
        x5.c cVar = this.f34022l;
        x5.c cVar2 = this.f34020j;
        x5.c cVar3 = this.h;
        x5.c cVar4 = this.f34017f;
        if (i11 != 1) {
            if (i11 == 2) {
                int floor = (int) Math.floor(cVar4.f().floatValue());
                if (cVar3 == null) {
                    floatValue2 = 0.0d;
                } else {
                    floatValue2 = cVar3.f().floatValue();
                }
                double radians = Math.toRadians(floatValue2 - 90.0d);
                double d13 = floor;
                float floatValue3 = cVar.f().floatValue() / 100.0f;
                float floatValue4 = cVar2.f().floatValue();
                double d14 = floatValue4;
                float cos2 = (float) (Math.cos(radians) * d14);
                float sin = (float) (Math.sin(radians) * d14);
                path3.moveTo(cos2, sin);
                double d15 = (float) (6.283185307179586d / d13);
                double d16 = radians + d15;
                double ceil = Math.ceil(d13);
                int i12 = 0;
                double d17 = d15;
                while (i12 < ceil) {
                    float cos3 = (float) (Math.cos(d16) * d14);
                    float sin2 = (float) (Math.sin(d16) * d14);
                    if (floatValue3 != 0.0f) {
                        double d18 = d14;
                        i10 = i12;
                        double atan2 = (float) (Math.atan2(sin, cos2) - 1.5707963267948966d);
                        float cos4 = (float) Math.cos(atan2);
                        float sin3 = (float) Math.sin(atan2);
                        aVar = aVar2;
                        d10 = d16;
                        double atan22 = (float) (Math.atan2(sin2, cos3) - 1.5707963267948966d);
                        float f29 = floatValue4 * floatValue3 * 0.25f;
                        d11 = d17;
                        f28 = sin2;
                        d12 = d18;
                        path3.cubicTo(cos2 - (cos4 * f29), sin - (sin3 * f29), (((float) Math.cos(atan22)) * f29) + cos3, (f29 * ((float) Math.sin(atan22))) + sin2, cos3, f28);
                    } else {
                        i10 = i12;
                        aVar = aVar2;
                        d10 = d16;
                        d11 = d17;
                        f28 = sin2;
                        d12 = d14;
                        path3.lineTo(cos3, f28);
                    }
                    double d19 = d10 + d11;
                    sin = f28;
                    d14 = d12;
                    d17 = d11;
                    aVar2 = aVar;
                    d16 = d19;
                    cos2 = cos3;
                    i12 = i10 + 1;
                }
                PointF f30 = aVar2.f();
                path3.offset(f30.x, f30.y);
                path3.close();
            }
            mVar = this;
            path = path3;
        } else {
            x5.a<?, PointF> aVar3 = aVar2;
            float floatValue5 = cVar4.f().floatValue();
            if (cVar3 == null) {
                floatValue = 0.0d;
            } else {
                floatValue = cVar3.f().floatValue();
            }
            double radians2 = Math.toRadians(floatValue - 90.0d);
            double d20 = floatValue5;
            float f31 = (float) (6.283185307179586d / d20);
            float f32 = f31 / 2.0f;
            float f33 = floatValue5 - ((int) floatValue5);
            if (f33 != 0.0f) {
                radians2 += (1.0f - f33) * f32;
            }
            float floatValue6 = cVar2.f().floatValue();
            float floatValue7 = this.f34019i.f().floatValue();
            x5.c cVar5 = this.f34021k;
            if (cVar5 != null) {
                f10 = cVar5.f().floatValue() / 100.0f;
            } else {
                f10 = 0.0f;
            }
            if (cVar != null) {
                f11 = cVar.f().floatValue() / 100.0f;
            } else {
                f11 = 0.0f;
            }
            if (f33 != 0.0f) {
                float a10 = androidx.activity.b.a(floatValue6, floatValue7, f33, floatValue7);
                double d21 = a10;
                f12 = floatValue7;
                cos = (float) (Math.cos(radians2) * d21);
                float sin4 = (float) (d21 * Math.sin(radians2));
                path3.moveTo(cos, sin4);
                f13 = sin4;
                d5 = radians2 + ((f31 * f33) / 2.0f);
                f14 = a10;
            } else {
                f12 = floatValue7;
                double d22 = floatValue6;
                cos = (float) (Math.cos(radians2) * d22);
                float sin5 = (float) (d22 * Math.sin(radians2));
                path3.moveTo(cos, sin5);
                f13 = sin5;
                d5 = radians2 + f32;
                f14 = 0.0f;
            }
            double ceil2 = Math.ceil(d20) * 2.0d;
            int i13 = 0;
            double d23 = 2.0d;
            double d24 = d5;
            boolean z11 = false;
            while (true) {
                double d25 = i13;
                if (d25 >= ceil2) {
                    break;
                }
                if (z11) {
                    f15 = floatValue6;
                } else {
                    f15 = f12;
                }
                if (f14 != 0.0f && d25 == ceil2 - d23) {
                    f16 = f14;
                    f17 = (f31 * f33) / 2.0f;
                } else {
                    f16 = f14;
                    f17 = f32;
                }
                if (f14 != 0.0f && d25 == ceil2 - 1.0d) {
                    f18 = f31;
                    f19 = f32;
                    f15 = f16;
                } else {
                    f18 = f31;
                    f19 = f32;
                }
                double d26 = f15;
                x5.a<?, PointF> aVar4 = aVar3;
                float cos5 = (float) (Math.cos(d24) * d26);
                float sin6 = (float) (d26 * Math.sin(d24));
                if (f10 == 0.0f && f11 == 0.0f) {
                    path3.lineTo(cos5, sin6);
                    path2 = path3;
                    f27 = f17;
                    f20 = sin6;
                    f25 = f12;
                    f26 = floatValue6;
                } else {
                    float f34 = floatValue6;
                    float f35 = f13;
                    double atan23 = (float) (Math.atan2(f13, cos) - 1.5707963267948966d);
                    float cos6 = (float) Math.cos(atan23);
                    float sin7 = (float) Math.sin(atan23);
                    float f36 = f17;
                    f20 = sin6;
                    path2 = path3;
                    double atan24 = (float) (Math.atan2(sin6, cos5) - 1.5707963267948966d);
                    float cos7 = (float) Math.cos(atan24);
                    float sin8 = (float) Math.sin(atan24);
                    if (z11) {
                        f21 = f10;
                    } else {
                        f21 = f11;
                    }
                    if (z11) {
                        f22 = f11;
                    } else {
                        f22 = f10;
                    }
                    if (z11) {
                        f23 = f12;
                    } else {
                        f23 = f34;
                    }
                    if (z11) {
                        f24 = f34;
                    } else {
                        f24 = f12;
                    }
                    float f37 = f23 * f21 * 0.47829f;
                    float f38 = cos6 * f37;
                    float f39 = f37 * sin7;
                    float f40 = f24 * f22 * 0.47829f;
                    float f41 = cos7 * f40;
                    float f42 = f40 * sin8;
                    if (f33 != 0.0f) {
                        if (i13 == 0) {
                            f38 *= f33;
                            f39 *= f33;
                        } else if (d25 == ceil2 - 1.0d) {
                            f41 *= f33;
                            f42 *= f33;
                        }
                    }
                    f25 = f12;
                    f26 = f34;
                    path2.cubicTo(cos - f38, f35 - f39, cos5 + f41, f20 + f42, cos5, f20);
                    f27 = f36;
                }
                d24 += f27;
                z11 = !z11;
                i13++;
                d23 = 2.0d;
                cos = cos5;
                f12 = f25;
                floatValue6 = f26;
                f14 = f16;
                f31 = f18;
                f32 = f19;
                aVar3 = aVar4;
                f13 = f20;
                path3 = path2;
            }
            mVar = this;
            PointF f43 = aVar3.f();
            path = path3;
            path.offset(f43.x, f43.y);
            path.close();
        }
        path.close();
        mVar.f34023m.a(path);
        mVar.f34024n = true;
        return path;
    }

    @Override // w5.b
    public final String getName() {
        return this.f34013b;
    }

    @Override // z5.f
    public final void h(z5.e eVar, int i10, ArrayList arrayList, z5.e eVar2) {
        g6.f.d(eVar, i10, arrayList, eVar2, this);
    }
}
