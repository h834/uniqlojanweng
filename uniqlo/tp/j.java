package tp;

import aj.t;
import io.grpc.h;
import io.grpc.l;
import java.util.List;
import java.util.Map;
import mp.l0;
import np.l1;
import np.v2;
import tp.i;

/* compiled from: OutlierDetectionLoadBalancerProvider.java */
/* loaded from: classes2.dex */
public final class j extends io.grpc.i {
    public static l.b f(Map map) {
        Long l10;
        Long l11;
        Long l12;
        Integer num;
        i.f.b bVar;
        i.f.a aVar;
        List list;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Integer num2;
        Integer num3;
        boolean z16;
        boolean z17;
        boolean z18;
        Long i10 = l1.i("interval", map);
        Long i11 = l1.i("baseEjectionTime", map);
        Long i12 = l1.i("maxEjectionTime", map);
        Integer f10 = l1.f("maxEjectionPercentage", map);
        if (i10 != null) {
            l10 = i10;
        } else {
            l10 = 10000000000L;
        }
        if (i11 != null) {
            l11 = i11;
        } else {
            l11 = 30000000000L;
        }
        if (i12 != null) {
            l12 = i12;
        } else {
            l12 = 300000000000L;
        }
        if (f10 != null) {
            num = f10;
        } else {
            num = 10;
        }
        Map g4 = l1.g("successRateEjection", map);
        if (g4 != null) {
            Integer num4 = 1900;
            Integer num5 = 100;
            Integer f11 = l1.f("stdevFactor", g4);
            Integer f12 = l1.f("enforcementPercentage", g4);
            Integer f13 = l1.f("minimumHosts", g4);
            Integer f14 = l1.f("requestVolume", g4);
            if (f11 != null) {
                num4 = f11;
            }
            if (f12 != null) {
                if (f12.intValue() >= 0 && f12.intValue() <= 100) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                t.q(z18);
                num2 = f12;
            } else {
                num2 = num5;
            }
            if (f13 != null) {
                if (f13.intValue() >= 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                t.q(z17);
                num3 = f13;
            } else {
                num3 = 5;
            }
            if (f14 != null) {
                if (f14.intValue() >= 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                t.q(z16);
                num5 = f14;
            }
            bVar = new i.f.b(num4, num2, num3, num5);
        } else {
            bVar = null;
        }
        Map g10 = l1.g("failurePercentageEjection", map);
        if (g10 != null) {
            Integer num6 = 85;
            Integer num7 = 100;
            Integer num8 = 5;
            Integer num9 = 50;
            Integer f15 = l1.f("threshold", g10);
            Integer f16 = l1.f("enforcementPercentage", g10);
            Integer f17 = l1.f("minimumHosts", g10);
            Integer f18 = l1.f("requestVolume", g10);
            if (f15 != null) {
                if (f15.intValue() >= 0 && f15.intValue() <= 100) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                t.q(z15);
                num6 = f15;
            }
            if (f16 != null) {
                if (f16.intValue() >= 0 && f16.intValue() <= 100) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                t.q(z14);
                num7 = f16;
            }
            if (f17 != null) {
                if (f17.intValue() >= 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                t.q(z13);
                num8 = f17;
            }
            if (f18 != null) {
                if (f18.intValue() >= 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                t.q(z12);
                num9 = f18;
            }
            aVar = new i.f.a(num6, num7, num8, num9);
        } else {
            aVar = null;
        }
        List c10 = l1.c("childPolicy", map);
        if (c10 == null) {
            list = null;
        } else {
            l1.a(c10);
            list = c10;
        }
        List<v2.a> d5 = v2.d(list);
        if (d5 != null && !d5.isEmpty()) {
            l.b c11 = v2.c(d5, io.grpc.j.a());
            if (c11.f17248a != null) {
                return c11;
            }
            v2.b bVar2 = (v2.b) c11.f17249b;
            if (bVar2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            t.E(z10);
            if (bVar2 != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            t.E(z11);
            return new l.b(new i.f(l10, l11, l12, num, bVar, aVar, bVar2));
        }
        return new l.b(l0.f23507m.h("No child policy in outlier_detection_experimental LB policy: " + map));
    }

    @Override // io.grpc.h.c
    public final io.grpc.h a(h.e eVar) {
        return new i(eVar);
    }

    @Override // io.grpc.i
    public String b() {
        return "outlier_detection_experimental";
    }

    @Override // io.grpc.i
    public int c() {
        return 5;
    }

    @Override // io.grpc.i
    public boolean d() {
        return true;
    }

    @Override // io.grpc.i
    public l.b e(Map<String, ?> map) {
        try {
            return f(map);
        } catch (RuntimeException e10) {
            return new l.b(l0.f23508n.g(e10).h("Failed parsing configuration for " + b()));
        }
    }
}
