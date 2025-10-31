package l0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.WeakHashMap;
import l0.d;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ResourcesCompat.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f22010a = new ThreadLocal<>();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<d, SparseArray<c>> f22011b = new WeakHashMap<>(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f22012c = new Object();

    /* compiled from: ResourcesCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        public static Drawable a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        public static Drawable b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* loaded from: classes.dex */
    public static class b {
        public static int a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        @NonNull
        public static ColorStateList b(@NonNull Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final ColorStateList f22013a;

        /* renamed from: b, reason: collision with root package name */
        public final Configuration f22014b;

        /* renamed from: c, reason: collision with root package name */
        public final int f22015c;

        public c(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration, Resources.Theme theme) {
            int hashCode;
            this.f22013a = colorStateList;
            this.f22014b = configuration;
            if (theme == null) {
                hashCode = 0;
            } else {
                hashCode = theme.hashCode();
            }
            this.f22015c = hashCode;
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final Resources f22016a;

        /* renamed from: b, reason: collision with root package name */
        public final Resources.Theme f22017b;

        public d(@NonNull Resources resources, Resources.Theme theme) {
            this.f22016a = resources;
            this.f22017b = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f22016a.equals(dVar.f22016a) && u0.b.a(this.f22017b, dVar.f22017b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return u0.b.b(this.f22016a, this.f22017b);
        }
    }

    /* compiled from: ResourcesCompat.java */
    /* loaded from: classes.dex */
    public static abstract class e {
        public final void a(int i10) {
            new Handler(Looper.getMainLooper()).post(new h(this, i10, 0));
        }

        public final void b(@NonNull Typeface typeface) {
            new Handler(Looper.getMainLooper()).post(new g(0, this, typeface));
        }

        public abstract void c(int i10);

        public abstract void d(@NonNull Typeface typeface);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bb A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(@NonNull Context context, int i10, @NonNull TypedValue typedValue, int i11, e eVar, boolean z10, boolean z11) {
        Typeface typeface;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            if (!charSequence2.startsWith("res/")) {
                if (eVar != null) {
                    eVar.a(-3);
                }
            } else {
                int i12 = typedValue.assetCookie;
                w.f<String, Typeface> fVar = m0.e.f23022b;
                typeface = fVar.get(m0.e.b(resources, i10, charSequence2, i12, i11));
                if (typeface != null) {
                    if (eVar != null) {
                        eVar.b(typeface);
                    }
                } else if (!z11) {
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            d.b a10 = l0.d.a(resources.getXml(i10), resources);
                            if (a10 == null) {
                                Log.e("ResourcesCompat", "Failed to find font-family tag");
                                if (eVar != null) {
                                    eVar.a(-3);
                                }
                            } else {
                                typeface = m0.e.a(context, a10, resources, i10, charSequence2, typedValue.assetCookie, i11, eVar, z10);
                            }
                        } else {
                            int i13 = typedValue.assetCookie;
                            typeface = m0.e.f23021a.c(context, resources, i10, charSequence2, i11);
                            if (typeface != null) {
                                fVar.put(m0.e.b(resources, i10, charSequence2, i13, i11), typeface);
                            }
                            if (eVar != null) {
                                if (typeface != null) {
                                    eVar.b(typeface);
                                } else {
                                    eVar.a(-3);
                                }
                            }
                        }
                    } catch (IOException e10) {
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), e10);
                        if (eVar != null) {
                            eVar.a(-3);
                        }
                        typeface = null;
                        if (typeface != null) {
                        }
                        return typeface;
                    } catch (XmlPullParserException e11) {
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), e11);
                        if (eVar != null) {
                        }
                        typeface = null;
                        if (typeface != null) {
                        }
                        return typeface;
                    }
                }
                if (typeface != null && eVar == null && !z11) {
                    throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
                }
                return typeface;
            }
            typeface = null;
            if (typeface != null) {
            }
            return typeface;
        }
        throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
    }
}
