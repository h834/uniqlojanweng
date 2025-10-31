package r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import r.b0;

/* compiled from: FingerprintDialogFragment.java */
/* loaded from: classes.dex */
public final class c0 implements androidx.lifecycle.y<Integer> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f28896a;

    public c0(b0 b0Var) {
        this.f28896a = b0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0038, code lost:
    
        if (r1 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003e, code lost:
    
        if (r1 == 3) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004c  */
    @Override // androidx.lifecycle.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Integer num) {
        int i10;
        int i11;
        Drawable drawable;
        boolean z10;
        Integer num2 = num;
        b0 b0Var = this.f28896a;
        Handler handler = b0Var.f28889v0;
        b0.a aVar = b0Var.f28890w0;
        handler.removeCallbacks(aVar);
        int intValue = num2.intValue();
        boolean z11 = false;
        if (b0Var.A0 != null) {
            int i12 = b0Var.f28891x0.G;
            Context u = b0Var.u();
            if (u == null) {
                Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            } else {
                if (i12 != 0 || intValue != 1) {
                    if (i12 == 1 && intValue == 2) {
                        i11 = R.drawable.fingerprint_dialog_error;
                        drawable = j0.a.getDrawable(u, i11);
                        if (drawable != null) {
                            b0Var.A0.setImageDrawable(drawable);
                            if ((i12 != 0 || intValue != 1) && ((i12 == 1 && intValue == 2) || (i12 == 2 && intValue == 1))) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                b0.c.a(drawable);
                            }
                            b0Var.f28891x0.G = intValue;
                        }
                    } else {
                        if (i12 == 2) {
                        }
                        if (i12 == 1) {
                        }
                    }
                }
                i11 = R.drawable.fingerprint_dialog_fp_icon;
                drawable = j0.a.getDrawable(u, i11);
                if (drawable != null) {
                }
            }
            drawable = null;
            if (drawable != null) {
            }
        }
        int intValue2 = num2.intValue();
        TextView textView = b0Var.B0;
        if (textView != null) {
            if (intValue2 == 2) {
                z11 = true;
            }
            if (z11) {
                i10 = b0Var.f28892y0;
            } else {
                i10 = b0Var.f28893z0;
            }
            textView.setTextColor(i10);
        }
        b0Var.f28889v0.postDelayed(aVar, 2000L);
    }
}
