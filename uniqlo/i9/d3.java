package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentViewProgressbarBindingImpl.java */
/* loaded from: classes.dex */
public final class d3 extends c3 {
    public static final SparseIntArray F;

    @NonNull
    public final ProgressBar D;
    public long E;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.guideline, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(@NonNull View view, h1.f fVar) {
        super(fVar, view);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, F);
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        ProgressBar progressBar = (ProgressBar) b02[1];
        this.D = progressBar;
        progressBar.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        boolean z10 = this.C;
        if ((j10 & 3) != 0) {
            l9.c.a(this.D, z10, 300, Integer.valueOf(HttpStatus.HTTP_OK));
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

    @Override // i9.c3
    public final void n0(boolean z10) {
        this.C = z10;
        synchronized (this) {
            this.E |= 1;
        }
        o(150);
        f0();
    }
}
