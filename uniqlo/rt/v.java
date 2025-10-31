package rt;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import rt.a;

/* compiled from: ParameterHandler.java */
/* loaded from: classes2.dex */
public abstract class v<T> {

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30133a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30134b;

        /* renamed from: c, reason: collision with root package name */
        public final rt.f<T, RequestBody> f30135c;

        public a(Method method, int i10, rt.f<T, RequestBody> fVar) {
            this.f30133a = method;
            this.f30134b = i10;
            this.f30135c = fVar;
        }

        @Override // rt.v
        public final void a(x xVar, T t7) {
            int i10 = this.f30134b;
            Method method = this.f30133a;
            if (t7 != null) {
                try {
                    xVar.f30187k = this.f30135c.a(t7);
                    return;
                } catch (IOException e10) {
                    throw e0.k(method, e10, i10, "Unable to convert " + t7 + " to RequestBody", new Object[0]);
                }
            }
            throw e0.j(method, i10, "Body parameter value must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final String f30136a;

        /* renamed from: b, reason: collision with root package name */
        public final rt.f<T, String> f30137b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f30138c;

        public b(String str, boolean z10) {
            a.d dVar = a.d.f30060a;
            Objects.requireNonNull(str, "name == null");
            this.f30136a = str;
            this.f30137b = dVar;
            this.f30138c = z10;
        }

        @Override // rt.v
        public final void a(x xVar, T t7) {
            String a10;
            if (t7 == null || (a10 = this.f30137b.a(t7)) == null) {
                return;
            }
            xVar.a(this.f30136a, a10, this.f30138c);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class c<T> extends v<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30139a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30140b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f30141c;

        public c(Method method, int i10, boolean z10) {
            this.f30139a = method;
            this.f30140b = i10;
            this.f30141c = z10;
        }

        @Override // rt.v
        public final void a(x xVar, Object obj) {
            Map map = (Map) obj;
            int i10 = this.f30140b;
            Method method = this.f30139a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String obj2 = value.toString();
                            if (obj2 != null) {
                                xVar.a(str, obj2, this.f30141c);
                            } else {
                                throw e0.j(method, i10, "Field map value '" + value + "' converted to null by " + a.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw e0.j(method, i10, a0.f.i("Field map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw e0.j(method, i10, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw e0.j(method, i10, "Field map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class d<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final String f30142a;

        /* renamed from: b, reason: collision with root package name */
        public final rt.f<T, String> f30143b;

        public d(String str) {
            a.d dVar = a.d.f30060a;
            Objects.requireNonNull(str, "name == null");
            this.f30142a = str;
            this.f30143b = dVar;
        }

        @Override // rt.v
        public final void a(x xVar, T t7) {
            String a10;
            if (t7 == null || (a10 = this.f30143b.a(t7)) == null) {
                return;
            }
            xVar.b(this.f30142a, a10);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class e<T> extends v<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30144a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30145b;

        public e(Method method, int i10) {
            this.f30144a = method;
            this.f30145b = i10;
        }

        @Override // rt.v
        public final void a(x xVar, Object obj) {
            Map map = (Map) obj;
            int i10 = this.f30145b;
            Method method = this.f30144a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            xVar.b(str, value.toString());
                        } else {
                            throw e0.j(method, i10, a0.f.i("Header map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw e0.j(method, i10, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw e0.j(method, i10, "Header map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class f extends v<Headers> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30146a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30147b;

        public f(int i10, Method method) {
            this.f30146a = method;
            this.f30147b = i10;
        }

        @Override // rt.v
        public final void a(x xVar, Headers headers) {
            Headers headers2 = headers;
            if (headers2 != null) {
                Headers.Builder builder = xVar.f30183f;
                builder.getClass();
                Intrinsics.checkNotNullParameter(headers2, "headers");
                int length = headers2.f26026a.length / 2;
                for (int i10 = 0; i10 < length; i10++) {
                    builder.c(headers2.h(i10), headers2.m(i10));
                }
                return;
            }
            int i11 = this.f30147b;
            throw e0.j(this.f30146a, i11, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class g<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30148a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30149b;

        /* renamed from: c, reason: collision with root package name */
        public final Headers f30150c;

        /* renamed from: d, reason: collision with root package name */
        public final rt.f<T, RequestBody> f30151d;

        public g(Method method, int i10, Headers headers, rt.f<T, RequestBody> fVar) {
            this.f30148a = method;
            this.f30149b = i10;
            this.f30150c = headers;
            this.f30151d = fVar;
        }

        @Override // rt.v
        public final void a(x xVar, T t7) {
            if (t7 == null) {
                return;
            }
            try {
                xVar.c(this.f30150c, this.f30151d.a(t7));
            } catch (IOException e10) {
                throw e0.j(this.f30148a, this.f30149b, "Unable to convert " + t7 + " to RequestBody", e10);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class h<T> extends v<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30152a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30153b;

        /* renamed from: c, reason: collision with root package name */
        public final rt.f<T, RequestBody> f30154c;

        /* renamed from: d, reason: collision with root package name */
        public final String f30155d;

        public h(Method method, int i10, rt.f<T, RequestBody> fVar, String str) {
            this.f30152a = method;
            this.f30153b = i10;
            this.f30154c = fVar;
            this.f30155d = str;
        }

        @Override // rt.v
        public final void a(x xVar, Object obj) {
            Map map = (Map) obj;
            int i10 = this.f30153b;
            Method method = this.f30152a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String[] strArr = {"Content-Disposition", a0.f.i("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.f30155d};
                            Headers.f26025b.getClass();
                            xVar.c(Headers.Companion.c(strArr), (RequestBody) this.f30154c.a(value));
                        } else {
                            throw e0.j(method, i10, a0.f.i("Part map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw e0.j(method, i10, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw e0.j(method, i10, "Part map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class i<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30156a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30157b;

        /* renamed from: c, reason: collision with root package name */
        public final String f30158c;

        /* renamed from: d, reason: collision with root package name */
        public final rt.f<T, String> f30159d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f30160e;

        public i(Method method, int i10, String str, boolean z10) {
            a.d dVar = a.d.f30060a;
            this.f30156a = method;
            this.f30157b = i10;
            Objects.requireNonNull(str, "name == null");
            this.f30158c = str;
            this.f30159d = dVar;
            this.f30160e = z10;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00e2  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
        @Override // rt.v
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(x xVar, T t7) {
            String str;
            String replace;
            String str2 = this.f30158c;
            if (t7 != null) {
                String a10 = this.f30159d.a(t7);
                if (xVar.f30180c != null) {
                    int length = a10.length();
                    int i10 = 0;
                    while (i10 < length) {
                        int codePointAt = a10.codePointAt(i10);
                        int i11 = 47;
                        boolean z10 = this.f30160e;
                        int i12 = -1;
                        if (codePointAt >= 32 && codePointAt < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt) == -1 && (z10 || (codePointAt != 47 && codePointAt != 37))) {
                            i10 += Character.charCount(codePointAt);
                        } else {
                            mt.g gVar = new mt.g();
                            gVar.T0(0, i10, a10);
                            mt.g gVar2 = null;
                            while (i10 < length) {
                                int codePointAt2 = a10.codePointAt(i10);
                                if (!z10 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                                    if (codePointAt2 >= 32 && codePointAt2 < 127 && " \"<>^`{}|\\?#".indexOf(codePointAt2) == i12 && (z10 || (codePointAt2 != i11 && codePointAt2 != 37))) {
                                        gVar.V0(codePointAt2);
                                    } else {
                                        if (gVar2 == null) {
                                            gVar2 = new mt.g();
                                        }
                                        gVar2.V0(codePointAt2);
                                        while (!gVar2.z()) {
                                            int readByte = gVar2.readByte() & 255;
                                            gVar.N0(37);
                                            char[] cArr = x.f30176l;
                                            gVar.N0(cArr[(readByte >> 4) & 15]);
                                            gVar.N0(cArr[readByte & 15]);
                                        }
                                    }
                                }
                                i10 += Character.charCount(codePointAt2);
                                i11 = 47;
                                i12 = -1;
                            }
                            str = gVar.G0();
                            replace = xVar.f30180c.replace("{" + str2 + "}", str);
                            if (x.f30177m.matcher(replace).matches()) {
                                xVar.f30180c = replace;
                                return;
                            }
                            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(a10));
                        }
                    }
                    str = a10;
                    replace = xVar.f30180c.replace("{" + str2 + "}", str);
                    if (x.f30177m.matcher(replace).matches()) {
                    }
                } else {
                    throw new AssertionError();
                }
            } else {
                throw e0.j(this.f30156a, this.f30157b, a0.f.i("Path parameter \"", str2, "\" value must not be null."), new Object[0]);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class j<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final String f30161a;

        /* renamed from: b, reason: collision with root package name */
        public final rt.f<T, String> f30162b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f30163c;

        public j(String str, boolean z10) {
            a.d dVar = a.d.f30060a;
            Objects.requireNonNull(str, "name == null");
            this.f30161a = str;
            this.f30162b = dVar;
            this.f30163c = z10;
        }

        @Override // rt.v
        public final void a(x xVar, T t7) {
            String a10;
            if (t7 == null || (a10 = this.f30162b.a(t7)) == null) {
                return;
            }
            xVar.d(this.f30161a, a10, this.f30163c);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class k<T> extends v<Map<String, T>> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30164a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30165b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f30166c;

        public k(Method method, int i10, boolean z10) {
            this.f30164a = method;
            this.f30165b = i10;
            this.f30166c = z10;
        }

        @Override // rt.v
        public final void a(x xVar, Object obj) {
            Map map = (Map) obj;
            int i10 = this.f30165b;
            Method method = this.f30164a;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String obj2 = value.toString();
                            if (obj2 != null) {
                                xVar.d(str, obj2, this.f30166c);
                            } else {
                                throw e0.j(method, i10, "Query map value '" + value + "' converted to null by " + a.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw e0.j(method, i10, a0.f.i("Query map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw e0.j(method, i10, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw e0.j(method, i10, "Query map was null", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class l<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f30167a;

        public l(boolean z10) {
            this.f30167a = z10;
        }

        @Override // rt.v
        public final void a(x xVar, T t7) {
            if (t7 == null) {
                return;
            }
            xVar.d(t7.toString(), null, this.f30167a);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class m extends v<MultipartBody.Part> {

        /* renamed from: a, reason: collision with root package name */
        public static final m f30168a = new m();

        @Override // rt.v
        public final void a(x xVar, MultipartBody.Part part) {
            MultipartBody.Part part2 = part;
            if (part2 != null) {
                MultipartBody.Builder builder = xVar.f30185i;
                builder.getClass();
                Intrinsics.checkNotNullParameter(part2, "part");
                builder.f26063c.add(part2);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class n extends v<Object> {

        /* renamed from: a, reason: collision with root package name */
        public final Method f30169a;

        /* renamed from: b, reason: collision with root package name */
        public final int f30170b;

        public n(int i10, Method method) {
            this.f30169a = method;
            this.f30170b = i10;
        }

        @Override // rt.v
        public final void a(x xVar, Object obj) {
            if (obj != null) {
                xVar.f30180c = obj.toString();
            } else {
                int i10 = this.f30170b;
                throw e0.j(this.f30169a, i10, "@Url parameter is null.", new Object[0]);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: classes2.dex */
    public static final class o<T> extends v<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<T> f30171a;

        public o(Class<T> cls) {
            this.f30171a = cls;
        }

        @Override // rt.v
        public final void a(x xVar, T t7) {
            xVar.f30182e.g(t7, this.f30171a);
        }
    }

    public abstract void a(x xVar, T t7);
}
