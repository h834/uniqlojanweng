package y4;

import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: ViewUtilsApi23.java */
/* loaded from: classes.dex */
public class j0 extends i0 {

    /* renamed from: w, reason: collision with root package name */
    public static boolean f36577w = true;

    @Override // y4.q
    public void b(@NonNull View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.b(view, i10);
        } else if (f36577w) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f36577w = false;
            }
        }
    }
}
