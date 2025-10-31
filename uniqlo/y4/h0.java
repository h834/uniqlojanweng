package y4;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ViewUtilsApi21.java */
/* loaded from: classes.dex */
public class h0 extends g0 {

    /* renamed from: s, reason: collision with root package name */
    public static boolean f36573s = true;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f36574t = true;
    public static boolean u = true;

    public void e(@NonNull View view, Matrix matrix) {
        if (f36573s) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                f36573s = false;
            }
        }
    }

    public void f(@NonNull View view, @NonNull Matrix matrix) {
        if (f36574t) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f36574t = false;
            }
        }
    }

    public void g(@NonNull View view, @NonNull Matrix matrix) {
        if (u) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                u = false;
            }
        }
    }
}
