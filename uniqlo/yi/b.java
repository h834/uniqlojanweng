package yi;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import v0.e0;
import v0.g;
import v0.p0;

/* compiled from: Utils.java */
/* loaded from: classes2.dex */
public final class b {
    public static int a(View view, boolean z10) {
        if (view == null) {
            return 0;
        }
        if (f(view)) {
            if (z10) {
                int left = view.getLeft();
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                return e0.e.e(view) + left;
            }
            return view.getLeft();
        }
        if (z10) {
            int right = view.getRight();
            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
            return right - e0.e.e(view);
        }
        return view.getRight();
    }

    public static int b(View view) {
        if (view == null) {
            return 0;
        }
        return g.b((ViewGroup.MarginLayoutParams) view.getLayoutParams());
    }

    public static int c(View view) {
        if (view == null) {
            return 0;
        }
        return g.c((ViewGroup.MarginLayoutParams) view.getLayoutParams());
    }

    public static int d(View view, boolean z10) {
        if (view == null) {
            return 0;
        }
        if (f(view)) {
            if (z10) {
                int right = view.getRight();
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                return right - e0.e.f(view);
            }
            return view.getRight();
        }
        if (z10) {
            int left = view.getLeft();
            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
            return e0.e.f(view) + left;
        }
        return view.getLeft();
    }

    public static int e(View view) {
        if (view == null) {
            return 0;
        }
        return view.getWidth();
    }

    public static boolean f(View view) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.e.d(view) == 1) {
            return true;
        }
        return false;
    }
}
