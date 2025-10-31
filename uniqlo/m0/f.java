package m0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import l0.d;

/* compiled from: TypefaceCompatApi21Impl.java */
/* loaded from: classes.dex */
public class f extends k {

    /* renamed from: a, reason: collision with root package name */
    public static Class<?> f23023a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Constructor<?> f23024b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Method f23025c = null;

    /* renamed from: d, reason: collision with root package name */
    public static Method f23026d = null;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f23027e = false;

    public static boolean f(Object obj, String str, int i10, boolean z10) {
        g();
        try {
            return ((Boolean) f23025c.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void g() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f23027e) {
            return;
        }
        f23027e = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f23024b = constructor;
        f23023a = cls;
        f23025c = method2;
        f23026d = method;
    }

    @Override // m0.k
    public Typeface a(Context context, d.c cVar, Resources resources, int i10) {
        g();
        try {
            Object newInstance = f23024b.newInstance(new Object[0]);
            for (d.C0286d c0286d : cVar.f21997a) {
                File d5 = l.d(context);
                if (d5 == null) {
                    return null;
                }
                try {
                    if (!l.b(d5, resources, c0286d.f22003f)) {
                        return null;
                    }
                    if (!f(newInstance, d5.getPath(), c0286d.f21999b, c0286d.f22000c)) {
                        return null;
                    }
                    d5.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    d5.delete();
                }
            }
            g();
            try {
                Object newInstance2 = Array.newInstance(f23023a, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f23026d.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
