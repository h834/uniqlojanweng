package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.Excluder;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import jh.h;
import jh.s;
import jh.w;
import jh.x;
import lh.m;
import lh.n;
import nh.a;

/* loaded from: classes2.dex */
public final class ReflectiveTypeAdapterFactory implements x {

    /* renamed from: a, reason: collision with root package name */
    public final lh.c f10217a;

    /* renamed from: b, reason: collision with root package name */
    public final jh.c f10218b;

    /* renamed from: c, reason: collision with root package name */
    public final Excluder f10219c;

    /* renamed from: d, reason: collision with root package name */
    public final JsonAdapterAnnotationTypeAdapterFactory f10220d;

    /* renamed from: e, reason: collision with root package name */
    public final List<s> f10221e;

    /* loaded from: classes2.dex */
    public static abstract class a<T, A> extends w<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Map<String, b> f10222a;

        public a(LinkedHashMap linkedHashMap) {
            this.f10222a = linkedHashMap;
        }

        @Override // jh.w
        public final T a(ph.a aVar) {
            if (aVar.O0() == ph.b.NULL) {
                aVar.K0();
                return null;
            }
            A c10 = c();
            try {
                aVar.h();
                while (aVar.s0()) {
                    b bVar = this.f10222a.get(aVar.I0());
                    if (bVar != null && bVar.f10227e) {
                        e(c10, aVar, bVar);
                    }
                    aVar.U0();
                }
                aVar.e0();
                return d(c10);
            } catch (IllegalAccessException e10) {
                a.AbstractC0329a abstractC0329a = nh.a.f24430a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
            } catch (IllegalStateException e11) {
                throw new JsonSyntaxException(e11);
            }
        }

        @Override // jh.w
        public final void b(ph.c cVar, T t7) {
            if (t7 == null) {
                cVar.m0();
                return;
            }
            cVar.C();
            try {
                Iterator<b> it = this.f10222a.values().iterator();
                while (it.hasNext()) {
                    it.next().c(cVar, t7);
                }
                cVar.e0();
            } catch (IllegalAccessException e10) {
                a.AbstractC0329a abstractC0329a = nh.a.f24430a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
            }
        }

        public abstract A c();

        public abstract T d(A a10);

