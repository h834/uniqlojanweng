package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.w;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ExtensionRegistryLite.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static volatile o f3192b;

    /* renamed from: c, reason: collision with root package name */
    public static final o f3193c;

    /* renamed from: a, reason: collision with root package name */
    public final Map<a, w.e<?, ?>> f3194a;

    /* compiled from: ExtensionRegistryLite.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Object f3195a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3196b;

        public a(Object obj, int i10) {
            this.f3195a = obj;
            this.f3196b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3195a != aVar.f3195a || this.f3196b != aVar.f3196b) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f3195a) * 65535) + this.f3196b;
        }
    }

    static {
        try {
            Class.forName("androidx.datastore.preferences.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
        }
        f3193c = new o(0);
    }

    public o() {
        this.f3194a = new HashMap();
    }

    public static o a() {
        o oVar = f3192b;
        if (oVar == null) {
            synchronized (o.class) {
                oVar = f3192b;
                if (oVar == null) {
                    Class<?> cls = n.f3190a;
                    if (cls != null) {
                        try {
                            oVar = (o) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                        f3192b = oVar;
                    }
                    oVar = f3193c;
                    f3192b = oVar;
                }
            }
        }
        return oVar;
    }

    public o(int i10) {
        this.f3194a = Collections.emptyMap();
    }
}
