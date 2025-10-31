package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;
import uj.f;

/* compiled from: CellNotificationSettingMenuItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class s8 extends r8 implements c.a {
    public final mj.c K;
    public long L;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s8(@NonNull View view, h1.f fVar) {
        super(fVar, view, (View) r0[4], (SwitchCompat) r0[3], (ConstraintLayout) r0[0], (TextView) r0[1], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, null);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009b  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        h1.m<Integer, Boolean> mVar;
        h1.n nVar;
        long j11;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        uj.f fVar = this.I;
        Boolean bool = this.J;
        uj.i iVar = this.H;
        boolean z11 = false;
        if ((j10 & 54) != 0) {
            if (fVar != null) {
                i11 = fVar.getDeliverySegmentId();
            } else {
                i11 = 0;
            }
            if ((j10 & 36) != 0 && fVar != null) {
                i12 = fVar.getTitle();
                i10 = fVar.getSubTitle();
            } else {
                i10 = 0;
                i12 = 0;
            }
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        long j12 = j10 & 40;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
            if (!i02) {
                i13 = 4;
                if ((j10 & 55) == 0) {
                    Boolean bool2 = null;
                    if ((j10 & 49) != 0) {
                        if (iVar != null) {
                            nVar = iVar.f32649r;
                        } else {
                            nVar = null;
                        }
                        k0(0, nVar);
                        if (nVar != null) {
                            z10 = nVar.f15069b;
                            if ((j10 & 54) != 0) {
                                if (iVar != null) {
                                    mVar = iVar.u;
                                } else {
                                    mVar = null;
                                }
                                m0(1, mVar, h1.v.f15078z);
                                if (mVar != null) {
                                    bool2 = mVar.getOrDefault(Integer.valueOf(i11), null);
                                }
                                z11 = h1.v.i0(bool2);
                            }
                        }
                    }
                    z10 = false;
                    if ((j10 & 54) != 0) {
                    }
                } else {
                    z10 = false;
                }
                if ((j10 & 40) != 0) {
                    this.C.setVisibility(i13);
                }
                if ((54 & j10) != 0) {
                    i1.e.a(this.D, z11);
                }
                if ((j10 & 49) != 0) {
                    this.D.setEnabled(z10);
                    this.E.setEnabled(z10);
                    this.F.setEnabled(z10);
                    this.G.setEnabled(z10);
                }
                if ((32 & j10) != 0) {
                    this.E.setOnClickListener(this.K);
                }
                if ((j10 & 36) == 0) {
                    this.F.setText(i12);
                    this.G.setText(i10);
                    return;
                }
                return;
            }
        }
        i13 = 0;
        if ((j10 & 55) == 0) {
        }
        if ((j10 & 40) != 0) {
        }
        if ((54 & j10) != 0) {
        }
        if ((j10 & 49) != 0) {
        }
        if ((32 & j10) != 0) {
        }
        if ((j10 & 36) == 0) {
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
            this.L = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        vj.a aVar;
        boolean z13;
        uj.f fVar = this.I;
        uj.i iVar = this.H;
        if (iVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (fVar != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                int deliverySegmentId = fVar.getDeliverySegmentId();
                h1.m<Integer, Boolean> mVar = iVar.u;
                if (mVar != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    boolean booleanValue = mVar.getOrDefault(Integer.valueOf(deliverySegmentId), null).booleanValue();
                    vt.a.f33658a.a(ag.x.f("onMenuClick : ", deliverySegmentId), new Object[0]);
                    iVar.f32650s.c(Integer.valueOf(uj.i.x(deliverySegmentId)));
                    Integer valueOf = Integer.valueOf(deliverySegmentId);
                    Boolean valueOf2 = Boolean.valueOf(true ^ booleanValue);
                    h1.m<Integer, Boolean> mVar2 = iVar.u;
                    mVar2.put(valueOf, valueOf2);
                    as.b bVar = new as.b();
                    for (uj.f fVar2 : uj.f.values()) {
                        vt.a.f33658a.a("getDeliverySegment : " + fVar2.getTitle() + " , " + mVar2.getOrDefault(Integer.valueOf(fVar2.getDeliverySegmentId()), null), new Object[0]);
                        if (mVar2.containsKey(Integer.valueOf(fVar2.getDeliverySegmentId()))) {
                            int deliverySegmentId2 = fVar2.getDeliverySegmentId();
                            Boolean orDefault = mVar2.getOrDefault(Integer.valueOf(fVar2.getDeliverySegmentId()), null);
                            if (orDefault != null) {
                                z13 = orDefault.booleanValue();
                            } else {
                                z13 = true;
                            }
                            aVar = new vj.a(deliverySegmentId2, z13);
                        } else {
                            aVar = new vj.a(fVar2.getDeliverySegmentId(), true);
                        }
                        bVar.add(aVar);
                        uj.f.Companion.getClass();
                        iVar.f32647p.v(f.a.a(aVar.f33496a), aVar.f33497b);
                    }
                    iVar.f32648q.u2(deliverySegmentId, zr.o.a(bVar));
                }
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.r8
    public final void n0(uj.f fVar) {
        this.I = fVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.r8
    public final void o0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.L |= 8;
        }
        o(167);
        f0();
    }

    @Override // ij.r8
    public final void p0(uj.i iVar) {
        this.H = iVar;
        synchronized (this) {
            this.L |= 16;
        }
        o(207);
        f0();
    }
}
