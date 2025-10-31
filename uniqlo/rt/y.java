package rt;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;

/* compiled from: RequestFactory.java */
/* loaded from: classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final Method f30190a;

    /* renamed from: b, reason: collision with root package name */
    public final HttpUrl f30191b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30192c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30193d;

    /* renamed from: e, reason: collision with root package name */
    public final Headers f30194e;

    /* renamed from: f, reason: collision with root package name */
    public final MediaType f30195f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f30196g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f30197i;

    /* renamed from: j, reason: collision with root package name */
    public final v<?>[] f30198j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f30199k;

    /* compiled from: RequestFactory.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: x, reason: collision with root package name */
        public static final Pattern f30200x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* renamed from: y, reason: collision with root package name */
        public static final Pattern f30201y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* renamed from: a, reason: collision with root package name */
        public final a0 f30202a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f30203b;

        /* renamed from: c, reason: collision with root package name */
        public final Annotation[] f30204c;

        /* renamed from: d, reason: collision with root package name */
        public final Annotation[][] f30205d;

        /* renamed from: e, reason: collision with root package name */
        public final Type[] f30206e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f30207f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f30208g;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f30209i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f30210j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f30211k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f30212l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f30213m;

        /* renamed from: n, reason: collision with root package name */
        public String f30214n;

        /* renamed from: o, reason: collision with root package name */
        public boolean f30215o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f30216p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f30217q;

        /* renamed from: r, reason: collision with root package name */
        public String f30218r;

        /* renamed from: s, reason: collision with root package name */
        public Headers f30219s;

        /* renamed from: t, reason: collision with root package name */
        public MediaType f30220t;
        public LinkedHashSet u;

        /* renamed from: v, reason: collision with root package name */
        public v<?>[] f30221v;

        /* renamed from: w, reason: collision with root package name */
        public boolean f30222w;

        public a(a0 a0Var, Method method) {
            this.f30202a = a0Var;
            this.f30203b = method;
            this.f30204c = method.getAnnotations();
            this.f30206e = method.getGenericParameterTypes();
            this.f30205d = method.getParameterAnnotations();
        }

        public static Class<?> a(Class<?> cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            return cls;
        }

        public final void b(String str, String str2, boolean z10) {
            String str3 = this.f30214n;
            Method method = this.f30203b;
            if (str3 == null) {
                this.f30214n = str;
                this.f30215o = z10;
                if (str2.isEmpty()) {
                    return;
                }
                int indexOf = str2.indexOf(63);
                Pattern pattern = f30200x;
                if (indexOf != -1 && indexOf < str2.length() - 1) {
                    String substring = str2.substring(indexOf + 1);
                    if (pattern.matcher(substring).find()) {
                        throw e0.i(method, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                    }
                }
                this.f30218r = str2;
                Matcher matcher = pattern.matcher(str2);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (matcher.find()) {
                    linkedHashSet.add(matcher.group(1));
                }
                this.u = linkedHashSet;
                return;
            }
            throw e0.i(method, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        public final void c(int i10, Type type) {
            if (!e0.g(type)) {
            } else {
                throw e0.j(this.f30203b, i10, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public y(a aVar) {
        this.f30190a = aVar.f30203b;
        this.f30191b = aVar.f30202a.f30065c;
        this.f30192c = aVar.f30214n;
        this.f30193d = aVar.f30218r;
        this.f30194e = aVar.f30219s;
        this.f30195f = aVar.f30220t;
        this.f30196g = aVar.f30215o;
        this.h = aVar.f30216p;
        this.f30197i = aVar.f30217q;
        this.f30198j = aVar.f30221v;
        this.f30199k = aVar.f30222w;
    }
}
