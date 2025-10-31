package ed;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import ed.g;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: MaterialShapeUtils.java */
/* loaded from: classes2.dex */
public final class h {
    @NonNull
    public static d a(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return new j();
            }
            return new e();
        }
        return new j();
    }

    public static void b(@NonNull View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            ((g) background).j(f10);
        }
    }

    public static void c(@NonNull View view) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            d(view, (g) background);
        }
    }

    public static void d(@NonNull View view, @NonNull g gVar) {
        boolean z10;
        uc.a aVar = gVar.f12790a.f12809b;
        if (aVar != null && aVar.f32488a) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            float f10 = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                f10 += e0.i.i((View) parent);
            }
            g.b bVar = gVar.f12790a;
            if (bVar.f12819m != f10) {
                bVar.f12819m = f10;
                gVar.n();
            }
        }
    }
}
