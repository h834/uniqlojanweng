package ij;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.uniqlo.sg.catalogue.R;
import mj.c;
import rj.d;

/* compiled from: ViewIqChatButtonBindingImpl.java */
/* loaded from: classes2.dex */
public final class kv extends jv implements c.a {
    public final mj.c E;
    public long F;

    public kv(@NonNull View view, h1.f fVar) {
        super(fVar, view, (FloatingActionButton) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.F = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.o<Boolean> oVar;
        Boolean bool;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        rj.d dVar = this.D;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (dVar != null) {
                oVar = dVar.f29723q;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                bool = oVar.f15070b;
            } else {
                bool = null;
            }
            z10 = h1.v.i0(bool);
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.E);
        }
        if (j11 != 0) {
            lj.b.w(this.C, z10, null, null);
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
            this.F = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rj.d dVar = this.D;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            dVar.getClass();
            if (!aj.t.U()) {
                dVar.f29725s.c(d.a.b.f29730a);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.F |= 1;
        }
        return true;
    }

    @Override // ij.jv
    public final void n0(rj.d dVar) {
        this.D = dVar;
        synchronized (this) {
            this.F |= 2;
        }
        o(207);
        f0();
    }
}
