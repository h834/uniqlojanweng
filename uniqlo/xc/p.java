package xc;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ViewUtils.java */
/* loaded from: classes2.dex */
public final class p {

    /* compiled from: ViewUtils.java */
    /* loaded from: classes2.dex */
    public interface a {
    }

    /* compiled from: ViewUtils.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f35327a;

        /* renamed from: b, reason: collision with root package name */
        public final int f35328b;

        /* renamed from: c, reason: collision with root package name */
        public final int f35329c;

        public b(int i10, int i11, int i12, int i13) {
            this.f35327a = i10;
            this.f35328b = i12;
            this.f35329c = i13;
        }
    }

    public static float a(@NonNull Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static boolean b(View view) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.e.d(view) == 1) {
            return true;
        }
        return false;
    }

    public static PorterDuff.Mode c(int i10, PorterDuff.Mode mode) {
        if (i10 != 3) {
            if (i10 != 5) {
                if (i10 != 9) {
                    switch (i10) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }
}
