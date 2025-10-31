package y4;

import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ViewUtilsApi19.java */
/* loaded from: classes.dex */
public class g0 extends q {

    /* renamed from: r, reason: collision with root package name */
    public static boolean f36570r = true;

    public float c(@NonNull View view) {
        float transitionAlpha;
        if (f36570r) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                f36570r = false;
            }
        }
        return view.getAlpha();
    }

    public void d(@NonNull View view, float f10) {
        if (f36570r) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f36570r = false;
            }
        }
        view.setAlpha(f10);
    }
}
