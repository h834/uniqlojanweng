package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibViewProgressbarBindingImpl.java */
/* loaded from: classes.dex */
public final class f3 extends e3 {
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
    public f3(@NonNull View view, h1.f fVar) {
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
        boolean z10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        Boolean bool = this.C;
        long j11 = j10 & 3;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if (j11 != 0) {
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

    @Override // i9.e3
    public final void n0(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.E |= 1;
        }
        o(150);
        f0();
    }
}
