package y4;

import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ViewUtilsApi22.java */
/* loaded from: classes.dex */
public class i0 extends h0 {

    /* renamed from: v, reason: collision with root package name */
    public static boolean f36576v = true;

    public void h(@NonNull View view, int i10, int i11, int i12, int i13) {
        if (f36576v) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f36576v = false;
            }
        }
    }
}
