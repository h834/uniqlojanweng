package lh;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import nh.a;

/* compiled from: ConstructorConstructor.java */
/* loaded from: classes2.dex */
public final class i implements m<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Constructor f22463a;

    public i(Constructor constructor) {
        this.f22463a = constructor;
    }

    @Override // lh.m
    public final Object w() {
        Constructor constructor = this.f22463a;
        try {
            return constructor.newInstance(new Object[0]);
        } catch (IllegalAccessException e10) {
            a.AbstractC0329a abstractC0329a = nh.a.f24430a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + nh.a.b(constructor) + "' with no args", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Failed to invoke constructor '" + nh.a.b(constructor) + "' with no args", e12.getCause());
        }
    }
}
