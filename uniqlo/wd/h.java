package wd;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: MoreObjects.java */
/* loaded from: classes2.dex */
public final class h {

    /* compiled from: MoreObjects.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f34177a;

        /* renamed from: b, reason: collision with root package name */
        public final b f34178b;

        /* renamed from: c, reason: collision with root package name */
        public b f34179c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f34180d;

        /* compiled from: MoreObjects.java */
        /* renamed from: wd.h$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0499a extends b {
        }

        /* compiled from: MoreObjects.java */
        /* loaded from: classes2.dex */
        public static class b {

            /* renamed from: a, reason: collision with root package name */
            public String f34181a;

            /* renamed from: b, reason: collision with root package name */
            public Object f34182b;

            /* renamed from: c, reason: collision with root package name */
            public b f34183c;
        }

        public a(String str) {
            b bVar = new b();
            this.f34178b = bVar;
            this.f34179c = bVar;
            this.f34180d = false;
            this.f34177a = str;
        }

        public final void a(long j10, String str) {
            d(String.valueOf(j10), str);
        }

        public final void b(Object obj, String str) {
            b bVar = new b();
            this.f34179c.f34183c = bVar;
            this.f34179c = bVar;
            bVar.f34182b = obj;
            bVar.f34181a = str;
        }

        public final void c(String str, boolean z10) {
            d(String.valueOf(z10), str);
        }

        public final void d(String str, String str2) {
            C0499a c0499a = new C0499a();
            this.f34179c.f34183c = c0499a;
            this.f34179c = c0499a;
            c0499a.f34182b = str;
            c0499a.f34181a = str2;
        }

        public final String toString() {
            boolean z10 = this.f34180d;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f34177a);
            sb2.append('{');
            String str = "";
            for (b bVar = this.f34178b.f34183c; bVar != null; bVar = bVar.f34183c) {
                Object obj = bVar.f34182b;
                if ((bVar instanceof C0499a) || obj != null || !z10) {
                    sb2.append(str);
                    String str2 = bVar.f34181a;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj != null && obj.getClass().isArray()) {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    } else {
                        sb2.append(obj);
                    }
                    str = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static Object a(Serializable serializable, Object obj) {
        if (serializable != null) {
            return serializable;
        }
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static a b(Class<?> cls) {
        return new a(cls.getSimpleName());
    }

    public static a c(Object obj) {
        return new a(obj.getClass().getSimpleName());
    }
}
