package re;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import java.lang.reflect.InvocationTargetException;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements fg.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29628b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f29627a = i10;
        this.f29628b = obj;
    }

    @Override // fg.b
    public final Object get() {
        int i10 = this.f29627a;
        Object obj = this.f29628b;
        switch (i10) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                    throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
                    return null;
                } catch (IllegalAccessException e10) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e10);
                } catch (InstantiationException e11) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s.", str), e11);
                } catch (NoSuchMethodException e12) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e12);
                } catch (InvocationTargetException e13) {
                    throw new InvalidRegistrarException(String.format("Could not instantiate %s", str), e13);
                }
            default:
                Object obj2 = com.google.firebase.installations.a.f9908m;
                return new ig.b((fe.f) obj);
        }
    }
}
