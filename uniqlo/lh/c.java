package lh;

import com.google.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import jh.s;
import jj.jq;
import lh.n;
import mp.t;
import nh.a;

/* compiled from: ConstructorConstructor.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Map<Type, jh.i<?>> f22451a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f22452b = true;

    /* renamed from: c, reason: collision with root package name */
    public final List<jh.s> f22453c;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class a<T> implements m<T> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ jh.i f22454a;

        public a(jh.i iVar, Type type) {
            this.f22454a = iVar;
        }

        @Override // lh.m
        public final T w() {
            return (T) this.f22454a.a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class b<T> implements m<T> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ jh.i f22455a;

        public b(jh.i iVar, Type type) {
            this.f22455a = iVar;
        }

        @Override // lh.m
        public final T w() {
            return (T) this.f22455a.a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* renamed from: lh.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0293c<T> implements m<T> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22456a;

        public C0293c(String str) {
            this.f22456a = str;
        }

        @Override // lh.m
        public final T w() {
            throw new JsonIOException(this.f22456a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ConstructorConstructor.java */
    /* loaded from: classes2.dex */
    public class d<T> implements m<T> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22457a;

        public d(String str) {
            this.f22457a = str;
        }

        @Override // lh.m
        public final T w() {
            throw new JsonIOException(this.f22457a);
        }
    }

    public c(List list, Map map) {
        this.f22451a = map;
        this.f22453c = list;
    }

    public static String a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> m<T> b(oh.a<T> aVar) {
        m<T> mVar;
        m<T> mVar2;
        boolean z10;
        String str;
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        Map<Type, jh.i<?>> map = this.f22451a;
        jh.i<?> iVar = map.get(type);
        if (iVar != null) {
            return new a(iVar, type);
        }
        jh.i<?> iVar2 = map.get(rawType);
        if (iVar2 != null) {
            return new b(iVar2, type);
        }
        m<T> mVar3 = null;
        if (EnumSet.class.isAssignableFrom(rawType)) {
            mVar = new e(type);
        } else if (rawType == EnumMap.class) {
            mVar = new f(type);
        } else {
            mVar = null;
        }
        if (mVar != null) {
            return mVar;
        }
        s.a a10 = n.a(this.f22453c, rawType);
        if (!Modifier.isAbstract(rawType.getModifiers())) {
            try {
                Constructor<? super T> declaredConstructor = rawType.getDeclaredConstructor(new Class[0]);
                s.a aVar2 = s.a.ALLOW;
                if (a10 != aVar2 && (!n.a.f22490a.a(null, declaredConstructor) || (a10 == s.a.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    mVar2 = new g("Unable to invoke no-args constructor of " + rawType + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
                } else {
                    if (a10 == aVar2) {
                        a.AbstractC0329a abstractC0329a = nh.a.f24430a;
                        try {
                            declaredConstructor.setAccessible(true);
                            str = null;
                        } catch (Exception e10) {
                            str = "Failed making constructor '" + nh.a.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e10.getMessage();
                        }
                        if (str != null) {
                            mVar2 = new h(str);
                        }
                    }
                    mVar2 = new i(declaredConstructor);
                }
            } catch (NoSuchMethodException unused) {
                mVar2 = null;
            }
            if (mVar2 == null) {
                return mVar2;
            }
            if (Collection.class.isAssignableFrom(rawType)) {
                if (SortedSet.class.isAssignableFrom(rawType)) {
                    mVar3 = new ac.g();
                } else if (Set.class.isAssignableFrom(rawType)) {
                    mVar3 = new t();
                } else if (Queue.class.isAssignableFrom(rawType)) {
                    mVar3 = new a7.g();
                } else {
                    mVar3 = new aj.t();
                }
            } else if (Map.class.isAssignableFrom(rawType)) {
                if (ConcurrentNavigableMap.class.isAssignableFrom(rawType)) {
                    mVar3 = new nd.d();
                } else if (ConcurrentMap.class.isAssignableFrom(rawType)) {
                    mVar3 = new dm.c();
                } else if (SortedMap.class.isAssignableFrom(rawType)) {
                    mVar3 = new jq();
                } else if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(oh.a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
                    mVar3 = new b8.a();
                } else {
                    mVar3 = new cl.c();
                }
            }
            if (mVar3 != null) {
                return mVar3;
            }
            String a11 = a(rawType);
            if (a11 != null) {
                return new C0293c(a11);
            }
            if (a10 == s.a.ALLOW) {
                if (this.f22452b) {
                    return new lh.b(rawType);
                }
                return new lh.d("Unable to create instance of " + rawType + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
            }
            return new d("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
        }
        mVar2 = null;
        if (mVar2 == null) {
        }
    }

    public final String toString() {
        return this.f22451a.toString();
    }
}
