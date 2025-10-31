package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: DialogStoreCheckinBindingImpl.java */
/* loaded from: classes2.dex */
public final class ok extends nk implements c.a {
    public static final SparseIntArray N;
    public final mj.c K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.store_icon, 5);
        sparseIntArray.put(R.id.checkin_description, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ok(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (TextView) r0[3], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, N);
        Button button = (Button) b02[4];
        ImageView imageView = (ImageView) b02[1];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 2);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        String str = this.I;
        long j11 = 12 & j10;
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.K);
            this.D.setOnClickListener(this.L);
            TextView textView = this.F;
            i1.i.c(textView, String.format(textView.getResources().getString(R.string.format_pco_welcome_storemode), this.F.getResources().getString(R.string.text_app_welcome_in_store_mode)));
        }
        if (j11 != 0) {
            i1.i.c(this.E, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                String storeId = this.H;
                wj.y yVar = this.G;
                String storeName = this.I;
                if (yVar != null) {
                    z10 = true;
                }
                if (z10) {
                    yVar.getClass();
                    Intrinsics.checkNotNullParameter(storeId, "storeId");
                    Intrinsics.checkNotNullParameter(storeName, "storeName");
                    yVar.H.c(new Pair<>(storeId, storeName));
                    hj.j.t(yVar.f34356w, "personal_check_out", "check_in_store", storeId, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    return;
                }
                return;
            }
            return;
        }
        wj.y yVar2 = this.G;
        if (yVar2 != null) {
            z10 = true;
        }
        if (z10) {
            yVar2.I.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.nk
    public final void n0(String str) {
        this.H = str;
        synchronized (this) {
            this.M |= 1;
        }
        o(184);
        f0();
    }

    @Override // ij.nk
    public final void o0(String str) {
        this.I = str;
        synchronized (this) {
            this.M |= 4;
        }
        o(187);
        f0();
    }

    @Override // ij.nk
    public final void p0(wj.y yVar) {
        this.G = yVar;
        synchronized (this) {
            this.M |= 2;
        }
        o(207);
        f0();
    }
}
