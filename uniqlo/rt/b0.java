package rt;

import com.facebook.stetho.server.http.HttpHeaders;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import rt.e0;
import rt.i;
import rt.v;
import rt.y;

/* compiled from: ServiceMethod.java */
/* loaded from: classes2.dex */
public abstract class b0<T> {
    /* JADX WARN: Removed duplicated region for block: B:143:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x08f0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i b(a0 a0Var, Method method) {
        Method method2;
        Type genericReturnType;
        boolean z10;
        y.a aVar;
        Annotation[][] annotationArr;
        int i10;
        int i11;
        boolean z11;
        String str;
        v<?>[] vVarArr;
        v<?> vVar;
        y.a aVar2;
        String str2;
        v<?>[] vVarArr2;
        boolean z12;
        int i12;
        y.a aVar3;
        v<?> vVar2;
        v<?> oVar;
        v<?> uVar;
        v<?> uVar2;
        v<?> uVar3;
        v<?> lVar;
        String str3;
        y.a aVar4 = new y.a(a0Var, method);
        Annotation[] annotationArr2 = aVar4.f30204c;
        int length = annotationArr2.length;
        int i13 = 0;
        int i14 = 0;
        loop0: while (true) {
            String str4 = "HEAD";
            method2 = aVar4.f30203b;
            if (i14 < length) {
                Annotation annotation = annotationArr2[i14];
                if (annotation instanceof ut.b) {
                    aVar4.b("DELETE", ((ut.b) annotation).value(), false);
                } else if (annotation instanceof ut.f) {
                    aVar4.b("GET", ((ut.f) annotation).value(), false);
                } else if (annotation instanceof ut.g) {
                    aVar4.b("HEAD", ((ut.g) annotation).value(), false);
                } else if (annotation instanceof ut.n) {
                    aVar4.b("PATCH", ((ut.n) annotation).value(), true);
                } else if (annotation instanceof ut.o) {
                    aVar4.b("POST", ((ut.o) annotation).value(), true);
                } else if (annotation instanceof ut.p) {
                    aVar4.b("PUT", ((ut.p) annotation).value(), true);
                } else if (annotation instanceof ut.m) {
                    aVar4.b("OPTIONS", ((ut.m) annotation).value(), false);
                } else if (annotation instanceof ut.h) {
                    ut.h hVar = (ut.h) annotation;
                    aVar4.b(hVar.method(), hVar.path(), hVar.hasBody());
                } else if (annotation instanceof ut.k) {
                    String[] value = ((ut.k) annotation).value();
                    if (value.length != 0) {
                        Headers.Builder builder = new Headers.Builder();
                        int length2 = value.length;
                        for (int i15 = 0; i15 < length2; i15++) {
                            str3 = value[i15];
                            int indexOf = str3.indexOf(58);
                            if (indexOf == -1 || indexOf == 0 || indexOf == str3.length() - 1) {
                                break loop0;
                            }
                            String substring = str3.substring(0, indexOf);
                            String trim = str3.substring(indexOf + 1).trim();
                            if (HttpHeaders.CONTENT_TYPE.equalsIgnoreCase(substring)) {
                                try {
                                    MediaType.f26047d.getClass();
                                    aVar4.f30220t = MediaType.Companion.a(trim);
                                } catch (IllegalArgumentException e10) {
                                    throw e0.i(method2, e10, "Malformed content type: %s", trim);
                                }
                            } else {
                                builder.a(substring, trim);
                            }
                        }
                        aVar4.f30219s = builder.d();
                    } else {
                        throw e0.i(method2, null, "@Headers annotation is empty.", new Object[0]);
                    }
                } else if (annotation instanceof ut.l) {
                    if (!aVar4.f30216p) {
                        aVar4.f30217q = true;
                    } else {
                        throw e0.i(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                    }
                } else if (!(annotation instanceof ut.e)) {
                    continue;
                } else if (!aVar4.f30217q) {
                    aVar4.f30216p = true;
                } else {
                    throw e0.i(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                i14++;
            } else {
                if (aVar4.f30214n != null) {
                    if (!aVar4.f30215o) {
                        if (!aVar4.f30217q) {
                            if (aVar4.f30216p) {
                                throw e0.i(method2, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                            }
                        } else {
                            throw e0.i(method2, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                        }
                    }
                    Annotation[][] annotationArr3 = aVar4.f30205d;
                    int length3 = annotationArr3.length;
                    aVar4.f30221v = new v[length3];
                    int i16 = length3 - 1;
                    y.a aVar5 = aVar4;
                    boolean z13 = true;
                    boolean z14 = false;
                    while (i13 < length3) {
                        v<?>[] vVarArr3 = aVar5.f30221v;
                        Type type = aVar5.f30206e[i13];
                        Annotation[] annotationArr4 = annotationArr3[i13];
                        if (i13 == i16) {
                            z14 = z13;
                        }
                        if (annotationArr4 != null) {
                            int length4 = annotationArr4.length;
                            vVar = null;
                            annotationArr = annotationArr3;
                            int i17 = 0;
                            y.a aVar6 = aVar5;
                            while (i17 < length4) {
                                int i18 = length3;
                                Annotation annotation2 = annotationArr4[i17];
                                int i19 = i16;
                                int i20 = length4;
                                if (annotation2 instanceof ut.y) {
                                    aVar5.c(i13, type);
                                    if (!aVar6.f30213m) {
                                        if (!aVar6.f30209i) {
                                            if (!aVar6.f30210j) {
                                                if (!aVar6.f30211k) {
                                                    if (!aVar6.f30212l) {
                                                        if (aVar6.f30218r == null) {
                                                            aVar6.f30213m = true;
                                                            if (type != HttpUrl.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                                                throw e0.j(method2, i13, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                                            }
                                                            vVar2 = new v.n(i13, method2);
                                                            str2 = str4;
                                                        } else {
                                                            throw e0.j(method2, i13, "@Url cannot be used with @%s URL", aVar6.f30214n);
                                                        }
                                                    } else {
                                                        throw e0.j(method2, i13, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                                    }
                                                } else {
                                                    throw e0.j(method2, i13, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                                }
                                            } else {
                                                throw e0.j(method2, i13, "A @Url parameter must not come after a @Query.", new Object[0]);
                                            }
                                        } else {
                                            throw e0.j(method2, i13, "@Path parameters may not be used with @Url.", new Object[0]);
                                        }
                                    } else {
                                        throw e0.j(method2, i13, "Multiple @Url method annotations found.", new Object[0]);
                                    }
                                } else {
                                    boolean z15 = annotation2 instanceof ut.s;
                                    str2 = str4;
                                    a0 a0Var2 = aVar6.f30202a;
                                    if (z15) {
                                        aVar5.c(i13, type);
                                        if (!aVar6.f30210j) {
                                            if (!aVar6.f30211k) {
                                                if (!aVar6.f30212l) {
                                                    if (!aVar6.f30213m) {
                                                        if (aVar6.f30218r != null) {
                                                            aVar6.f30209i = true;
                                                            ut.s sVar = (ut.s) annotation2;
                                                            String value2 = sVar.value();
                                                            if (y.a.f30201y.matcher(value2).matches()) {
                                                                if (aVar6.u.contains(value2)) {
                                                                    a0Var2.f(type, annotationArr4);
                                                                    vVar2 = new v.i(aVar6.f30203b, i13, value2, sVar.encoded());
                                                                } else {
                                                                    throw e0.j(method2, i13, "URL \"%s\" does not contain \"{%s}\".", aVar6.f30218r, value2);
                                                                }
                                                            } else {
                                                                throw e0.j(method2, i13, "@Path parameter name must match %s. Found: %s", y.a.f30200x.pattern(), value2);
                                                            }
                                                        } else {
                                                            throw e0.j(method2, i13, "@Path can only be used with relative url on @%s", aVar6.f30214n);
                                                        }
                                                    } else {
                                                        throw e0.j(method2, i13, "@Path parameters may not be used with @Url.", new Object[0]);
                                                    }
                                                } else {
                                                    throw e0.j(method2, i13, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                                }
                                            } else {
                                                throw e0.j(method2, i13, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                            }
                                        } else {
                                            throw e0.j(method2, i13, "A @Path parameter must not come after a @Query.", new Object[0]);
                                        }
                                    } else {
                                        vVarArr2 = vVarArr3;
                                        if (annotation2 instanceof ut.t) {
                                            aVar5.c(i13, type);
                                            ut.t tVar = (ut.t) annotation2;
                                            String value3 = tVar.value();
                                            boolean encoded = tVar.encoded();
                                            Class<?> e11 = e0.e(type);
                                            z12 = z14;
                                            aVar6.f30210j = true;
                                            if (Iterable.class.isAssignableFrom(e11)) {
                                                if (type instanceof ParameterizedType) {
                                                    a0Var2.f(e0.d(0, (ParameterizedType) type), annotationArr4);
                                                    vVar2 = new t(new v.j(value3, encoded));
                                                } else {
                                                    throw e0.j(method2, i13, e11.getSimpleName() + " must include generic type (e.g., " + e11.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                            } else if (e11.isArray()) {
                                                a0Var2.f(y.a.a(e11.getComponentType()), annotationArr4);
                                                vVar2 = new u(new v.j(value3, encoded));
                                            } else {
                                                a0Var2.f(type, annotationArr4);
                                                lVar = new v.j<>(value3, encoded);
                                                vVar2 = lVar;
                                            }
                                            aVar3 = aVar4;
                                            i12 = i17;
                                            if (vVar2 != null) {
                                                if (vVar == null) {
                                                    vVar = vVar2;
                                                } else {
                                                    throw e0.j(method2, i13, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                                }
                                            }
                                            i17 = i12 + 1;
                                            aVar4 = aVar3;
                                            length3 = i18;
                                            i16 = i19;
                                            length4 = i20;
                                            str4 = str2;
                                            vVarArr3 = vVarArr2;
                                            z14 = z12;
                                        } else {
                                            z12 = z14;
                                            if (annotation2 instanceof ut.v) {
                                                aVar5.c(i13, type);
                                                boolean encoded2 = ((ut.v) annotation2).encoded();
                                                Class<?> e12 = e0.e(type);
                                                aVar6.f30211k = true;
                                                if (Iterable.class.isAssignableFrom(e12)) {
                                                    if (type instanceof ParameterizedType) {
                                                        a0Var2.f(e0.d(0, (ParameterizedType) type), annotationArr4);
                                                        vVar2 = new t(new v.l(encoded2));
                                                    } else {
                                                        throw e0.j(method2, i13, e12.getSimpleName() + " must include generic type (e.g., " + e12.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                } else if (e12.isArray()) {
                                                    a0Var2.f(y.a.a(e12.getComponentType()), annotationArr4);
                                                    vVar2 = new u(new v.l(encoded2));
                                                } else {
                                                    a0Var2.f(type, annotationArr4);
                                                    lVar = new v.l<>(encoded2);
                                                    vVar2 = lVar;
                                                }
                                                aVar3 = aVar4;
                                                i12 = i17;
                                                if (vVar2 != null) {
                                                }
                                                i17 = i12 + 1;
                                                aVar4 = aVar3;
                                                length3 = i18;
                                                i16 = i19;
                                                length4 = i20;
                                                str4 = str2;
                                                vVarArr3 = vVarArr2;
                                                z14 = z12;
                                            } else {
                                                i12 = i17;
                                                if (annotation2 instanceof ut.u) {
                                                    aVar5.c(i13, type);
                                                    Class<?> e13 = e0.e(type);
                                                    aVar6.f30212l = true;
                                                    if (Map.class.isAssignableFrom(e13)) {
                                                        Type f10 = e0.f(type, e13);
                                                        if (f10 instanceof ParameterizedType) {
                                                            ParameterizedType parameterizedType = (ParameterizedType) f10;
                                                            Type d5 = e0.d(0, parameterizedType);
                                                            if (String.class == d5) {
                                                                a0Var2.f(e0.d(1, parameterizedType), annotationArr4);
                                                                uVar2 = new v.k<>(method2, i13, ((ut.u) annotation2).encoded());
                                                            } else {
                                                                throw e0.j(method2, i13, "@QueryMap keys must be of type String: " + d5, new Object[0]);
                                                            }
                                                        } else {
                                                            throw e0.j(method2, i13, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                        }
                                                    } else {
                                                        throw e0.j(method2, i13, "@QueryMap parameter type must be Map.", new Object[0]);
                                                    }
                                                } else {
                                                    if (annotation2 instanceof ut.i) {
                                                        aVar5.c(i13, type);
                                                        String value4 = ((ut.i) annotation2).value();
                                                        Class<?> e14 = e0.e(type);
                                                        if (Iterable.class.isAssignableFrom(e14)) {
                                                            if (type instanceof ParameterizedType) {
                                                                a0Var2.f(e0.d(0, (ParameterizedType) type), annotationArr4);
                                                                uVar3 = new t(new v.d(value4));
                                                            } else {
                                                                throw e0.j(method2, i13, e14.getSimpleName() + " must include generic type (e.g., " + e14.getSimpleName() + "<String>)", new Object[0]);
                                                            }
                                                        } else if (e14.isArray()) {
                                                            a0Var2.f(y.a.a(e14.getComponentType()), annotationArr4);
                                                            uVar3 = new u(new v.d(value4));
                                                        } else {
                                                            a0Var2.f(type, annotationArr4);
                                                            uVar2 = new v.d<>(value4);
                                                        }
                                                        uVar2 = uVar3;
                                                    } else if (annotation2 instanceof ut.j) {
                                                        if (type == Headers.class) {
                                                            uVar2 = new v.f(i13, method2);
                                                        } else {
                                                            aVar5.c(i13, type);
                                                            Class<?> e15 = e0.e(type);
                                                            if (Map.class.isAssignableFrom(e15)) {
                                                                Type f11 = e0.f(type, e15);
                                                                if (f11 instanceof ParameterizedType) {
                                                                    ParameterizedType parameterizedType2 = (ParameterizedType) f11;
                                                                    Type d10 = e0.d(0, parameterizedType2);
                                                                    if (String.class == d10) {
                                                                        a0Var2.f(e0.d(1, parameterizedType2), annotationArr4);
                                                                        uVar2 = new v.e<>(method2, i13);
                                                                    } else {
                                                                        throw e0.j(method2, i13, "@HeaderMap keys must be of type String: " + d10, new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw e0.j(method2, i13, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                                }
                                                            } else {
                                                                throw e0.j(method2, i13, "@HeaderMap parameter type must be Map.", new Object[0]);
                                                            }
                                                        }
                                                    } else if (annotation2 instanceof ut.c) {
                                                        aVar5.c(i13, type);
                                                        if (aVar6.f30216p) {
                                                            ut.c cVar = (ut.c) annotation2;
                                                            String value5 = cVar.value();
                                                            boolean encoded3 = cVar.encoded();
                                                            aVar6.f30207f = true;
                                                            Class<?> e16 = e0.e(type);
                                                            if (Iterable.class.isAssignableFrom(e16)) {
                                                                if (type instanceof ParameterizedType) {
                                                                    a0Var2.f(e0.d(0, (ParameterizedType) type), annotationArr4);
                                                                    uVar3 = new t(new v.b(value5, encoded3));
                                                                } else {
                                                                    throw e0.j(method2, i13, e16.getSimpleName() + " must include generic type (e.g., " + e16.getSimpleName() + "<String>)", new Object[0]);
                                                                }
                                                            } else if (e16.isArray()) {
                                                                a0Var2.f(y.a.a(e16.getComponentType()), annotationArr4);
                                                                uVar3 = new u(new v.b(value5, encoded3));
                                                            } else {
                                                                a0Var2.f(type, annotationArr4);
                                                                uVar2 = new v.b<>(value5, encoded3);
                                                            }
                                                            uVar2 = uVar3;
                                                        } else {
                                                            throw e0.j(method2, i13, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                        }
                                                    } else if (annotation2 instanceof ut.d) {
                                                        aVar5.c(i13, type);
                                                        if (aVar6.f30216p) {
                                                            Class<?> e17 = e0.e(type);
                                                            if (Map.class.isAssignableFrom(e17)) {
                                                                Type f12 = e0.f(type, e17);
                                                                if (f12 instanceof ParameterizedType) {
                                                                    ParameterizedType parameterizedType3 = (ParameterizedType) f12;
                                                                    Type d11 = e0.d(0, parameterizedType3);
                                                                    if (String.class == d11) {
                                                                        a0Var2.f(e0.d(1, parameterizedType3), annotationArr4);
                                                                        aVar6.f30207f = true;
                                                                        uVar2 = new v.c<>(method2, i13, ((ut.d) annotation2).encoded());
                                                                    } else {
                                                                        throw e0.j(method2, i13, "@FieldMap keys must be of type String: " + d11, new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw e0.j(method2, i13, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                                }
                                                            } else {
                                                                throw e0.j(method2, i13, "@FieldMap parameter type must be Map.", new Object[0]);
                                                            }
                                                        } else {
                                                            throw e0.j(method2, i13, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                        }
                                                    } else {
                                                        boolean z16 = annotation2 instanceof ut.q;
                                                        Annotation[] annotationArr5 = aVar6.f30204c;
                                                        if (z16) {
                                                            aVar5.c(i13, type);
                                                            if (aVar6.f30217q) {
                                                                ut.q qVar = (ut.q) annotation2;
                                                                aVar6.f30208g = true;
                                                                String value6 = qVar.value();
                                                                Class<?> e18 = e0.e(type);
                                                                if (value6.isEmpty()) {
                                                                    boolean isAssignableFrom = Iterable.class.isAssignableFrom(e18);
                                                                    v.m mVar = v.m.f30168a;
                                                                    if (isAssignableFrom) {
                                                                        if (type instanceof ParameterizedType) {
                                                                            if (MultipartBody.Part.class.isAssignableFrom(e0.e(e0.d(0, (ParameterizedType) type)))) {
                                                                                uVar2 = new t(mVar);
                                                                            } else {
                                                                                throw e0.j(method2, i13, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                            }
                                                                        } else {
                                                                            throw e0.j(method2, i13, e18.getSimpleName() + " must include generic type (e.g., " + e18.getSimpleName() + "<String>)", new Object[0]);
                                                                        }
                                                                    } else if (e18.isArray()) {
                                                                        if (MultipartBody.Part.class.isAssignableFrom(e18.getComponentType())) {
                                                                            uVar2 = new u(mVar);
                                                                        } else {
                                                                            throw e0.j(method2, i13, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                        }
                                                                    } else if (MultipartBody.Part.class.isAssignableFrom(e18)) {
                                                                        vVar2 = mVar;
                                                                        aVar3 = aVar4;
                                                                    } else {
                                                                        throw e0.j(method2, i13, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                    }
                                                                } else {
                                                                    y.a aVar7 = aVar4;
                                                                    String[] strArr = {"Content-Disposition", a0.f.i("form-data; name=\"", value6, "\""), "Content-Transfer-Encoding", qVar.encoding()};
                                                                    Headers.f26025b.getClass();
                                                                    Headers c10 = Headers.Companion.c(strArr);
                                                                    if (Iterable.class.isAssignableFrom(e18)) {
                                                                        if (type instanceof ParameterizedType) {
                                                                            Type d12 = e0.d(0, (ParameterizedType) type);
                                                                            if (!MultipartBody.Part.class.isAssignableFrom(e0.e(d12))) {
                                                                                uVar = new t(new v.g(method2, i13, c10, a0Var2.d(d12, annotationArr4, annotationArr5)));
                                                                            } else {
                                                                                throw e0.j(method2, i13, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                            }
                                                                        } else {
                                                                            throw e0.j(method2, i13, e18.getSimpleName() + " must include generic type (e.g., " + e18.getSimpleName() + "<String>)", new Object[0]);
                                                                        }
                                                                    } else if (e18.isArray()) {
                                                                        Class<?> a10 = y.a.a(e18.getComponentType());
                                                                        if (!MultipartBody.Part.class.isAssignableFrom(a10)) {
                                                                            uVar = new u(new v.g(method2, i13, c10, a0Var2.d(a10, annotationArr4, annotationArr5)));
                                                                        } else {
                                                                            throw e0.j(method2, i13, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                        }
                                                                    } else if (!MultipartBody.Part.class.isAssignableFrom(e18)) {
                                                                        vVar2 = new v.g<>(method2, i13, c10, a0Var2.d(type, annotationArr4, annotationArr5));
                                                                        aVar3 = aVar7;
                                                                    } else {
                                                                        throw e0.j(method2, i13, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                    }
                                                                    vVar2 = uVar;
                                                                    aVar3 = aVar7;
                                                                }
                                                            } else {
                                                                throw e0.j(method2, i13, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                            }
                                                        } else {
                                                            y.a aVar8 = aVar4;
                                                            if (annotation2 instanceof ut.r) {
                                                                aVar3 = aVar8;
                                                                aVar3.c(i13, type);
                                                                if (aVar3.f30217q) {
                                                                    aVar3.f30208g = true;
                                                                    Class<?> e19 = e0.e(type);
                                                                    if (Map.class.isAssignableFrom(e19)) {
                                                                        Type f13 = e0.f(type, e19);
                                                                        if (f13 instanceof ParameterizedType) {
                                                                            ParameterizedType parameterizedType4 = (ParameterizedType) f13;
                                                                            Type d13 = e0.d(0, parameterizedType4);
                                                                            if (String.class == d13) {
                                                                                Type d14 = e0.d(1, parameterizedType4);
                                                                                if (!MultipartBody.Part.class.isAssignableFrom(e0.e(d14))) {
                                                                                    oVar = new v.h<>(method2, i13, a0Var2.d(d14, annotationArr4, annotationArr5), ((ut.r) annotation2).encoding());
                                                                                } else {
                                                                                    throw e0.j(method2, i13, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                                                }
                                                                            } else {
                                                                                throw e0.j(method2, i13, "@PartMap keys must be of type String: " + d13, new Object[0]);
                                                                            }
                                                                        } else {
                                                                            throw e0.j(method2, i13, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                                        }
                                                                    } else {
                                                                        throw e0.j(method2, i13, "@PartMap parameter type must be Map.", new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw e0.j(method2, i13, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                                }
                                                            } else {
                                                                aVar3 = aVar8;
                                                                if (annotation2 instanceof ut.a) {
                                                                    aVar3.c(i13, type);
                                                                    if (!aVar3.f30216p && !aVar3.f30217q) {
                                                                        if (!aVar3.h) {
                                                                            try {
                                                                                f<T, RequestBody> d15 = a0Var2.d(type, annotationArr4, annotationArr5);
                                                                                aVar3.h = true;
                                                                                oVar = new v.a<>(method2, i13, d15);
                                                                            } catch (RuntimeException e20) {
                                                                                throw e0.k(method2, e20, i13, "Unable to create @Body converter for %s", type);
                                                                            }
                                                                        } else {
                                                                            throw e0.j(method2, i13, "Multiple @Body method annotations found.", new Object[0]);
                                                                        }
                                                                    } else {
                                                                        throw e0.j(method2, i13, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                                    }
                                                                } else if (annotation2 instanceof ut.x) {
                                                                    aVar3.c(i13, type);
                                                                    Class<?> e21 = e0.e(type);
                                                                    for (int i21 = i13 - 1; i21 >= 0; i21--) {
                                                                        v<?> vVar3 = aVar3.f30221v[i21];
                                                                        if ((vVar3 instanceof v.o) && ((v.o) vVar3).f30171a.equals(e21)) {
                                                                            throw e0.j(method2, i13, "@Tag type " + e21.getName() + " is duplicate of parameter #" + (i21 + 1) + " and would always overwrite its value.", new Object[0]);
                                                                        }
                                                                    }
                                                                    oVar = new v.o<>(e21);
                                                                } else {
                                                                    vVar2 = null;
                                                                }
                                                            }
                                                            vVar2 = oVar;
                                                        }
                                                        aVar5 = aVar3;
                                                        aVar6 = aVar5;
                                                    }
                                                    if (vVar2 != null) {
                                                    }
                                                    i17 = i12 + 1;
                                                    aVar4 = aVar3;
                                                    length3 = i18;
                                                    i16 = i19;
                                                    length4 = i20;
                                                    str4 = str2;
                                                    vVarArr3 = vVarArr2;
                                                    z14 = z12;
                                                }
                                                vVar2 = uVar2;
                                                aVar3 = aVar4;
                                                if (vVar2 != null) {
                                                }
                                                i17 = i12 + 1;
                                                aVar4 = aVar3;
                                                length3 = i18;
                                                i16 = i19;
                                                length4 = i20;
                                                str4 = str2;
                                                vVarArr3 = vVarArr2;
                                                z14 = z12;
                                            }
                                        }
                                    }
                                }
                                z12 = z14;
                                vVarArr2 = vVarArr3;
                                aVar3 = aVar4;
                                i12 = i17;
                                if (vVar2 != null) {
                                }
                                i17 = i12 + 1;
                                aVar4 = aVar3;
                                length3 = i18;
                                i16 = i19;
                                length4 = i20;
                                str4 = str2;
                                vVarArr3 = vVarArr2;
                                z14 = z12;
                            }
                            aVar = aVar4;
                            i10 = length3;
                            i11 = i16;
                            z11 = z14;
                            str = str4;
                            vVarArr = vVarArr3;
                            aVar2 = aVar5;
                            aVar5 = aVar6;
                        } else {
                            aVar = aVar4;
                            annotationArr = annotationArr3;
                            i10 = length3;
                            i11 = i16;
                            z11 = z14;
                            str = str4;
                            vVarArr = vVarArr3;
                            vVar = null;
                            aVar2 = aVar5;
                        }
                        if (vVar == null) {
                            if (z11) {
                                try {
                                    if (e0.e(type) == cs.a.class) {
                                        aVar5.f30222w = true;
                                        vVar = null;
                                    }
                                } catch (NoClassDefFoundError unused) {
                                }
                            }
                            throw e0.j(method2, i13, "No Retrofit annotation found.", new Object[0]);
                        }
                        vVarArr[i13] = vVar;
                        i13++;
                        z14 = false;
                        z13 = true;
                        aVar4 = aVar;
                        aVar5 = aVar2;
                        annotationArr3 = annotationArr;
                        length3 = i10;
                        i16 = i11;
                        str4 = str;
                    }
                    String str5 = str4;
                    if (aVar5.f30218r == null && !aVar5.f30213m) {
                        throw e0.i(method2, null, "Missing either @%s URL or @Url parameter.", aVar5.f30214n);
                    }
                    boolean z17 = aVar5.f30216p;
                    if (!z17 && !aVar5.f30217q && !aVar5.f30215o && aVar5.h) {
                        throw e0.i(method2, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    }
                    if (z17 && !aVar5.f30207f) {
                        throw e0.i(method2, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                    }
                    if (aVar5.f30217q && !aVar5.f30208g) {
                        throw e0.i(method2, null, "Multipart method must contain at least one @Part.", new Object[0]);
                    }
                    y yVar = new y(aVar5);
                    Type genericReturnType2 = method.getGenericReturnType();
                    if (!e0.g(genericReturnType2)) {
                        if (genericReturnType2 != Void.TYPE) {
                            Annotation[] annotations = method.getAnnotations();
                            boolean z18 = yVar.f30199k;
                            if (z18) {
                                Type type2 = ((ParameterizedType) method.getGenericParameterTypes()[r4.length - 1]).getActualTypeArguments()[0];
                                if (type2 instanceof WildcardType) {
                                    type2 = ((WildcardType) type2).getLowerBounds()[0];
                                }
                                if (e0.e(type2) == z.class && (type2 instanceof ParameterizedType)) {
                                    type2 = e0.d(0, (ParameterizedType) type2);
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                genericReturnType = new e0.b(null, b.class, type2);
                                if (!e0.h(annotations, c0.class)) {
                                    Annotation[] annotationArr6 = new Annotation[annotations.length + 1];
                                    annotationArr6[0] = d0.f30073a;
                                    System.arraycopy(annotations, 0, annotationArr6, 1, annotations.length);
                                    annotations = annotationArr6;
                                }
                            } else {
                                genericReturnType = method.getGenericReturnType();
                                z10 = false;
                            }
                            try {
                                c<?, ?> a11 = a0Var.a(genericReturnType, annotations);
                                Type a12 = a11.a();
                                if (a12 != Response.class) {
                                    if (a12 != z.class) {
                                        if (yVar.f30192c.equals(str5) && !Void.class.equals(a12)) {
                                            throw e0.i(method, null, "HEAD method must use Void as response type.", new Object[0]);
                                        }
                                        try {
                                            f<ResponseBody, T> e22 = a0Var.e(a12, method.getAnnotations());
                                            Call.Factory factory = a0Var.f30064b;
                                            if (!z18) {
                                                return new i.a(yVar, factory, e22, a11);
                                            }
                                            if (z10) {
                                                return new i.c(yVar, factory, e22, a11);
                                            }
                                            return new i.b(yVar, factory, e22, a11);
                                        } catch (RuntimeException e23) {
                                            throw e0.i(method, e23, "Unable to create converter for %s", a12);
                                        }
                                    }
                                    throw e0.i(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                                }
                                throw e0.i(method, null, "'" + e0.e(a12).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                            } catch (RuntimeException e24) {
                                throw e0.i(method, e24, "Unable to create call adapter for %s", genericReturnType);
                            }
                        }
                        throw e0.i(method, null, "Service methods cannot return void.", new Object[0]);
                    }
                    throw e0.i(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                throw e0.i(method2, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }
        throw e0.i(method2, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str3);
    }

    public abstract T a(Object[] objArr);
}
