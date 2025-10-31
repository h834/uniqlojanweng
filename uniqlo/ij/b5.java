package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomePersonalizedStoreBindingImpl.java */
/* loaded from: classes2.dex */
public final class b5 extends a5 implements c.a {
    public static final SparseIntArray J;

    @NonNull
    public final Button F;
    public final mj.c G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.description, 6);
        sparseIntArray.put(R.id.barrier, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b5(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, J);
        TextView textView = (TextView) b02[2];
        ImageView imageView = (ImageView) b02[3];
        TextView textView2 = (TextView) b02[1];
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        Button button = (Button) b02[4];
        this.F = button;
        button.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        this.H = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        long j11 = j10 & 6;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= 8;
            }
            str = this.F.getResources().getString(R.string.text_search_filter_select_store);
        } else {
            str = null;
        }
        if ((4 & j10) != 0) {
            this.C.setOnClickListener(this.G);
            this.F.setOnClickListener(this.H);
        }
        if ((j10 & 6) != 0) {
            lj.b.w(this.C, false, null, null);
            i1.i.c(this.F, str);
            lj.b.w(this.D, false, null, null);
            i1.i.c(this.E, null);
            lj.b.w(this.E, false, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
