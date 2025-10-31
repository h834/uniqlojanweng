package np;

import com.google.common.base.VerifyException;
import io.grpc.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.l0;
import wd.h;

/* compiled from: ServiceConfigUtil.java */
/* loaded from: classes2.dex */
public final class v2 {

    /* compiled from: ServiceConfigUtil.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f25326a;

        /* renamed from: b, reason: collision with root package name */
        public final Map<String, ?> f25327b;

        public a(String str, Map<String, ?> map) {
            aj.t.t(str, "policyName");
            this.f25326a = str;
            aj.t.t(map, "rawConfigValue");
            this.f25327b = map;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f25326a.equals(aVar.f25326a) || !this.f25327b.equals(aVar.f25327b)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f25326a, this.f25327b});
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f25326a, "policyName");
            c10.b(this.f25327b, "rawConfigValue");
            return c10.toString();
        }
    }

    /* compiled from: ServiceConfigUtil.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final io.grpc.i f25328a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f25329b;

        public b(io.grpc.i iVar, Object obj) {
            this.f25328a = iVar;
            this.f25329b = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (a7.g.I(this.f25328a, bVar.f25328a) && a7.g.I(this.f25329b, bVar.f25329b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f25328a, this.f25329b});
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f25328a, "provider");
            c10.b(this.f25329b, "config");
            return c10.toString();
        }
    }

    public static Set a(String str, Map map) {
        l0.a valueOf;
        boolean z10;
        List c10 = l1.c(str, map);
        if (c10 == null) {
            return null;
        }
        EnumSet noneOf = EnumSet.noneOf(l0.a.class);
        for (Object obj : c10) {
            if (obj instanceof Double) {
                Double d5 = (Double) obj;
                int intValue = d5.intValue();
                boolean z11 = true;
                if (intValue == d5.doubleValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aj.t.f0(obj, "Status code %s is not integral", z10);
                valueOf = mp.l0.d(intValue).f23511a;
                if (valueOf.value() != d5.intValue()) {
                    z11 = false;
                }
                aj.t.f0(obj, "Status code %s is not valid", z11);
            } else if (obj instanceof String) {
                try {
                    valueOf = l0.a.valueOf((String) obj);
                } catch (IllegalArgumentException e10) {
                    throw new VerifyException("Status code " + obj + " is not valid", e10);
                }
            } else {
                throw new VerifyException("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
            }
            noneOf.add(valueOf);
        }
        return Collections.unmodifiableSet(noneOf);
    }

    public static List<Map<String, ?>> b(Map<String, ?> map) {
        String h;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List c10 = l1.c("loadBalancingConfig", map);
            if (c10 == null) {
                c10 = null;
            } else {
                l1.a(c10);
            }
            arrayList.addAll(c10);
        }
        if (arrayList.isEmpty() && (h = l1.h("loadBalancingPolicy", map)) != null) {
            arrayList.add(Collections.singletonMap(h.toLowerCase(Locale.ROOT), Collections.emptyMap()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static l.b c(List<a> list, io.grpc.j jVar) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : list) {
            String str = aVar.f25326a;
            io.grpc.i b9 = jVar.b(str);
            if (b9 == null) {
                arrayList.add(str);
            } else {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(v2.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                l.b e10 = b9.e(aVar.f25327b);
                if (e10.f17248a != null) {
                    return e10;
                }
                return new l.b(new b(b9, e10.f17249b));
            }
        }
        return new l.b(mp.l0.f23502g.h("None of " + arrayList + " specified by Service Config are available."));
    }

    public static List<a> d(List<Map<String, ?>> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, ?> map : list) {
            if (map.size() == 1) {
                String key = map.entrySet().iterator().next().getKey();
                arrayList.add(new a(key, l1.g(key, map)));
            } else {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
