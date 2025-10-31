package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.i;
import com.uniqlo.sg.catalogue.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n0.a;

/* compiled from: ResourceManagerInternal.java */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: g, reason: collision with root package name */
    public static p0 f2668g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, w.i<ColorStateList>> f2669a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap<Context, w.e<WeakReference<Drawable.ConstantState>>> f2670b = new WeakHashMap<>(0);

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f2671c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2672d;

    /* renamed from: e, reason: collision with root package name */
    public b f2673e;

    /* renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f2667f = PorterDuff.Mode.SRC_IN;
    public static final a h = new a();

    /* compiled from: ResourceManagerInternal.java */
    /* loaded from: classes.dex */
    public static class a extends w.f<Integer, PorterDuffColorFilter> {
        public a() {
            super(6);
        }
    }

    /* compiled from: ResourceManagerInternal.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    public static synchronized p0 c() {
        p0 p0Var;
        synchronized (p0.class) {
            if (f2668g == null) {
                f2668g = new p0();
            }
            p0Var = f2668g;
        }
        return p0Var;
    }

    public static synchronized PorterDuffColorFilter g(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (p0.class) {
            a aVar = h;
            aVar.getClass();
            int i11 = (i10 + 31) * 31;
            porterDuffColorFilter = aVar.get(Integer.valueOf(mode.hashCode() + i11));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i10, mode);
                aVar.getClass();
                aVar.put(Integer.valueOf(mode.hashCode() + i11), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public final synchronized void a(@NonNull Context context, long j10, @NonNull Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            w.e<WeakReference<Drawable.ConstantState>> eVar = this.f2670b.get(context);
            if (eVar == null) {
                eVar = new w.e<>();
                this.f2670b.put(context, eVar);
            }
            eVar.g(j10, new WeakReference<>(constantState));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable b(@NonNull Context context, int i10) {
        LayerDrawable layerDrawable;
        if (this.f2671c == null) {
            this.f2671c = new TypedValue();
        }
        TypedValue typedValue = this.f2671c;
        context.getResources().getValue(i10, typedValue, true);
        long j10 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable d5 = d(j10, context);
        if (d5 != null) {
            return d5;
        }
        if (this.f2673e != null) {
            if (i10 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i10 == R.drawable.abc_ratingbar_material) {
                layerDrawable = i.a.c(this, context, R.dimen.abc_star_big);
            } else if (i10 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = i.a.c(this, context, R.dimen.abc_star_medium);
            } else if (i10 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = i.a.c(this, context, R.dimen.abc_star_small);
            }
            if (layerDrawable != null) {
                layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
                a(context, j10, layerDrawable);
            }
            return layerDrawable;
        }
        layerDrawable = null;
        if (layerDrawable != null) {
        }
        return layerDrawable;
    }

    public final synchronized Drawable d(long j10, @NonNull Context context) {
        w.e<WeakReference<Drawable.ConstantState>> eVar = this.f2670b.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) eVar.e(j10, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            eVar.i(j10);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        n0.a.b.i(r13, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x002b, code lost:
    
        if (r0 == false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Drawable e(int i10, @NonNull Context context, boolean z10) {
        boolean z11;
        Drawable b9;
        try {
            boolean z12 = false;
            if (!this.f2672d) {
                this.f2672d = true;
                Drawable f10 = f(context, R.drawable.abc_vector_test);
                if (f10 != null) {
                    if (!(f10 instanceof z4.g) && !"android.graphics.drawable.VectorDrawable".equals(f10.getClass().getName())) {
                        z11 = false;
                    }
                    z11 = true;
                }
                this.f2672d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
            b9 = b(context, i10);
            if (b9 == null) {
                b9 = j0.a.getDrawable(context, i10);
            }
            if (b9 != null) {
                ColorStateList h10 = h(context, i10);
                PorterDuff.Mode mode = null;
                if (h10 != null) {
                    int[] iArr = g0.f2566a;
                    Drawable mutate = b9.mutate();
                    a.b.h(mutate, h10);
                    if (this.f2673e != null && i10 == R.drawable.abc_switch_thumb_material) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    }
                    b9 = mutate;
                } else {
                    if (this.f2673e != null) {
                        if (i10 == R.drawable.abc_seekbar_track_material) {
                            LayerDrawable layerDrawable = (LayerDrawable) b9;
                            Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                            int c10 = u0.c(context, R.attr.colorControlNormal);
                            PorterDuff.Mode mode2 = i.f2582b;
                            i.a.e(findDrawableByLayerId, c10, mode2);
                            i.a.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), u0.c(context, R.attr.colorControlNormal), mode2);
                            i.a.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), u0.c(context, R.attr.colorControlActivated), mode2);
                        } else {
                            if (i10 == R.drawable.abc_ratingbar_material || i10 == R.drawable.abc_ratingbar_indicator_material || i10 == R.drawable.abc_ratingbar_small_material) {
                                LayerDrawable layerDrawable2 = (LayerDrawable) b9;
                                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                                int b10 = u0.b(context, R.attr.colorControlNormal);
                                PorterDuff.Mode mode3 = i.f2582b;
                                i.a.e(findDrawableByLayerId2, b10, mode3);
                                i.a.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), u0.c(context, R.attr.colorControlActivated), mode3);
                                i.a.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), u0.c(context, R.attr.colorControlActivated), mode3);
                            }
                            if (z12) {
                            }
                        }
                        z12 = true;
                        if (z12) {
                        }
                    }
                    if (!i(context, i10, b9) && z10) {
                        b9 = null;
                    }
                }
            }
            if (b9 != null) {
                g0.a(b9);
            }
        } finally {
        }
        return b9;
    }

    public final synchronized Drawable f(@NonNull Context context, int i10) {
        return e(i10, context, false);
    }

    public final synchronized ColorStateList h(@NonNull Context context, int i10) {
        ColorStateList colorStateList;
        w.i<ColorStateList> iVar;
        try {
            WeakHashMap<Context, w.i<ColorStateList>> weakHashMap = this.f2669a;
            ColorStateList colorStateList2 = null;
            if (weakHashMap != null && (iVar = weakHashMap.get(context)) != null) {
                colorStateList = (ColorStateList) iVar.d(i10, null);
            } else {
                colorStateList = null;
            }
            if (colorStateList == null) {
                b bVar = this.f2673e;
                if (bVar != null) {
                    colorStateList2 = ((i.a) bVar).d(context, i10);
                }
                if (colorStateList2 != null) {
                    if (this.f2669a == null) {
                        this.f2669a = new WeakHashMap<>();
                    }
                    w.i<ColorStateList> iVar2 = this.f2669a.get(context);
                    if (iVar2 == null) {
                        iVar2 = new w.i<>();
                        this.f2669a.put(context, iVar2);
                    }
                    iVar2.b(i10, colorStateList2);
                }
                colorStateList = colorStateList2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(@NonNull Context context, int i10, @NonNull Drawable drawable) {
        boolean z10;
        int i11;
        PorterDuff.Mode mode;
        int i12;
        int round;
        int i13;
        boolean z11;
        b bVar = this.f2673e;
        if (bVar == null) {
            return false;
        }
        i.a aVar = (i.a) bVar;
        PorterDuff.Mode mode2 = i.f2582b;
        if (i.a.a(aVar.f2585a, i10)) {
            i13 = R.attr.colorControlNormal;
        } else if (i.a.a(aVar.f2587c, i10)) {
            i13 = R.attr.colorControlActivated;
        } else {
            if (i.a.a(aVar.f2588d, i10)) {
                mode2 = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i10 == R.drawable.abc_list_divider_mtrl_alpha) {
                    mode = mode2;
                    i12 = 16842800;
                    round = Math.round(40.8f);
                    z10 = true;
                    if (z10) {
                        int[] iArr = g0.f2566a;
                        Drawable mutate = drawable.mutate();
                        mutate.setColorFilter(i.c(u0.c(context, i12), mode));
                        if (round != -1) {
                            mutate.setAlpha(round);
                        }
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        return false;
                    }
                    return true;
                }
                if (i10 != R.drawable.abc_dialog_material_background) {
                    z10 = false;
                    i11 = 0;
                    mode = mode2;
                    i12 = i11;
                    round = -1;
                    if (z10) {
                    }
                    if (!z11) {
                    }
                }
            }
            i13 = android.R.attr.colorBackground;
        }
        i11 = i13;
        z10 = true;
        mode = mode2;
        i12 = i11;
        round = -1;
        if (z10) {
        }
        if (!z11) {
        }
    }
}
