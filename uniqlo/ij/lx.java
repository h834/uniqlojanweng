package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewSearchFilterTaxonomyBindingImpl.java */
/* loaded from: classes2.dex */
public final class lx extends kx {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.spinner_gender, 1);
        sparseIntArray.put(R.id.label_category, 2);
        sparseIntArray.put(R.id.spinner_category_layout, 3);
        sparseIntArray.put(R.id.spinner_category, 4);
        sparseIntArray.put(R.id.spinner_category_drop_down_icon, 5);
        sparseIntArray.put(R.id.spinner_category_hint, 6);
        sparseIntArray.put(R.id.spinner_sub_category_layout, 7);
        sparseIntArray.put(R.id.spinner_subcategory, 8);
        sparseIntArray.put(R.id.spinner_sub_category_drop_down_icon, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lx(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, (RelativeLayout) r14[7], (Spinner) r14[8]);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, L);
        TextView textView = (TextView) b02[2];
        Spinner spinner = (Spinner) b02[4];
        ImageView imageView = (ImageView) b02[5];
        TextView textView2 = (TextView) b02[6];
        RelativeLayout relativeLayout = (RelativeLayout) b02[3];
        Spinner spinner2 = (Spinner) b02[1];
        this.K = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.K = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
