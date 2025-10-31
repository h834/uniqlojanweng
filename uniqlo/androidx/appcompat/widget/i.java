package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.p0;
import com.uniqlo.sg.catalogue.R;

/* compiled from: AppCompatDrawableManager.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f2582b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static i f2583c;

    /* renamed from: a, reason: collision with root package name */
    public p0 f2584a;

    /* compiled from: AppCompatDrawableManager.java */
    /* loaded from: classes.dex */
    public class a implements p0.b {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f2585a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b, reason: collision with root package name */
        public final int[] f2586b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c, reason: collision with root package name */
        public final int[] f2587c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};

        /* renamed from: d, reason: collision with root package name */
        public final int[] f2588d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e, reason: collision with root package name */
        public final int[] f2589e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

        /* renamed from: f, reason: collision with root package name */
        public final int[] f2590f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        public static boolean a(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        public static ColorStateList b(@NonNull Context context, int i10) {
            int c10 = u0.c(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{u0.f2704b, u0.f2706d, u0.f2705c, u0.f2708f}, new int[]{u0.b(context, R.attr.colorButtonNormal), m0.a.b(c10, i10), m0.a.b(c10, i10), i10});
        }

        public static LayerDrawable c(@NonNull p0 p0Var, @NonNull Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable f10 = p0Var.f(context, R.drawable.abc_star_black_48dp);
            Drawable f11 = p0Var.f(context, R.drawable.abc_star_half_black_48dp);
            if ((f10 instanceof BitmapDrawable) && f10.getIntrinsicWidth() == dimensionPixelSize && f10.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) f10;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                f10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                f10.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((f11 instanceof BitmapDrawable) && f11.getIntrinsicWidth() == dimensionPixelSize && f11.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) f11;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                f11.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                f11.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        public static void e(Drawable drawable, int i10, PorterDuff.Mode mode) {
            int[] iArr = g0.f2566a;
            Drawable mutate = drawable.mutate();
            if (mode == null) {
                mode = i.f2582b;
            }
            mutate.setColorFilter(i.c(i10, mode));
        }

        public final ColorStateList d(@NonNull Context context, int i10) {
            if (i10 == R.drawable.abc_edit_text_material) {
                return j0.a.getColorStateList(context, R.color.abc_tint_edittext);
            }
            if (i10 == R.drawable.abc_switch_track_mtrl_alpha) {
                return j0.a.getColorStateList(context, R.color.abc_tint_switch_track);
            }
            if (i10 == R.drawable.abc_switch_thumb_material) {
                int[][] iArr = new int[3];
                int[] iArr2 = new int[3];
                ColorStateList d5 = u0.d(context, R.attr.colorSwitchThumbNormal);
                if (d5 != null && d5.isStateful()) {
                    int[] iArr3 = u0.f2704b;
                    iArr[0] = iArr3;
                    iArr2[0] = d5.getColorForState(iArr3, 0);
                    iArr[1] = u0.f2707e;
                    iArr2[1] = u0.c(context, R.attr.colorControlActivated);
                    iArr[2] = u0.f2708f;
                    iArr2[2] = d5.getDefaultColor();
                } else {
                    iArr[0] = u0.f2704b;
                    iArr2[0] = u0.b(context, R.attr.colorSwitchThumbNormal);
                    iArr[1] = u0.f2707e;
                    iArr2[1] = u0.c(context, R.attr.colorControlActivated);
                    iArr[2] = u0.f2708f;
                    iArr2[2] = u0.c(context, R.attr.colorSwitchThumbNormal);
                }
                return new ColorStateList(iArr, iArr2);
            }
            if (i10 == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, u0.c(context, R.attr.colorButtonNormal));
            }
            if (i10 == R.drawable.abc_btn_borderless_material) {
                return b(context, 0);
            }
            if (i10 == R.drawable.abc_btn_colored_material) {
                return b(context, u0.c(context, R.attr.colorAccent));
            }
            if (i10 != R.drawable.abc_spinner_mtrl_am_alpha && i10 != R.drawable.abc_spinner_textfield_background_material) {
                if (a(this.f2586b, i10)) {
                    return u0.d(context, R.attr.colorControlNormal);
                }
                if (a(this.f2589e, i10)) {
                    return j0.a.getColorStateList(context, R.color.abc_tint_default);
                }
                if (a(this.f2590f, i10)) {
                    return j0.a.getColorStateList(context, R.color.abc_tint_btn_checkable);
                }
                if (i10 == R.drawable.abc_seekbar_thumb_material) {
                    return j0.a.getColorStateList(context, R.color.abc_tint_seek_thumb);
                }
                return null;
            }
            return j0.a.getColorStateList(context, R.color.abc_tint_spinner);
        }
    }

    public static synchronized i a() {
        i iVar;
        synchronized (i.class) {
            if (f2583c == null) {
                d();
            }
            iVar = f2583c;
        }
        return iVar;
    }

    public static synchronized PorterDuffColorFilter c(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter g4;
        synchronized (i.class) {
            g4 = p0.g(i10, mode);
        }
        return g4;
    }

    public static synchronized void d() {
        synchronized (i.class) {
            if (f2583c == null) {
                i iVar = new i();
                f2583c = iVar;
                iVar.f2584a = p0.c();
                p0 p0Var = f2583c.f2584a;
                a aVar = new a();
                synchronized (p0Var) {
                    p0Var.f2673e = aVar;
                }
            }
        }
    }

    public static void e(Drawable drawable, x0 x0Var, int[] iArr) {
        boolean z10;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = p0.f2667f;
        int[] state = drawable.getState();
        int[] iArr2 = g0.f2566a;
        if (drawable.mutate() == drawable) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z11 = x0Var.f2753d;
        if (!z11 && !x0Var.f2752c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z11) {
            colorStateList = x0Var.f2750a;
        } else {
            colorStateList = null;
        }
        if (x0Var.f2752c) {
            mode = x0Var.f2751b;
        } else {
            mode = p0.f2667f;
        }
        if (colorStateList != null && mode != null) {
            porterDuffColorFilter = p0.g(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public final synchronized Drawable b(@NonNull Context context, int i10) {
        return this.f2584a.f(context, i10);
    }
}
