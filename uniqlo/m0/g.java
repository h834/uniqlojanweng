package m0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import l0.d;
import s0.m;

/* compiled from: TypefaceCompatApi26Impl.java */
/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: f, reason: collision with root package name */
    public final Class<?> f23028f;

    /* renamed from: g, reason: collision with root package name */
    public final Constructor<?> f23029g;
    public final Method h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f23030i;

    /* renamed from: j, reason: collision with root package name */
    public final Method f23031j;

    /* renamed from: k, reason: collision with root package name */
    public final Method f23032k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f23033l;

    public g() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = l(cls);
            method3 = m(cls);
            method4 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            method5 = n(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e10.getClass().getName()), e10);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f23028f = cls;
        this.f23029g = constructor;
        this.h = method2;
        this.f23030i = method3;
        this.f23031j = method4;
        this.f23032k = method;
        this.f23033l = method5;
    }

    public static Method l(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public static Method m(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    @Override // m0.f, m0.k
    public final Typeface a(Context context, d.c cVar, Resources resources, int i10) {
        Object obj;
        if (!k()) {
            return super.a(context, cVar, resources, i10);
        }
        try {
            obj = this.f23029g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        for (d.C0286d c0286d : cVar.f21997a) {
            if (!h(context, obj, c0286d.f21998a, c0286d.f22002e, c0286d.f21999b, c0286d.f22000c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0286d.f22001d))) {
                try {
                    this.f23032k.invoke(obj, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
                return null;
            }
        }
        if (!j(obj)) {
            return null;
        }
        return i(obj);
    }

    @Override // m0.k
    public final Typeface b(Context context, @NonNull m[] mVarArr, int i10) {
        Object obj;
        Typeface i11;
        boolean z10;
        if (mVarArr.length < 1) {
            return null;
        }
        if (!k()) {
            m e10 = e(i10, mVarArr);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(e10.f30261a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(e10.f30263c).setItalic(e10.f30264d).build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        } else {
            HashMap hashMap = new HashMap();
            for (m mVar : mVarArr) {
                if (mVar.f30265e == 0) {
                    Uri uri = mVar.f30261a;
                    if (!hashMap.containsKey(uri)) {
                        hashMap.put(uri, l.e(context, uri));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            try {
                obj = this.f23029g.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused2) {
                obj = null;
            }
            if (obj == null) {
                return null;
            }
            int length = mVarArr.length;
            int i12 = 0;
            boolean z11 = false;
            while (true) {
                Method method = this.f23032k;
                if (i12 < length) {
                    m mVar2 = mVarArr[i12];
                    ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(mVar2.f30261a);
                    if (byteBuffer != null) {
                        try {
                            z10 = ((Boolean) this.f23030i.invoke(obj, byteBuffer, Integer.valueOf(mVar2.f30262b), null, Integer.valueOf(mVar2.f30263c), Integer.valueOf(mVar2.f30264d ? 1 : 0))).booleanValue();
                        } catch (IllegalAccessException | InvocationTargetException unused3) {
                            z10 = false;
                        }
                        if (!z10) {
                            try {
                                method.invoke(obj, new Object[0]);
                                return null;
                            } catch (IllegalAccessException | InvocationTargetException unused4) {
                                return null;
                            }
                        }
                        z11 = true;
                    }
                    i12++;
                    z11 = z11;
                } else {
                    if (!z11) {
                        try {
                            method.invoke(obj, new Object[0]);
                            return null;
                        } catch (IllegalAccessException | InvocationTargetException unused5) {
                            return null;
                        }
                    }
                    if (!j(obj) || (i11 = i(obj)) == null) {
                        return null;
                    }
                    return Typeface.create(i11, i10);
                }
            }
        }
    }

    @Override // m0.k
    public final Typeface c(Context context, Resources resources, int i10, String str, int i11) {
        Object obj;
        if (!k()) {
            return super.c(context, resources, i10, str, i11);
        }
        try {
            obj = this.f23029g.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        if (!h(context, obj, str, 0, -1, -1, null)) {
            try {
                this.f23032k.invoke(obj, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
            return null;
        }
        if (!j(obj)) {
            return null;
        }
        return i(obj);
    }

    public final boolean h(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.h.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface i(Object obj) {
        throw null;
    }

    public final boolean j(Object obj) {
        try {
            return ((Boolean) this.f23031j.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean k() {
        Method method = this.h;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            return true;
        }
        return false;
    }

    public Method n(Class<?> cls) {
        throw null;
    }
}
