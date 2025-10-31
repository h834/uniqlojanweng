package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: DialogStoreCheckinCompleteBindingImpl.java */
/* loaded from: classes2.dex */
public final class qk extends pk {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.close_button, 1);
        sparseIntArray.put(R.id.store_icon, 2);
        sparseIntArray.put(R.id.title, 3);
        sparseIntArray.put(R.id.ok_button, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qk(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, r3);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, G);
        ImageView imageView = (ImageView) b02[1];
        Button button = (Button) b02[4];
        this.F = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.F = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
