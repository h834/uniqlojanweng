package jh;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: Gson.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: o, reason: collision with root package name */
    public static final b f18038o = b.IDENTITY;

    /* renamed from: p, reason: collision with root package name */
    public static final t f18039p = t.DOUBLE;

    /* renamed from: q, reason: collision with root package name */
    public static final t f18040q = t.LAZILY_PARSED_NUMBER;

    /* renamed from: a, reason: collision with root package name */
    public final ThreadLocal<Map<oh.a<?>, w<?>>> f18041a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f18042b;

    /* renamed from: c, reason: collision with root package name */
    public final lh.c f18043c;

    /* renamed from: d, reason: collision with root package name */
    public final JsonAdapterAnnotationTypeAdapterFactory f18044d;

    /* renamed from: e, reason: collision with root package name */
    public final List<x> f18045e;

    /* renamed from: f, reason: collision with root package name */
    public final Map<Type, i<?>> f18046f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f18047g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f18048i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f18049j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f18050k;

    /* renamed from: l, reason: collision with root package name */
    public final List<x> f18051l;

    /* renamed from: m, reason: collision with root package name */
    public final List<x> f18052m;

    /* renamed from: n, reason: collision with root package name */
    public final List<s> f18053n;

    /* compiled from: Gson.java */
    /* loaded from: classes2.dex */
    public static class a<T> extends com.google.gson.internal.bind.f<T> {

        /* renamed from: a, reason: collision with root package name */
        public w<T> f18054a = null;

        @Override // jh.w
        public final T a(ph.a aVar) {
            w<T> wVar = this.f18054a;
            if (wVar != null) {
                return wVar.a(aVar);
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // jh.w
        public final void b(ph.c cVar, T t7) {
            w<T> wVar = this.f18054a;
            if (wVar != null) {
                wVar.b(cVar, t7);
                return;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.internal.bind.f
        public final w<T> c() {
            w<T> wVar = this.f18054a;
            if (wVar != null) {
                return wVar;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }
    }

    public h() {
        x c10;
        Excluder excluder = Excluder.f10188f;
        b bVar = f18038o;
        Map<Type, i<?>> emptyMap = Collections.emptyMap();
        r rVar = r.DEFAULT;
        List<x> emptyList = Collections.emptyList();
        List<x> emptyList2 = Collections.emptyList();
        List emptyList3 = Collections.emptyList();
        List<s> emptyList4 = Collections.emptyList();
        this.f18041a = new ThreadLocal<>();
        this.f18042b = new ConcurrentHashMap();
        this.f18046f = emptyMap;
        lh.c cVar = new lh.c(emptyList4, emptyMap);
        this.f18043c = cVar;
        this.f18047g = false;
        this.h = false;
        this.f18048i = true;
        this.f18049j = false;
        this.f18050k = false;
        this.f18051l = emptyList;
        this.f18052m = emptyList2;
        this.f18053n = emptyList4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.A);
        arrayList.add(com.google.gson.internal.bind.d.c(f18039p));
        arrayList.add(excluder);
        arrayList.addAll(emptyList3);
        arrayList.add(TypeAdapters.f10254p);
        arrayList.add(TypeAdapters.f10246g);
        arrayList.add(TypeAdapters.f10243d);
        arrayList.add(TypeAdapters.f10244e);
        arrayList.add(TypeAdapters.f10245f);
        TypeAdapters.b bVar2 = TypeAdapters.f10249k;
        arrayList.add(TypeAdapters.a(Long.TYPE, Long.class, bVar2));
        arrayList.add(TypeAdapters.a(Double.TYPE, Double.class, new d()));
        arrayList.add(TypeAdapters.a(Float.TYPE, Float.class, new e()));
        x xVar = com.google.gson.internal.bind.c.f10289b;
        t tVar = t.LAZILY_PARSED_NUMBER;
        t tVar2 = f18040q;
        if (tVar2 == tVar) {
            c10 = com.google.gson.internal.bind.c.f10289b;
        } else {
            c10 = com.google.gson.internal.bind.c.c(tVar2);
        }
        arrayList.add(c10);
        arrayList.add(TypeAdapters.h);
        arrayList.add(TypeAdapters.f10247i);
        arrayList.add(TypeAdapters.b(AtomicLong.class, new v(new f(bVar2))));
        arrayList.add(TypeAdapters.b(AtomicLongArray.class, new v(new g(bVar2))));
        arrayList.add(TypeAdapters.f10248j);
        arrayList.add(TypeAdapters.f10250l);
        arrayList.add(TypeAdapters.f10255q);
        arrayList.add(TypeAdapters.f10256r);
        arrayList.add(TypeAdapters.b(BigDecimal.class, TypeAdapters.f10251m));
        arrayList.add(TypeAdapters.b(BigInteger.class, TypeAdapters.f10252n));
        arrayList.add(TypeAdapters.b(lh.k.class, TypeAdapters.f10253o));
        arrayList.add(TypeAdapters.f10257s);
        arrayList.add(TypeAdapters.f10258t);
        arrayList.add(TypeAdapters.f10259v);
        arrayList.add(TypeAdapters.f10260w);
        arrayList.add(TypeAdapters.f10262y);
        arrayList.add(TypeAdapters.u);
        arrayList.add(TypeAdapters.f10241b);
        arrayList.add(DateTypeAdapter.f10206b);
        arrayList.add(TypeAdapters.f10261x);
        if (com.google.gson.internal.sql.a.f10312a) {
            arrayList.add(com.google.gson.internal.sql.a.f10314c);
            arrayList.add(com.google.gson.internal.sql.a.f10313b);
            arrayList.add(com.google.gson.internal.sql.a.f10315d);
        }
        arrayList.add(ArrayTypeAdapter.f10200c);
        arrayList.add(TypeAdapters.f10240a);
        arrayList.add(new CollectionTypeAdapterFactory(cVar));
        arrayList.add(new MapTypeAdapterFactory(cVar));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(cVar);
        this.f18044d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.B);
        arrayList.add(new ReflectiveTypeAdapterFactory(cVar, bVar, excluder, jsonAdapterAnnotationTypeAdapterFactory, emptyList4));
        this.f18045e = Collections.unmodifiableList(arrayList);
    }

    public static void a(double d5) {
        if (!Double.isNaN(d5) && !Double.isInfinite(d5)) {
            return;
        }
        throw new IllegalArgumentException(d5 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    public final Object b(FileReader fileReader, Class cls) {
        return aj.t.h0(cls).cast(c(fileReader, oh.a.get(cls)));
    }

    public final <T> T c(Reader reader, oh.a<T> aVar) {
        ph.a aVar2 = new ph.a(reader);
        aVar2.f27494b = this.f18050k;
        T t7 = (T) f(aVar2, aVar);
        if (t7 != null) {
            try {
                if (aVar2.O0() != ph.b.END_DOCUMENT) {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e10) {
                throw new JsonSyntaxException(e10);
            } catch (IOException e11) {
                throw new JsonIOException(e11);
            }
        }
        return t7;
    }

    public final Object d(Class cls, String str) {
        Object c10;
        oh.a aVar = oh.a.get(cls);
        if (str == null) {
            c10 = null;
        } else {
            c10 = c(new StringReader(str), aVar);
        }
        return aj.t.h0(cls).cast(c10);
    }

    public final <T> T e(m mVar, Class<T> cls) {
        Object f10;
        oh.a<T> aVar = oh.a.get((Class) cls);
        if (mVar == null) {
            f10 = null;
        } else {
            f10 = f(new com.google.gson.internal.bind.a(mVar), aVar);
        }
        return (T) aj.t.h0(cls).cast(f10);
    }

    public final <T> T f(ph.a aVar, oh.a<T> aVar2) {
        boolean z10 = aVar.f27494b;
        boolean z11 = true;
        aVar.f27494b = true;
        try {
            try {
                try {
                    try {
                        try {
                            aVar.O0();
                            z11 = false;
                            T a10 = g(aVar2).a(aVar);
                            aVar.f27494b = z10;
                            return a10;
                        } catch (EOFException e10) {
                            if (z11) {
                                aVar.f27494b = z10;
                                return null;
                            }
                            throw new JsonSyntaxException(e10);
                        }
                    } catch (IllegalStateException e11) {
                        throw new JsonSyntaxException(e11);
                    }
                } catch (IOException e12) {
                    throw new JsonSyntaxException(e12);
                }
            } catch (AssertionError e13) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e13.getMessage(), e13);
            }
        } catch (Throwable th2) {
            aVar.f27494b = z10;
            throw th2;
        }
    }

    public final <T> w<T> g(oh.a<T> aVar) {
        boolean z10;
        Objects.requireNonNull(aVar, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.f18042b;
        w<T> wVar = (w) concurrentHashMap.get(aVar);
        if (wVar != null) {
            return wVar;
        }
        ThreadLocal<Map<oh.a<?>, w<?>>> threadLocal = this.f18041a;
        Map<oh.a<?>, w<?>> map = threadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            threadLocal.set(map);
            z10 = true;
        } else {
            w<T> wVar2 = (w) map.get(aVar);
            if (wVar2 != null) {
                return wVar2;
            }
            z10 = false;
        }
        try {
            a aVar2 = new a();
            map.put(aVar, aVar2);
            Iterator<x> it = this.f18045e.iterator();
            w<T> wVar3 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                wVar3 = it.next().b(this, aVar);
                if (wVar3 != null) {
                    if (aVar2.f18054a == null) {
                        aVar2.f18054a = wVar3;
                        map.put(aVar, wVar3);
                    } else {
                        throw new AssertionError("Delegate is already set");
                    }
                }
            }
            if (wVar3 != null) {
                if (z10) {
                    concurrentHashMap.putAll(map);
                }
                return wVar3;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + aVar);
        } finally {
            if (z10) {
                threadLocal.remove();
            }
        }
    }

    public final <T> w<T> h(x xVar, oh.a<T> aVar) {
        List<x> list = this.f18045e;
        if (!list.contains(xVar)) {
            xVar = this.f18044d;
        }
        boolean z10 = false;
        for (x xVar2 : list) {
            if (!z10) {
                if (xVar2 == xVar) {
                    z10 = true;
                }
            } else {
                w<T> b9 = xVar2.b(this, aVar);
                if (b9 != null) {
                    return b9;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public final ph.c i(Writer writer) {
        if (this.h) {
            writer.write(")]}'\n");
        }
        ph.c cVar = new ph.c(writer);
        if (this.f18049j) {
            cVar.f27513d = "  ";
            cVar.f27514e = ": ";
        }
        cVar.f27516i = this.f18048i;
        cVar.f27515f = this.f18050k;
        cVar.f27518q = this.f18047g;
        return cVar;
    }

    public final String j(Object obj) {
        if (obj == null) {
            n nVar = n.f18056a;
            StringWriter stringWriter = new StringWriter();
            try {
                m(nVar, i(stringWriter));
                return stringWriter.toString();
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            }
        }
        Class cls = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            l(obj, cls, i(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    public final void k(Object obj, FileWriter fileWriter) {
        if (obj != null) {
            try {
                l(obj, obj.getClass(), i(fileWriter));
                return;
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            }
        }
        try {
            m(n.f18056a, i(fileWriter));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    public final void l(Object obj, Class cls, ph.c cVar) {
        w g4 = g(oh.a.get((Type) cls));
        boolean z10 = cVar.f27515f;
        cVar.f27515f = true;
        boolean z11 = cVar.f27516i;
        cVar.f27516i = this.f18048i;
        boolean z12 = cVar.f27518q;
        cVar.f27518q = this.f18047g;
        try {
            try {
                try {
                    g4.b(cVar, obj);
                } catch (IOException e10) {
                    throw new JsonIOException(e10);
                }
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } finally {
            cVar.f27515f = z10;
            cVar.f27516i = z11;
            cVar.f27518q = z12;
        }
    }

    public final void m(n nVar, ph.c cVar) {
        boolean z10 = cVar.f27515f;
        cVar.f27515f = true;
        boolean z11 = cVar.f27516i;
        cVar.f27516i = this.f18048i;
        boolean z12 = cVar.f27518q;
        cVar.f27518q = this.f18047g;
        try {
            try {
                TypeAdapters.f10263z.b(cVar, nVar);
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } finally {
            cVar.f27515f = z10;
            cVar.f27516i = z11;
            cVar.f27518q = z12;
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.f18047g + ",factories:" + this.f18045e + ",instanceCreators:" + this.f18043c + "}";
    }
}
