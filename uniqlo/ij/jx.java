package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewSearchFilterStoreBindingImpl.java */
/* loaded from: classes2.dex */
public final class jx extends ix {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.text_current_store, 1);
        sparseIntArray.put(R.id.select_store, 2);
        sparseIntArray.put(R.id.text_search_filter_stock_search, 3);
        sparseIntArray.put(R.id.radio_button_both, 4);
        sparseIntArray.put(R.id.radio_button_online_only, 5);
        sparseIntArray.put(R.id.radio_button_store_only, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jx(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, I);
        RadioButton radioButton = (RadioButton) b02[4];
        RadioButton radioButton2 = (RadioButton) b02[5];
        RadioButton radioButton3 = (RadioButton) b02[6];
        TextView textView = (TextView) b02[2];
        TextView textView2 = (TextView) b02[1];
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.H = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
