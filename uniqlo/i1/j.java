package i1;

import android.view.View;
import android.widget.TextView;

/* compiled from: ViewBindingAdapter.java */
/* loaded from: classes.dex */
public final class j {
    public static int a(float f10) {
        int i10 = (int) (0.5f + f10);
        if (i10 != 0) {
            return i10;
        }
        if (f10 == 0.0f) {
            return 0;
        }
        if (f10 > 0.0f) {
            return 1;
        }
        return -1;
    }

    public static void b(View view, View.OnClickListener onClickListener, boolean z10) {
        view.setOnClickListener(onClickListener);
        view.setClickable(z10);
    }

    public static void c(View view, float f10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), a(f10));
    }

    public static void d(TextView textView, float f10) {
        textView.setPaddingRelative(textView.getPaddingStart(), textView.getPaddingTop(), a(f10), textView.getPaddingBottom());
    }

    public static void e(View view, float f10) {
        view.setPadding(view.getPaddingLeft(), a(f10), view.getPaddingRight(), view.getPaddingBottom());
    }
}
