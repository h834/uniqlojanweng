package i9;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentViewMembershipCardBindingImpl.java */
/* loaded from: classes.dex */
public final class z2 extends y2 implements b.a {
    public static final SparseIntArray F;
    public final m9.b D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.brightness, 1);
        sparseIntArray.put(R.id.icon_kana, 2);
        sparseIntArray.put(R.id.icon_en, 3);
        sparseIntArray.put(R.id.barcode, 4);
        sparseIntArray.put(R.id.barcode_number, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z2(@NonNull View view, h1.f fVar) {
        super(view, r3, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, F);
        CardView cardView = (CardView) b02[0];
        this.E = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.D = new m9.b(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.D);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
    }
}
