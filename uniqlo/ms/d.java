package ms;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.k0;
import zr.l0;

/* compiled from: ClassReference.kt */
@Metadata
/* loaded from: classes2.dex */
public final class d implements ts.b<Object>, c {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f23704b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Map<Class<? extends yr.b<?>>, Integer> f23705c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f23706d;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f23707a;

    /* compiled from: ClassReference.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        int i10 = 0;
        List e10 = zr.p.e(Function0.class, Function1.class, Function2.class, ls.n.class, ls.o.class, ls.p.class, ls.q.class, ls.r.class, ls.s.class, ls.t.class, ls.a.class, ls.b.class, ls.c.class, ls.d.class, ls.e.class, ls.f.class, ls.g.class, ls.h.class, ls.i.class, ls.j.class, ls.k.class, ls.l.class, ls.m.class);
        ArrayList arrayList = new ArrayList(zr.q.i(e10));
        for (Object obj : e10) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                arrayList.add(new Pair((Class) obj, Integer.valueOf(i10)));
                i10 = i11;
            } else {
                zr.p.h();
                throw null;
            }
        }
        f23705c = l0.i(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb2 = new StringBuilder("kotlin.jvm.internal.");
            Intrinsics.c(str);
            sb2.append(kotlin.text.r.P(str, str));
            sb2.append("CompanionObject");
            hashMap3.put(sb2.toString(), str.concat(".Companion"));
        }
        for (Map.Entry<Class<? extends yr.b<?>>, Integer> entry : f23705c.entrySet()) {
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(k0.a(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, kotlin.text.r.P(str2, str2));
        }
        f23706d = linkedHashMap;
    }

    public d(@NotNull Class<?> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f23707a = jClass;
    }

    @Override // ms.c
    @NotNull
    public final Class<?> a() {
        return this.f23707a;
    }

    public final String b() {
        String str;
        f23704b.getClass();
        Class<?> jClass = this.f23707a;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        String str2 = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (jClass.isLocalClass()) {
            String missingDelimiterValue = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                String O = kotlin.text.r.O(missingDelimiterValue, enclosingMethod.getName() + '$', missingDelimiterValue);
                if (O != null) {
                    return O;
                }
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return kotlin.text.r.O(missingDelimiterValue, enclosingConstructor.getName() + '$', missingDelimiterValue);
            }
            Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
            Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
            int w10 = kotlin.text.r.w(missingDelimiterValue, '$', 0, false, 6);
            if (w10 != -1) {
                String substring = missingDelimiterValue.substring(w10 + 1, missingDelimiterValue.length());
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                return substring;
            }
            return missingDelimiterValue;
        }
        boolean isArray = jClass.isArray();
        LinkedHashMap linkedHashMap = f23706d;
        if (isArray) {
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            if (str2 == null) {
                return "Array";
            }
            return str2;
        }
        String str3 = (String) linkedHashMap.get(jClass.getName());
        if (str3 == null) {
            return jClass.getSimpleName();
        }
        return str3;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof d) && Intrinsics.a(ks.a.a(this), ks.a.a((ts.b) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ks.a.a(this).hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f23707a.toString() + " (Kotlin reflection is not available)";
    }
}