        public abstract void e(A a10, ph.a aVar, b bVar);
    }

    /* loaded from: classes2.dex */
    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f10223a;

        /* renamed from: b, reason: collision with root package name */
        public final Field f10224b;

        /* renamed from: c, reason: collision with root package name */
        public final String f10225c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f10226d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f10227e;

        public b(String str, Field field, boolean z10, boolean z11) {
            this.f10223a = str;
            this.f10224b = field;
            this.f10225c = field.getName();
            this.f10226d = z10;
            this.f10227e = z11;
        }

        public abstract void a(ph.a aVar, int i10, Object[] objArr);

        public abstract void b(ph.a aVar, Object obj);

        public abstract void c(ph.c cVar, Object obj);
    }

    /* loaded from: classes2.dex */
    public static final class d<T> extends a<T, Object[]> {

        /* renamed from: e, reason: collision with root package name */
        public static final HashMap f10229e;

        /* renamed from: b, reason: collision with root package name */
        public final Constructor<T> f10230b;

        /* renamed from: c, reason: collision with root package name */
        public final Object[] f10231c;

        /* renamed from: d, reason: collision with root package name */
        public final HashMap f10232d;

        static {
            HashMap hashMap = new HashMap();
            hashMap.put(Byte.TYPE, (byte) 0);
            hashMap.put(Short.TYPE, (short) 0);
            hashMap.put(Integer.TYPE, 0);
            hashMap.put(Long.TYPE, 0L);
            hashMap.put(Float.TYPE, Float.valueOf(0.0f));
            hashMap.put(Double.TYPE, Double.valueOf(0.0d));
            hashMap.put(Character.TYPE, (char) 0);
            hashMap.put(Boolean.TYPE, Boolean.FALSE);
            f10229e = hashMap;
        }

        public d(Class cls, LinkedHashMap linkedHashMap, boolean z10) {
            super(linkedHashMap);
            this.f10232d = new HashMap();
            a.AbstractC0329a abstractC0329a = nh.a.f24430a;
            Constructor<T> b9 = abstractC0329a.b(cls);
            this.f10230b = b9;
            if (z10) {
                ReflectiveTypeAdapterFactory.a(null, b9);
            } else {
                nh.a.e(b9);
            }
            String[] c10 = abstractC0329a.c(cls);
            for (int i10 = 0; i10 < c10.length; i10++) {
                this.f10232d.put(c10[i10], Integer.valueOf(i10));
            }
            Class<?>[] parameterTypes = this.f10230b.getParameterTypes();
            this.f10231c = new Object[parameterTypes.length];
            for (int i11 = 0; i11 < parameterTypes.length; i11++) {
                this.f10231c[i11] = f10229e.get(parameterTypes[i11]);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
        public final Object[] c() {
            return (Object[]) this.f10231c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
        public final Object d(Object[] objArr) {
            Object[] objArr2 = objArr;
            Constructor<T> constructor = this.f10230b;
            try {
                return constructor.newInstance(objArr2);
            } catch (IllegalAccessException e10) {
                a.AbstractC0329a abstractC0329a = nh.a.f24430a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + nh.a.b(constructor) + "' with args " + Arrays.toString(objArr2), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + nh.a.b(constructor) + "' with args " + Arrays.toString(objArr2), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + nh.a.b(constructor) + "' with args " + Arrays.toString(objArr2), e13.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
        public final void e(Object[] objArr, ph.a aVar, b bVar) {
            Object[] objArr2 = objArr;
            HashMap hashMap = this.f10232d;
            String str = bVar.f10225c;
            Integer num = (Integer) hashMap.get(str);
            if (num != null) {
                bVar.a(aVar, num.intValue(), objArr2);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + nh.a.b(this.f10230b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public ReflectiveTypeAdapterFactory(lh.c cVar, jh.b bVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.f10217a = cVar;
        this.f10218b = bVar;
        this.f10219c = excluder;
        this.f10220d = jsonAdapterAnnotationTypeAdapterFactory;
        this.f10221e = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (n.a.f22490a.a(obj, accessibleObject)) {
        } else {
            throw new JsonIOException(a0.f.h(nh.a.d(accessibleObject, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    @Override // jh.x
    public final <T> w<T> b(h hVar, oh.a<T> aVar) {
        boolean z10;
        Class<? super T> rawType = aVar.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        s.a a10 = n.a(this.f10221e, rawType);
        if (a10 != s.a.BLOCK_ALL) {
            if (a10 == s.a.BLOCK_INACCESSIBLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = z10;
            if (nh.a.f24430a.d(rawType)) {
                return new d(rawType, c(hVar, aVar, rawType, z11, true), z11);
            }
            return new c(this.f10217a.b(aVar), c(hVar, aVar, rawType, z11, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ea  */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v9, types: [nh.a$a] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinkedHashMap c(h hVar, oh.a aVar, Class cls, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        Method method;
        kh.b bVar;
        ArrayList arrayList;
        ?? singletonList;
        int size;
        ?? r52;
        b bVar2;
        int i10;
        int i11;
        Field[] fieldArr;
        Class cls2;
        LinkedHashMap linkedHashMap;
        w wVar;
        ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory = this;
        h hVar2 = hVar;
        Class cls3 = cls;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap2;
        }
        oh.a aVar2 = aVar;
        boolean z14 = z10;
        Class cls4 = cls3;
        while (cls4 != Object.class) {
            Field[] declaredFields = cls4.getDeclaredFields();
            boolean z15 = false;
            boolean z16 = true;
            if (cls4 == cls3 || declaredFields.length <= 0) {
                z12 = z14;
            } else {
                s.a a10 = n.a(reflectiveTypeAdapterFactory.f10221e, cls4);
                if (a10 != s.a.BLOCK_ALL) {
                    z12 = a10 == s.a.BLOCK_INACCESSIBLE;
                } else {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls4 + " (supertype of " + cls3 + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
            }
            int length = declaredFields.length;
            int i12 = 0;
            while (i12 < length) {
                Field field = declaredFields[i12];
                boolean d5 = reflectiveTypeAdapterFactory.d(field, z16);
                boolean d10 = reflectiveTypeAdapterFactory.d(field, z15);
                if (d5 || d10) {
                    if (z11) {
                        if (Modifier.isStatic(field.getModifiers())) {
                            d10 = z15;
                        } else {
                            Method a11 = nh.a.f24430a.a(cls4, field);
                            if (!z12) {
                                nh.a.e(a11);
                            }
                            if (a11.getAnnotation(kh.b.class) != null && field.getAnnotation(kh.b.class) == null) {
                                throw new JsonIOException(a0.f.i("@SerializedName on ", nh.a.d(a11, z15), " is not supported"));
                            }
                            z13 = d10;
                            method = a11;
                            if (!z12 && method == null) {
                                nh.a.e(field);
                            }
                            Type g4 = lh.a.g(aVar2.getType(), cls4, field.getGenericType(), new HashMap());
                            bVar = (kh.b) field.getAnnotation(kh.b.class);
                            if (bVar != null) {
                                singletonList = Collections.singletonList(reflectiveTypeAdapterFactory.f10218b.translateName(field));
                            } else {
                                String value = bVar.value();
                                String[] alternate = bVar.alternate();
                                if (alternate.length == 0) {
                                    singletonList = Collections.singletonList(value);
                                } else {
                                    ArrayList arrayList2 = new ArrayList(alternate.length + (z16 ? 1 : 0));
                                    arrayList2.add(value);
                                    Collections.addAll(arrayList2, alternate);
                                    arrayList = arrayList2;
                                    size = arrayList.size();
                                    r52 = z15;
                                    b bVar3 = null;
                                    ?? r72 = arrayList;
                                    while (r52 < size) {
                                        String str = (String) r72.get(r52);
                                        boolean z17 = r52 != 0 ? z15 : d5;
                                        oh.a<?> aVar3 = oh.a.get(g4);
                                        Class<? super Object> rawType = aVar3.getRawType();
                                        b bVar4 = bVar3;
                                        boolean z18 = (rawType instanceof Class) && rawType.isPrimitive();
                                        int modifiers = field.getModifiers();
                                        boolean z19 = Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers);
                                        kh.a aVar4 = (kh.a) field.getAnnotation(kh.a.class);
                                        if (aVar4 != null) {
                                            reflectiveTypeAdapterFactory.f10220d.getClass();
                                            wVar = JsonAdapterAnnotationTypeAdapterFactory.a(reflectiveTypeAdapterFactory.f10217a, hVar2, aVar3, aVar4);
                                        } else {
                                            wVar = null;
                                        }
                                        boolean z20 = wVar != null;
                                        if (wVar == null) {
                                            wVar = hVar2.g(aVar3);
                                        }
                                        int i13 = r52;
                                        int i14 = size;
                                        Object obj = r72;
                                        Field field2 = field;
                                        int i15 = i12;
                                        int i16 = length;
                                        Field[] fieldArr2 = declaredFields;
                                        Class cls5 = cls4;
                                        LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                        bVar3 = (b) linkedHashMap3.put(str, new e(str, field, z17, z13, z12, method, z20, wVar, hVar, aVar3, z18, z19));
                                        if (bVar4 != null) {
                                            bVar3 = bVar4;
                                        }
                                        reflectiveTypeAdapterFactory = this;
                                        cls4 = cls5;
                                        linkedHashMap2 = linkedHashMap3;
                                        d5 = z17;
                                        i12 = i15;
                                        length = i16;
                                        z16 = true;
                                        z15 = false;
                                        size = i14;
                                        r72 = obj;
                                        field = field2;
                                        declaredFields = fieldArr2;
                                        hVar2 = hVar;
                                        r52 = i13 + 1;
                                    }
                                    bVar2 = bVar3;
                                    Field field3 = field;
                                    i10 = i12;
                                    i11 = length;
                                    fieldArr = declaredFields;
                                    cls2 = cls4;
                                    linkedHashMap = linkedHashMap2;
                                    if (bVar2 != null) {
                                        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + bVar2.f10223a + "'; conflict is caused by fields " + nh.a.c(bVar2.f10224b) + " and " + nh.a.c(field3));
                                    }
                                }
                            }
                            arrayList = singletonList;
                            size = arrayList.size();
                            r52 = z15;
                            b bVar32 = null;
                            ?? r722 = arrayList;
                            while (r52 < size) {
                            }
                            bVar2 = bVar32;
                            Field field32 = field;
                            i10 = i12;
                            i11 = length;
                            fieldArr = declaredFields;
                            cls2 = cls4;
                            linkedHashMap = linkedHashMap2;
                            if (bVar2 != null) {
                            }
                        }
                    }
                    z13 = d10;
                    method = null;
                    if (!z12) {
                        nh.a.e(field);
                    }
                    Type g42 = lh.a.g(aVar2.getType(), cls4, field.getGenericType(), new HashMap());
                    bVar = (kh.b) field.getAnnotation(kh.b.class);
                    if (bVar != null) {
                    }
                    arrayList = singletonList;
                    size = arrayList.size();
                    r52 = z15;
                    b bVar322 = null;
                    ?? r7222 = arrayList;
                    while (r52 < size) {
                    }
                    bVar2 = bVar322;
                    Field field322 = field;
                    i10 = i12;
                    i11 = length;
                    fieldArr = declaredFields;
                    cls2 = cls4;
                    linkedHashMap = linkedHashMap2;
                    if (bVar2 != null) {
                    }
                } else {
                    i10 = i12;
                    i11 = length;
                    fieldArr = declaredFields;
                    cls2 = cls4;
                    linkedHashMap = linkedHashMap2;
                }
                i12 = i10 + 1;
                reflectiveTypeAdapterFactory = this;
                cls4 = cls2;
                linkedHashMap2 = linkedHashMap;
                length = i11;
                declaredFields = fieldArr;
                hVar2 = hVar;
            }
            Class cls6 = cls4;
            aVar2 = oh.a.get(lh.a.g(aVar2.getType(), cls6, cls6.getGenericSuperclass(), new HashMap()));
            cls4 = aVar2.getRawType();
            reflectiveTypeAdapterFactory = this;
            cls3 = cls;
            z14 = z12;
            hVar2 = hVar;
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        if (r0 == false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(Field field, boolean z10) {
        boolean z11;
        boolean z12;
        List<jh.a> list;
        boolean z13;
        boolean z14;
        Class<?> type = field.getType();
        Excluder excluder = this.f10219c;
        if (!excluder.c(type) && !excluder.d(type, z10)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            return false;
        }
        if ((field.getModifiers() & excluder.f10190b) == 0 && ((excluder.f10189a == -1.0d || excluder.f((kh.c) field.getAnnotation(kh.c.class), (kh.d) field.getAnnotation(kh.d.class))) && !field.isSynthetic())) {
            if (!excluder.f10191c) {
                Class<?> type2 = field.getType();
                if (type2.isMemberClass()) {
                    if ((type2.getModifiers() & 8) != 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (!z14) {
                        z13 = true;
                    }
                }
                z13 = false;
            }
            if (!Excluder.e(field.getType())) {
                if (z10) {
                    list = excluder.f10192d;
                } else {
                    list = excluder.f10193e;
                }
                if (!list.isEmpty()) {
                    Objects.requireNonNull(field);
                    Iterator<jh.a> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().b()) {
                        }
                    }
                }
                z12 = false;
                if (!z12) {
                    return false;
                }
                return true;
            }
        }
        z12 = true;
        if (!z12) {
        }
    }

    /* loaded from: classes2.dex */
    public static final class c<T> extends a<T, T> {

        /* renamed from: b, reason: collision with root package name */
        public final m<T> f10228b;

        public c(m mVar, LinkedHashMap linkedHashMap) {
            super(linkedHashMap);
            this.f10228b = mVar;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
        public final T c() {
            return this.f10228b.w();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
        public final void e(T t7, ph.a aVar, b bVar) {
            bVar.b(aVar, t7);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a
        public final T d(T t7) {
            return t7;
        }
    }
}
