package b0;

import a0.e;
import a0.g;

/* compiled from: WidgetRun.java */
/* loaded from: classes.dex */
public abstract class p implements d {

    /* renamed from: a, reason: collision with root package name */
    public int f6374a;

    /* renamed from: b, reason: collision with root package name */
    public a0.g f6375b;

    /* renamed from: c, reason: collision with root package name */
    public m f6376c;

    /* renamed from: d, reason: collision with root package name */
    public g.b f6377d;

    /* renamed from: e, reason: collision with root package name */
    public final g f6378e = new g(this);

    /* renamed from: f, reason: collision with root package name */
    public int f6379f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6380g = false;
    public final f h = new f(this);

    /* renamed from: i, reason: collision with root package name */
    public final f f6381i = new f(this);

    /* renamed from: j, reason: collision with root package name */
    public b f6382j = b.NONE;

    /* compiled from: WidgetRun.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6383a;

        static {
            int[] iArr = new int[e.b.values().length];
            f6383a = iArr;
            try {
                iArr[e.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6383a[e.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6383a[e.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6383a[e.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6383a[e.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: WidgetRun.java */
    /* loaded from: classes.dex */
    public enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(a0.g gVar) {
        this.f6375b = gVar;
    }

    public static void b(f fVar, f fVar2, int i10) {
        fVar.f6358l.add(fVar2);
        fVar.f6353f = i10;
        fVar2.f6357k.add(fVar);
    }

    public static f h(a0.e eVar) {
        a0.e eVar2 = eVar.f29f;
        if (eVar2 == null) {
            return null;
        }
        int i10 = a.f6383a[eVar2.f28e.ordinal()];
        a0.g gVar = eVar2.f27d;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            return null;
                        }
                        return gVar.f41e.f6381i;
                    }
                    return gVar.f41e.f6365k;
                }
                return gVar.f41e.h;
            }
            return gVar.f39d.f6381i;
        }
        return gVar.f39d.h;
    }

    public static f i(a0.e eVar, int i10) {
        p pVar;
        a0.e eVar2 = eVar.f29f;
        if (eVar2 == null) {
            return null;
        }
        a0.g gVar = eVar2.f27d;
        if (i10 == 0) {
            pVar = gVar.f39d;
        } else {
            pVar = gVar.f41e;
        }
        int i11 = a.f6383a[eVar2.f28e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f6381i;
        }
        return pVar.h;
    }

    public final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f6358l.add(fVar2);
        fVar.f6358l.add(this.f6378e);
        fVar.h = i10;
        fVar.f6355i = gVar;
        fVar2.f6357k.add(fVar);
        gVar.f6357k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i10, int i11) {
        int max;
        if (i11 == 0) {
            a0.g gVar = this.f6375b;
            int i12 = gVar.f69w;
            max = Math.max(gVar.f68v, i10);
            if (i12 > 0) {
                max = Math.min(i12, i10);
            }
            if (max == i10) {
                return i10;
            }
        } else {
            a0.g gVar2 = this.f6375b;
            int i13 = gVar2.f72z;
            max = Math.max(gVar2.f71y, i10);
            if (i13 > 0) {
                max = Math.min(i13, i10);
            }
            if (max == i10) {
                return i10;
            }
        }
        return max;
    }

    public long j() {
        if (this.f6378e.f6356j) {
            return r0.f6354g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r10.f6374a == 3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(a0.e eVar, a0.e eVar2, int i10) {
        float f10;
        p pVar;
        float f11;
        int i11;
        f h = h(eVar);
        f h10 = h(eVar2);
        if (h.f6356j && h10.f6356j) {
            int e10 = eVar.e() + h.f6354g;
            int e11 = h10.f6354g - eVar2.e();
            int i12 = e11 - e10;
            g gVar = this.f6378e;
            if (!gVar.f6356j) {
                g.b bVar = this.f6377d;
                g.b bVar2 = g.b.MATCH_CONSTRAINT;
                if (bVar == bVar2) {
                    int i13 = this.f6374a;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            if (i13 != 2) {
                                if (i13 == 3) {
                                    a0.g gVar2 = this.f6375b;
                                    p pVar2 = gVar2.f39d;
                                    if (pVar2.f6377d == bVar2 && pVar2.f6374a == 3) {
                                        n nVar = gVar2.f41e;
                                        if (nVar.f6377d == bVar2) {
                                        }
                                    }
                                    if (i10 == 0) {
                                        pVar2 = gVar2.f41e;
                                    }
                                    if (pVar2.f6378e.f6356j) {
                                        float f12 = gVar2.Z;
                                        if (i10 == 1) {
                                            i11 = (int) ((r6.f6354g / f12) + 0.5f);
                                        } else {
                                            i11 = (int) ((f12 * r6.f6354g) + 0.5f);
                                        }
                                        gVar.d(i11);
                                    }
                                }
                            } else {
                                a0.g gVar3 = this.f6375b;
                                a0.g gVar4 = gVar3.W;
                                if (gVar4 != null) {
                                    if (i10 == 0) {
                                        pVar = gVar4.f39d;
                                    } else {
                                        pVar = gVar4.f41e;
                                    }
                                    if (pVar.f6378e.f6356j) {
                                        if (i10 == 0) {
                                            f11 = gVar3.f70x;
                                        } else {
                                            f11 = gVar3.A;
                                        }
                                        gVar.d(g((int) ((r6.f6354g * f11) + 0.5f), i10));
                                    }
                                }
                            }
                        } else {
                            gVar.d(Math.min(g(gVar.f6359m, i10), i12));
                        }
                    } else {
                        gVar.d(g(i12, i10));
                    }
                }
            }
            if (!gVar.f6356j) {
                return;
            }
            int i14 = gVar.f6354g;
            f fVar = this.f6381i;
            f fVar2 = this.h;
            if (i14 == i12) {
                fVar2.d(e10);
                fVar.d(e11);
                return;
            }
            a0.g gVar5 = this.f6375b;
            if (i10 == 0) {
                f10 = gVar5.g0;
            } else {
                f10 = gVar5.f45h0;
            }
            if (h == h10) {
                e10 = h.f6354g;
                e11 = h10.f6354g;
                f10 = 0.5f;
            }
            fVar2.d((int) ((((e11 - e10) - i14) * f10) + e10 + 0.5f));
            fVar.d(fVar2.f6354g + gVar.f6354g);
        }
    }

    @Override // b0.d
    public void a(d dVar) {
    }
}
