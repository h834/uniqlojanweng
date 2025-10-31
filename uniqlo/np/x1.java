package np;

import io.grpc.b;
import io.grpc.g;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mp.l0;
import np.n2;
import wd.h;

/* compiled from: ManagedChannelServiceConfig.java */
/* loaded from: classes2.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final a f25375a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<String, a> f25376b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, a> f25377c;

    /* renamed from: d, reason: collision with root package name */
    public final n2.b0 f25378d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f25379e;

    /* renamed from: f, reason: collision with root package name */
    public final Map<String, ?> f25380f;

    /* compiled from: ManagedChannelServiceConfig.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: g, reason: collision with root package name */
        public static final b.C0242b<a> f25381g = new b.C0242b<>("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");

        /* renamed from: a, reason: collision with root package name */
        public final Long f25382a;

        /* renamed from: b, reason: collision with root package name */
        public final Boolean f25383b;

        /* renamed from: c, reason: collision with root package name */
        public final Integer f25384c;

        /* renamed from: d, reason: collision with root package name */
        public final Integer f25385d;

        /* renamed from: e, reason: collision with root package name */
        public final p2 f25386e;

        /* renamed from: f, reason: collision with root package name */
        public final x0 f25387f;

        public a(Map<String, ?> map, boolean z10, int i10, int i11) {
            Map map2;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            p2 p2Var;
            Map map3;
            boolean z18;
            boolean z19;
            x0 x0Var;
            boolean z20;
            boolean z21;
            this.f25382a = l1.i("timeout", map);
            this.f25383b = l1.b("waitForReady", map);
            Integer f10 = l1.f("maxResponseMessageBytes", map);
            this.f25384c = f10;
            if (f10 != null) {
                if (f10.intValue() >= 0) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                aj.t.k(f10, "maxInboundMessageSize %s exceeds bounds", z21);
            }
            Integer f11 = l1.f("maxRequestMessageBytes", map);
            this.f25385d = f11;
            if (f11 != null) {
                if (f11.intValue() >= 0) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                aj.t.k(f11, "maxOutboundMessageSize %s exceeds bounds", z20);
            }
            if (z10) {
                map2 = l1.g("retryPolicy", map);
            } else {
                map2 = null;
            }
            if (map2 == null) {
                p2Var = null;
            } else {
                Integer f12 = l1.f("maxAttempts", map2);
                aj.t.t(f12, "maxAttempts cannot be empty");
                int intValue = f12.intValue();
                if (intValue >= 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                aj.t.l("maxAttempts must be greater than 1: %s", intValue, z11);
                int min = Math.min(intValue, i10);
                Long i12 = l1.i("initialBackoff", map2);
                aj.t.t(i12, "initialBackoff cannot be empty");
                long longValue = i12.longValue();
                if (longValue > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                aj.t.m("initialBackoffNanos must be greater than 0: %s", longValue, z12);
                Long i13 = l1.i("maxBackoff", map2);
                aj.t.t(i13, "maxBackoff cannot be empty");
                long longValue2 = i13.longValue();
                if (longValue2 > 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                aj.t.m("maxBackoff must be greater than 0: %s", longValue2, z13);
                Double e10 = l1.e("backoffMultiplier", map2);
                aj.t.t(e10, "backoffMultiplier cannot be empty");
                double doubleValue = e10.doubleValue();
                if (doubleValue > 0.0d) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                aj.t.k(Double.valueOf(doubleValue), "backoffMultiplier must be greater than 0: %s", z14);
                Long i14 = l1.i("perAttemptRecvTimeout", map2);
                if (i14 != null && i14.longValue() < 0) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                aj.t.k(i14, "perAttemptRecvTimeout cannot be negative: %s", z15);
                Set a10 = v2.a("retryableStatusCodes", map2);
                if (a10 != null) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                aj.t.f0("retryableStatusCodes", "%s is required in retry policy", z16);
                aj.t.f0("retryableStatusCodes", "%s must not contain OK", !a10.contains(l0.a.OK));
                if (i14 == null && a10.isEmpty()) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                aj.t.n("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", z17);
                p2Var = new p2(min, longValue, longValue2, doubleValue, i14, a10);
            }
            this.f25386e = p2Var;
            if (z10) {
                map3 = l1.g("hedgingPolicy", map);
            } else {
                map3 = null;
            }
            if (map3 == null) {
                x0Var = null;
            } else {
                Integer f13 = l1.f("maxAttempts", map3);
                aj.t.t(f13, "maxAttempts cannot be empty");
                int intValue2 = f13.intValue();
                if (intValue2 >= 2) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                aj.t.l("maxAttempts must be greater than 1: %s", intValue2, z18);
                int min2 = Math.min(intValue2, i11);
                Long i15 = l1.i("hedgingDelay", map3);
                aj.t.t(i15, "hedgingDelay cannot be empty");
                long longValue3 = i15.longValue();
                if (longValue3 >= 0) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                aj.t.m("hedgingDelay must not be negative: %s", longValue3, z19);
                Set a11 = v2.a("nonFatalStatusCodes", map3);
                if (a11 == null) {
                    a11 = Collections.unmodifiableSet(EnumSet.noneOf(l0.a.class));
                } else {
                    aj.t.f0("nonFatalStatusCodes", "%s must not contain OK", !a11.contains(l0.a.OK));
                }
                x0Var = new x0(min2, longValue3, a11);
            }
            this.f25387f = x0Var;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!a7.g.I(this.f25382a, aVar.f25382a) || !a7.g.I(this.f25383b, aVar.f25383b) || !a7.g.I(this.f25384c, aVar.f25384c) || !a7.g.I(this.f25385d, aVar.f25385d) || !a7.g.I(this.f25386e, aVar.f25386e) || !a7.g.I(this.f25387f, aVar.f25387f)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f25382a, this.f25383b, this.f25384c, this.f25385d, this.f25386e, this.f25387f});
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f25382a, "timeoutNanos");
            c10.b(this.f25383b, "waitForReady");
            c10.b(this.f25384c, "maxInboundMessageSize");
            c10.b(this.f25385d, "maxOutboundMessageSize");
            c10.b(this.f25386e, "retryPolicy");
            c10.b(this.f25387f, "hedgingPolicy");
            return c10.toString();
        }
    }

    /* compiled from: ManagedChannelServiceConfig.java */
    /* loaded from: classes2.dex */
    public static final class b extends io.grpc.g {

        /* renamed from: b, reason: collision with root package name */
        public final x1 f25388b;

        public b(x1 x1Var) {
            this.f25388b = x1Var;
        }

        @Override // io.grpc.g
        public final g.a a() {
            x1 x1Var = this.f25388b;
            aj.t.t(x1Var, "config");
            return new g.a(mp.l0.f23500e, x1Var);
        }
    }

    public x1(a aVar, HashMap hashMap, HashMap hashMap2, n2.b0 b0Var, Object obj, Map map) {
        Map<String, ?> map2;
        this.f25375a = aVar;
        this.f25376b = androidx.activity.b.k(hashMap);
        this.f25377c = androidx.activity.b.k(hashMap2);
        this.f25378d = b0Var;
        this.f25379e = obj;
        if (map != null) {
            map2 = Collections.unmodifiableMap(new HashMap(map));
        } else {
            map2 = null;
        }
        this.f25380f = map2;
    }

    public static x1 a(Map<String, ?> map, boolean z10, int i10, int i11, Object obj) {
        n2.b0 b0Var;
        Map g4;
        boolean z11;
        n2.b0 b0Var2;
        Map g10;
        boolean z12;
        boolean z13;
        if (z10) {
            if (map == null || (g10 = l1.g("retryThrottling", map)) == null) {
                b0Var2 = null;
            } else {
                float floatValue = l1.e("maxTokens", g10).floatValue();
                float floatValue2 = l1.e("tokenRatio", g10).floatValue();
                if (floatValue > 0.0f) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                aj.t.D("maxToken should be greater than zero", z12);
                if (floatValue2 > 0.0f) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                aj.t.D("tokenRatio should be greater than zero", z13);
                b0Var2 = new n2.b0(floatValue, floatValue2);
            }
            b0Var = b0Var2;
        } else {
            b0Var = null;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (map == null) {
            g4 = null;
        } else {
            g4 = l1.g("healthCheckConfig", map);
        }
        List<Map> c10 = l1.c("methodConfig", map);
        if (c10 == null) {
            c10 = null;
        } else {
            l1.a(c10);
        }
        if (c10 == null) {
            return new x1(null, hashMap, hashMap2, b0Var, obj, g4);
        }
        a aVar = null;
        for (Map map2 : c10) {
            a aVar2 = new a(map2, z10, i10, i11);
            List<Map> c11 = l1.c("name", map2);
            if (c11 == null) {
                c11 = null;
            } else {
                l1.a(c11);
            }
            if (c11 != null && !c11.isEmpty()) {
                for (Map map3 : c11) {
                    String h = l1.h("service", map3);
                    String h10 = l1.h("method", map3);
                    if (wd.j.a(h)) {
                        aj.t.k(h10, "missing service name for method %s", wd.j.a(h10));
                        if (aVar == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        aj.t.k(map, "Duplicate default method config in service config %s", z11);
                        aVar = aVar2;
                    } else if (wd.j.a(h10)) {
                        aj.t.k(h, "Duplicate service %s", !hashMap2.containsKey(h));
                        hashMap2.put(h, aVar2);
                    } else {
                        String a10 = mp.g0.a(h, h10);
                        aj.t.k(a10, "Duplicate method name %s", !hashMap.containsKey(a10));
                        hashMap.put(a10, aVar2);
                    }
                }
            }
        }
        return new x1(aVar, hashMap, hashMap2, b0Var, obj, g4);
    }

    public final b b() {
        if (this.f25377c.isEmpty() && this.f25376b.isEmpty() && this.f25375a == null) {
            return null;
        }
        return new b(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x1.class != obj.getClass()) {
            return false;
        }
        x1 x1Var = (x1) obj;
        if (a7.g.I(this.f25375a, x1Var.f25375a) && a7.g.I(this.f25376b, x1Var.f25376b) && a7.g.I(this.f25377c, x1Var.f25377c) && a7.g.I(this.f25378d, x1Var.f25378d) && a7.g.I(this.f25379e, x1Var.f25379e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f25375a, this.f25376b, this.f25377c, this.f25378d, this.f25379e});
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f25375a, "defaultMethodConfig");
        c10.b(this.f25376b, "serviceMethodMap");
        c10.b(this.f25377c, "serviceMap");
        c10.b(this.f25378d, "retryThrottling");
        c10.b(this.f25379e, "loadBalancingConfig");
        return c10.toString();
    }
}
