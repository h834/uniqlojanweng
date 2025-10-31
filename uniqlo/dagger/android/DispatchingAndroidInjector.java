package dagger.android;

import ac.g;
import com.google.android.gms.common.api.a;
import dagger.android.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import xd.o0;

/* loaded from: classes2.dex */
public final class DispatchingAndroidInjector<T> implements a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, wr.a<a.InterfaceC0159a<?>>> f11908a;

    /* loaded from: classes2.dex */
    public static final class InvalidInjectorBindingException extends RuntimeException {
        public InvalidInjectorBindingException(String str, ClassCastException classCastException) {
            super(str, classCastException);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    public DispatchingAndroidInjector(o0 o0Var, o0 o0Var2) {
        int i10;
        o0 o0Var3 = o0Var2;
        if (!o0Var.isEmpty()) {
            int i11 = o0Var2.f35475f + o0Var.f35475f;
            if (i11 < 3) {
                i10 = i11 + 1;
            } else if (i11 < 1073741824) {
                i10 = (int) ((i11 / 0.75f) + 1.0f);
            } else {
                i10 = a.e.API_PRIORITY_OTHER;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
            linkedHashMap.putAll(o0Var2);
            for (Map.Entry entry : o0Var.h()) {
                linkedHashMap.put(((Class) entry.getKey()).getName(), entry.getValue());
            }
            o0Var3 = Collections.unmodifiableMap(linkedHashMap);
        }
        this.f11908a = o0Var3;
    }

    @Override // dagger.android.a
    public final void f(T t7) {
        boolean z10;
        String format;
        String name = t7.getClass().getName();
        Map<String, wr.a<a.InterfaceC0159a<?>>> map = this.f11908a;
        wr.a<a.InterfaceC0159a<?>> aVar = map.get(name);
        if (aVar == null) {
            z10 = false;
        } else {
            a.InterfaceC0159a<?> interfaceC0159a = aVar.get();
            try {
                a<?> a10 = interfaceC0159a.a(t7);
                g.g("%s.create(I) should not return null.", a10, interfaceC0159a.getClass());
                a10.f(t7);
                z10 = true;
            } catch (ClassCastException e10) {
                throw new InvalidInjectorBindingException(String.format("%s does not implement AndroidInjector.Factory<%s>", interfaceC0159a.getClass().getCanonicalName(), t7.getClass().getCanonicalName()), e10);
            }
        }
        if (!z10) {
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls = t7.getClass(); cls != null; cls = cls.getSuperclass()) {
                if (map.containsKey(cls.getCanonicalName())) {
                    arrayList.add(cls.getCanonicalName());
                }
            }
            if (arrayList.isEmpty()) {
                format = String.format("No injector factory bound for Class<%s>", t7.getClass().getCanonicalName());
            } else {
                format = String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", t7.getClass().getCanonicalName(), arrayList);
            }
            throw new IllegalArgumentException(format);
        }
    }
}
