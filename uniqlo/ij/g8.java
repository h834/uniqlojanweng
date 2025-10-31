package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellNewOnboardingFashionTasteItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class g8 extends f8 implements c.a {
    public static final SparseIntArray M;

    @NonNull
    public final ConstraintLayout I;

    @NonNull
    public final ConstraintLayout J;
    public final mj.c K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.selection_checkBox, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g8(@NonNull View view, h1.f fVar) {
        super(view, r3, r4, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, M);
        ImageView imageView = (ImageView) b02[1];
        TextView textView = (TextView) b02[3];
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[2];
        this.J = constraintLayout2;
        constraintLayout2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        pl.b bVar = this.E;
        long j11 = 10 & j10;
        if (j11 != 0 && bVar != null) {
            z10 = bVar.f27593c;
            i11 = bVar.f27591a;
            i10 = bVar.f27592b;
        } else {
            z10 = false;
            i10 = 0;
            i11 = 0;
        }
        if (j11 != 0) {
            this.C.setImageResource(i10);
            this.D.setText(i11);
            lj.b.w(this.J, z10, null, null);
        }
        if ((j10 & 8) != 0) {
            this.I.setOnClickListener(this.K);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        String gender = this.F;
        pl.b item = this.E;
        ol.e eVar = this.G;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            eVar.getClass();
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(item, "item");
            List<? extends Pair<String, ? extends List<pl.b>>> list = eVar.J;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (Intrinsics.a(pair.f21784a, gender)) {
                    List list2 = (List) pair.f21785b;
                    int indexOf = list2.indexOf(item);
                    if (indexOf >= 0) {
                        boolean z11 = !item.f27593c;
                        item.f27593c = z11;
                        ArrayList arrayList2 = eVar.I;
                        if (z11) {
                            arrayList2.add(item);
                        } else {
                            arrayList2.remove(item);
                        }
                        list2.remove(indexOf);
                        list2.add(indexOf, item);
                        eVar.f26652y.c(an.o1.f1589a);
                        eVar.B.s(!arrayList2.isEmpty());
                    } else {
                        return;
                    }
                }
                arrayList.add(Unit.f21786a);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.f8
    public final void n0(String str) {
        this.F = str;
        synchronized (this) {
            this.L |= 1;
        }
        o(48);
        f0();
    }

    @Override // ij.f8
    public final void o0(pl.b bVar) {
        this.E = bVar;
        synchronized (this) {
            this.L |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.f8
    public final void p0(ol.e eVar) {
        this.G = eVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(207);
        f0();
    }
}
