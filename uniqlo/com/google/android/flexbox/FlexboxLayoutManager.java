package com.google.android.flexbox;

import a0.f;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.u;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.w;
import com.google.android.flexbox.a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FlexboxLayoutManager extends RecyclerView.n implements qa.a, RecyclerView.z.b {
    public static final Rect W = new Rect();
    public int A;
    public boolean C;
    public boolean D;
    public RecyclerView.u G;
    public RecyclerView.a0 H;
    public c I;
    public w K;
    public w L;
    public d M;
    public final Context S;
    public View T;

    /* renamed from: x, reason: collision with root package name */
    public int f8356x;

    /* renamed from: y, reason: collision with root package name */
    public int f8357y;

    /* renamed from: z, reason: collision with root package name */
    public int f8358z;
    public final int B = -1;
    public List<qa.c> E = new ArrayList();
    public final com.google.android.flexbox.a F = new com.google.android.flexbox.a(this);
    public final a J = new a();
    public int N = -1;
    public int O = Integer.MIN_VALUE;
    public int P = Integer.MIN_VALUE;
    public int Q = Integer.MIN_VALUE;
    public final SparseArray<View> R = new SparseArray<>();
    public int U = -1;
    public final a.C0104a V = new a.C0104a();

    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public int f8359a;

        /* renamed from: b, reason: collision with root package name */
        public int f8360b;

        /* renamed from: c, reason: collision with root package name */
        public int f8361c;

        /* renamed from: d, reason: collision with root package name */
        public int f8362d = 0;

        /* renamed from: e, reason: collision with root package name */
        public boolean f8363e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f8364f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f8365g;

        public a() {
        }

        public static void a(a aVar) {
            int k10;
            int k11;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (!flexboxLayoutManager.j() && flexboxLayoutManager.C) {
                if (aVar.f8363e) {
                    k11 = flexboxLayoutManager.K.g();
                } else {
                    k11 = flexboxLayoutManager.f5574v - flexboxLayoutManager.K.k();
                }
                aVar.f8361c = k11;
                return;
            }
            if (aVar.f8363e) {
                k10 = flexboxLayoutManager.K.g();
            } else {
                k10 = flexboxLayoutManager.K.k();
            }
            aVar.f8361c = k10;
        }

        public static void b(a aVar) {
            aVar.f8359a = -1;
            aVar.f8360b = -1;
            aVar.f8361c = Integer.MIN_VALUE;
            boolean z10 = false;
            aVar.f8364f = false;
            aVar.f8365g = false;
            FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
            if (flexboxLayoutManager.j()) {
                int i10 = flexboxLayoutManager.f8357y;
                if (i10 == 0) {
                    if (flexboxLayoutManager.f8356x == 1) {
                        z10 = true;
                    }
                    aVar.f8363e = z10;
                    return;
                } else {
                    if (i10 == 2) {
                        z10 = true;
                    }
                    aVar.f8363e = z10;
                    return;
                }
            }
            int i11 = flexboxLayoutManager.f8357y;
            if (i11 == 0) {
                if (flexboxLayoutManager.f8356x == 3) {
                    z10 = true;
                }
                aVar.f8363e = z10;
            } else {
                if (i11 == 2) {
                    z10 = true;
                }
                aVar.f8363e = z10;
            }
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f8359a);
            sb2.append(", mFlexLinePosition=");
            sb2.append(this.f8360b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f8361c);
            sb2.append(", mPerpendicularCoordinate=");
            sb2.append(this.f8362d);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f8363e);
            sb2.append(", mValid=");
            sb2.append(this.f8364f);
            sb2.append(", mAssignedFromSavedState=");
            return f.l(sb2, this.f8365g, '}');
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public int f8374a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f8375b;

        /* renamed from: c, reason: collision with root package name */
        public int f8376c;

        /* renamed from: d, reason: collision with root package name */
        public int f8377d;

        /* renamed from: e, reason: collision with root package name */
        public int f8378e;

        /* renamed from: f, reason: collision with root package name */
        public int f8379f;

        /* renamed from: g, reason: collision with root package name */
        public int f8380g;
        public int h = 1;

        /* renamed from: i, reason: collision with root package name */
        public int f8381i = 1;

        /* renamed from: j, reason: collision with root package name */
        public boolean f8382j;

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LayoutState{mAvailable=");
            sb2.append(this.f8374a);
            sb2.append(", mFlexLinePosition=");
            sb2.append(this.f8376c);
            sb2.append(", mPosition=");
            sb2.append(this.f8377d);
            sb2.append(", mOffset=");
            sb2.append(this.f8378e);
            sb2.append(", mScrollingOffset=");
            sb2.append(this.f8379f);
            sb2.append(", mLastScrollDelta=");
            sb2.append(this.f8380g);
            sb2.append(", mItemDirection=");
            sb2.append(this.h);
            sb2.append(", mLayoutDirection=");
            return androidx.activity.b.g(sb2, this.f8381i, '}');
        }
    }

    /* loaded from: classes.dex */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f8383a;

        /* renamed from: b, reason: collision with root package name */
        public int f8384b;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SavedState{mAnchorPosition=");
            sb2.append(this.f8383a);
            sb2.append(", mAnchorOffset=");
            return androidx.activity.b.g(sb2, this.f8384b, '}');
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f8383a);
            parcel.writeInt(this.f8384b);
        }

        public d(Parcel parcel) {
            this.f8383a = parcel.readInt();
            this.f8384b = parcel.readInt();
        }

        public d(d dVar) {
            this.f8383a = dVar.f8383a;
            this.f8384b = dVar.f8384b;
        }
    }

    public FlexboxLayoutManager(Context context) {
        f1(0);
        g1(1);
        e1(4);
        this.S = context;
    }

    public static boolean V(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return true;
            }
            if (mode != 1073741824 || size != i10) {
                return false;
            }
            return true;
        }
        if (size < i10) {
            return false;
        }
        return true;
    }

    private boolean h1(View view, int i10, int i11, b bVar) {
        if (!view.isLayoutRequested() && this.f5569p && V(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) bVar).width) && V(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) bVar).height)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int A0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (j() && this.f8357y != 0) {
            int c12 = c1(i10);
            this.J.f8362d += c12;
            this.L.p(-c12);
            return c12;
        }
        int b12 = b1(i10, uVar, a0Var);
        this.R.clear();
        return b12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void B0(int i10) {
        this.N = i10;
        this.O = Integer.MIN_VALUE;
        d dVar = this.M;
        if (dVar != null) {
            dVar.f8383a = -1;
        }
        z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o C() {
        return new b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int C0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (!j() && (this.f8357y != 0 || j())) {
            int c12 = c1(i10);
            this.J.f8362d += c12;
            this.L.p(-c12);
            return c12;
        }
        int b12 = b1(i10, uVar, a0Var);
        this.R.clear();
        return b12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o D(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void L0(RecyclerView recyclerView, int i10) {
        r rVar = new r(recyclerView.getContext());
        rVar.f5601a = i10;
        M0(rVar);
    }

    public final int O0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        int b9 = a0Var.b();
        R0();
        View T0 = T0(b9);
        View V0 = V0(b9);
        if (a0Var.b() == 0 || T0 == null || V0 == null) {
            return 0;
        }
        return Math.min(this.K.l(), this.K.b(V0) - this.K.e(T0));
    }

    public final int P0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        int b9 = a0Var.b();
        View T0 = T0(b9);
        View V0 = V0(b9);
        if (a0Var.b() != 0 && T0 != null && V0 != null) {
            int O = RecyclerView.n.O(T0);
            int O2 = RecyclerView.n.O(V0);
            int abs = Math.abs(this.K.b(V0) - this.K.e(T0));
            int i10 = this.F.f8387c[O];
            if (i10 != 0 && i10 != -1) {
                return Math.round((i10 * (abs / ((r4[O2] - i10) + 1))) + (this.K.k() - this.K.e(T0)));
            }
        }
        return 0;
    }

    public final int Q0(RecyclerView.a0 a0Var) {
        int O;
        if (H() == 0) {
            return 0;
        }
        int b9 = a0Var.b();
        View T0 = T0(b9);
        View V0 = V0(b9);
        if (a0Var.b() == 0 || T0 == null || V0 == null) {
            return 0;
        }
        View X0 = X0(0, H());
        int i10 = -1;
        if (X0 == null) {
            O = -1;
        } else {
            O = RecyclerView.n.O(X0);
        }
        View X02 = X0(H() - 1, -1);
        if (X02 != null) {
            i10 = RecyclerView.n.O(X02);
        }
        return (int) ((Math.abs(this.K.b(V0) - this.K.e(T0)) / ((i10 - O) + 1)) * a0Var.b());
    }

    public final void R0() {
        if (this.K != null) {
            return;
        }
        if (j()) {
            if (this.f8357y == 0) {
                this.K = new u(this);
                this.L = new v(this);
                return;
            } else {
                this.K = new v(this);
                this.L = new u(this);
                return;
            }
        }
        if (this.f8357y == 0) {
            this.K = new v(this);
            this.L = new u(this);
        } else {
            this.K = new u(this);
            this.L = new v(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        r26 = r3;
        r23 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0434, code lost:
    
        r1 = r35.f8374a - r23;
        r35.f8374a = r1;
        r3 = r35.f8379f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x043e, code lost:
    
        if (r3 == Integer.MIN_VALUE) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0440, code lost:
    
        r3 = r3 + r23;
        r35.f8379f = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0444, code lost:
    
        if (r1 >= 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0446, code lost:
    
        r35.f8379f = r3 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0449, code lost:
    
        d1(r33, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0452, code lost:
    
        return r26 - r35.f8374a;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int S0(RecyclerView.u uVar, RecyclerView.a0 a0Var, c cVar) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        boolean z11;
        float f10;
        float f11;
        float f12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        com.google.android.flexbox.a aVar;
        View view;
        int i19;
        int i20;
        float f13;
        float f14;
        float f15;
        float f16;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        b bVar;
        int i27;
        com.google.android.flexbox.a aVar2;
        float f17;
        int i28;
        int i29 = cVar.f8379f;
        if (i29 != Integer.MIN_VALUE) {
            int i30 = cVar.f8374a;
            if (i30 < 0) {
                cVar.f8379f = i29 + i30;
            }
            d1(uVar, cVar);
        }
        int i31 = cVar.f8374a;
        boolean j10 = j();
        int i32 = i31;
        int i33 = 0;
        while (true) {
            if (i32 <= 0 && !this.I.f8375b) {
                break;
            }
            List<qa.c> list = this.E;
            int i34 = cVar.f8377d;
            if (i34 >= 0 && i34 < a0Var.b() && (i28 = cVar.f8376c) >= 0 && i28 < list.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                break;
            }
            qa.c cVar2 = this.E.get(cVar.f8376c);
            cVar.f8377d = cVar2.f28320o;
            boolean j11 = j();
            Rect rect = W;
            com.google.android.flexbox.a aVar3 = this.F;
            a aVar4 = this.J;
            if (j11) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int i35 = this.f5574v;
                int i36 = cVar.f8378e;
                i10 = i31;
                if (cVar.f8381i == -1) {
                    i36 -= cVar2.f28313g;
                }
                int i37 = cVar.f8377d;
                int i38 = this.f8358z;
                if (i38 != 0) {
                    if (i38 != 1) {
                        if (i38 != 2) {
                            if (i38 != 3) {
                                if (i38 != 4) {
                                    if (i38 == 5) {
                                        if (cVar2.h != 0) {
                                            f16 = (i35 - cVar2.f28311e) / (r1 + 1);
                                        } else {
                                            f16 = 0.0f;
                                        }
                                        f14 = paddingLeft + f16;
                                        f15 = (i35 - paddingRight) - f16;
                                    } else {
                                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f8358z);
                                    }
                                } else {
                                    int i39 = cVar2.h;
                                    if (i39 != 0) {
                                        f16 = (i35 - cVar2.f28311e) / i39;
                                    } else {
                                        f16 = 0.0f;
                                    }
                                    float f18 = paddingLeft;
                                    float f19 = f16 / 2.0f;
                                    f14 = f18 + f19;
                                    f15 = (i35 - paddingRight) - f19;
                                }
                            } else {
                                f14 = paddingLeft;
                                int i40 = cVar2.h;
                                if (i40 != 1) {
                                    f17 = i40 - 1;
                                } else {
                                    f17 = 1.0f;
                                }
                                f16 = (i35 - cVar2.f28311e) / f17;
                                f15 = i35 - paddingRight;
                            }
                            float f20 = aVar4.f8362d;
                            float f21 = f14 - f20;
                            float f22 = f15 - f20;
                            float max = Math.max(f16, 0.0f);
                            i21 = cVar2.h;
                            i22 = i37;
                            i11 = i32;
                            int i41 = 0;
                            while (i22 < i37 + i21) {
                                View e10 = e(i22);
                                if (e10 == null) {
                                    i23 = i37;
                                    i25 = i36;
                                    i26 = i22;
                                    aVar2 = aVar3;
                                    i27 = i21;
                                } else {
                                    i23 = i37;
                                    int i42 = i21;
                                    if (cVar.f8381i == 1) {
                                        n(e10, rect);
                                        l(-1, e10, false);
                                    } else {
                                        n(e10, rect);
                                        l(i41, e10, false);
                                        i41++;
                                    }
                                    int i43 = i41;
                                    com.google.android.flexbox.a aVar5 = aVar3;
                                    long j12 = aVar3.f8388d[i22];
                                    int i44 = (int) j12;
                                    int i45 = (int) (j12 >> 32);
                                    b bVar2 = (b) e10.getLayoutParams();
                                    if (h1(e10, i44, i45, bVar2)) {
                                        e10.measure(i44, i45);
                                    }
                                    float N = f21 + RecyclerView.n.N(e10) + ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
                                    float Q = f22 - (RecyclerView.n.Q(e10) + ((ViewGroup.MarginLayoutParams) bVar2).rightMargin);
                                    int S = RecyclerView.n.S(e10) + i36;
                                    if (this.C) {
                                        i26 = i22;
                                        i24 = i43;
                                        aVar2 = aVar5;
                                        i25 = i36;
                                        bVar = bVar2;
                                        i27 = i42;
                                        this.F.o(e10, cVar2, Math.round(Q) - e10.getMeasuredWidth(), S, Math.round(Q), e10.getMeasuredHeight() + S);
                                    } else {
                                        i24 = i43;
                                        i25 = i36;
                                        i26 = i22;
                                        bVar = bVar2;
                                        i27 = i42;
                                        aVar2 = aVar5;
                                        this.F.o(e10, cVar2, Math.round(N), S, e10.getMeasuredWidth() + Math.round(N), e10.getMeasuredHeight() + S);
                                    }
                                    f22 = Q - ((RecyclerView.n.N(e10) + (e10.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).leftMargin)) + max);
                                    f21 = RecyclerView.n.Q(e10) + e10.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) bVar).rightMargin + max + N;
                                    i41 = i24;
                                }
                                i22 = i26 + 1;
                                aVar3 = aVar2;
                                i37 = i23;
                                i21 = i27;
                                i36 = i25;
                            }
                            cVar.f8376c += this.I.f8381i;
                            i16 = cVar2.f28313g;
                            z11 = j10;
                            i15 = i33;
                        } else {
                            float f23 = (i35 - cVar2.f28311e) / 2.0f;
                            f14 = paddingLeft + f23;
                            f15 = (i35 - paddingRight) - f23;
                        }
                    } else {
                        int i46 = cVar2.f28311e;
                        f15 = i46 - paddingLeft;
                        f14 = (i35 - i46) + paddingRight;
                    }
                } else {
                    f14 = paddingLeft;
                    f15 = i35 - paddingRight;
                }
                f16 = 0.0f;
                float f202 = aVar4.f8362d;
                float f212 = f14 - f202;
                float f222 = f15 - f202;
                float max2 = Math.max(f16, 0.0f);
                i21 = cVar2.h;
                i22 = i37;
                i11 = i32;
                int i412 = 0;
                while (i22 < i37 + i21) {
                }
                cVar.f8376c += this.I.f8381i;
                i16 = cVar2.f28313g;
                z11 = j10;
                i15 = i33;
            } else {
                i10 = i31;
                i11 = i32;
                com.google.android.flexbox.a aVar6 = aVar3;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int i47 = this.f5575w;
                int i48 = cVar.f8378e;
                if (cVar.f8381i == -1) {
                    int i49 = cVar2.f28313g;
                    int i50 = i48 - i49;
                    i12 = i48 + i49;
                    i48 = i50;
                } else {
                    i12 = i48;
                }
                int i51 = cVar.f8377d;
                int i52 = this.f8358z;
                if (i52 != 0) {
                    z11 = j10;
                    if (i52 != 1) {
                        if (i52 != 2) {
                            if (i52 != 3) {
                                if (i52 != 4) {
                                    if (i52 == 5) {
                                        if (cVar2.h != 0) {
                                            f12 = (i47 - cVar2.f28311e) / (r5 + 1);
                                        } else {
                                            f12 = 0.0f;
                                        }
                                        f10 = paddingTop + f12;
                                        f11 = (i47 - paddingBottom) - f12;
                                    } else {
                                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f8358z);
                                    }
                                } else {
                                    int i53 = cVar2.h;
                                    if (i53 != 0) {
                                        f12 = (i47 - cVar2.f28311e) / i53;
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    float f24 = f12 / 2.0f;
                                    f10 = paddingTop + f24;
                                    f11 = (i47 - paddingBottom) - f24;
                                }
                            } else {
                                f10 = paddingTop;
                                int i54 = cVar2.h;
                                if (i54 != 1) {
                                    f13 = i54 - 1;
                                } else {
                                    f13 = 1.0f;
                                }
                                f12 = (i47 - cVar2.f28311e) / f13;
                                f11 = i47 - paddingBottom;
                            }
                            float f25 = aVar4.f8362d;
                            float f26 = f10 - f25;
                            float f27 = f11 - f25;
                            float max3 = Math.max(f12, 0.0f);
                            i13 = cVar2.h;
                            i14 = i51;
                            int i55 = 0;
                            while (i14 < i51 + i13) {
                                View e11 = e(i14);
                                if (e11 == null) {
                                    aVar = aVar6;
                                    i17 = i13;
                                    i18 = i33;
                                    i19 = i14;
                                    i20 = i51;
                                } else {
                                    i17 = i13;
                                    i18 = i33;
                                    long j13 = aVar6.f8388d[i14];
                                    aVar = aVar6;
                                    int i56 = (int) j13;
                                    int i57 = (int) (j13 >> 32);
                                    if (h1(e11, i56, i57, (b) e11.getLayoutParams())) {
                                        e11.measure(i56, i57);
                                    }
                                    float S2 = f26 + RecyclerView.n.S(e11) + ((ViewGroup.MarginLayoutParams) r8).topMargin;
                                    float F = f27 - (RecyclerView.n.F(e11) + ((ViewGroup.MarginLayoutParams) r8).rightMargin);
                                    if (cVar.f8381i == 1) {
                                        n(e11, rect);
                                        l(-1, e11, false);
                                    } else {
                                        n(e11, rect);
                                        l(i55, e11, false);
                                        i55++;
                                    }
                                    int i58 = i55;
                                    int N2 = RecyclerView.n.N(e11) + i48;
                                    int Q2 = i12 - RecyclerView.n.Q(e11);
                                    boolean z12 = this.C;
                                    if (z12) {
                                        if (this.D) {
                                            view = e11;
                                            i19 = i14;
                                            i20 = i51;
                                            this.F.p(view, cVar2, z12, Q2 - e11.getMeasuredWidth(), Math.round(F) - e11.getMeasuredHeight(), Q2, Math.round(F));
                                        } else {
                                            view = e11;
                                            i19 = i14;
                                            i20 = i51;
                                            this.F.p(view, cVar2, z12, Q2 - view.getMeasuredWidth(), Math.round(S2), Q2, view.getMeasuredHeight() + Math.round(S2));
                                        }
                                    } else {
                                        view = e11;
                                        i19 = i14;
                                        i20 = i51;
                                        if (this.D) {
                                            this.F.p(view, cVar2, z12, N2, Math.round(F) - view.getMeasuredHeight(), view.getMeasuredWidth() + N2, Math.round(F));
                                        } else {
                                            this.F.p(view, cVar2, z12, N2, Math.round(S2), view.getMeasuredWidth() + N2, view.getMeasuredHeight() + Math.round(S2));
                                        }
                                    }
                                    f27 = F - ((RecyclerView.n.S(view) + (view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r8).bottomMargin)) + max3);
                                    f26 = RecyclerView.n.F(view) + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r8).topMargin + max3 + S2;
                                    i55 = i58;
                                }
                                i14 = i19 + 1;
                                i13 = i17;
                                i33 = i18;
                                aVar6 = aVar;
                                i51 = i20;
                            }
                            i15 = i33;
                            cVar.f8376c += this.I.f8381i;
                            i16 = cVar2.f28313g;
                        } else {
                            float f28 = (i47 - cVar2.f28311e) / 2.0f;
                            f10 = paddingTop + f28;
                            f11 = (i47 - paddingBottom) - f28;
                        }
                    } else {
                        int i59 = cVar2.f28311e;
                        float f29 = (i47 - i59) + paddingBottom;
                        f11 = i59 - paddingTop;
                        f10 = f29;
                    }
                } else {
                    z11 = j10;
                    f10 = paddingTop;
                    f11 = i47 - paddingBottom;
                }
                f12 = 0.0f;
                float f252 = aVar4.f8362d;
                float f262 = f10 - f252;
                float f272 = f11 - f252;
                float max32 = Math.max(f12, 0.0f);
                i13 = cVar2.h;
                i14 = i51;
                int i552 = 0;
                while (i14 < i51 + i13) {
                }
                i15 = i33;
                cVar.f8376c += this.I.f8381i;
                i16 = cVar2.f28313g;
            }
            i33 = i15 + i16;
            if (!z11 && this.C) {
                cVar.f8378e -= cVar2.f28313g * cVar.f8381i;
            } else {
                cVar.f8378e += cVar2.f28313g * cVar.f8381i;
            }
            i32 = i11 - cVar2.f28313g;
            i31 = i10;
            j10 = z11;
        }
    }

    public final View T0(int i10) {
        View Y0 = Y0(0, H(), i10);
        if (Y0 == null) {
            return null;
        }
        int i11 = this.F.f8387c[RecyclerView.n.O(Y0)];
        if (i11 == -1) {
            return null;
        }
        return U0(Y0, this.E.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean U() {
        return true;
    }

    public final View U0(View view, qa.c cVar) {
        boolean j10 = j();
        int i10 = cVar.h;
        for (int i11 = 1; i11 < i10; i11++) {
            View G = G(i11);
            if (G != null && G.getVisibility() != 8) {
                if (this.C && !j10) {
                    if (this.K.b(view) >= this.K.b(G)) {
                    }
                    view = G;
                } else {
                    if (this.K.e(view) <= this.K.e(G)) {
                    }
                    view = G;
                }
            }
        }
        return view;
    }

    public final View V0(int i10) {
        View Y0 = Y0(H() - 1, -1, i10);
        if (Y0 == null) {
            return null;
        }
        return W0(Y0, this.E.get(this.F.f8387c[RecyclerView.n.O(Y0)]));
    }

    public final View W0(View view, qa.c cVar) {
        boolean j10 = j();
        int H = (H() - cVar.h) - 1;
        for (int H2 = H() - 2; H2 > H; H2--) {
            View G = G(H2);
            if (G != null && G.getVisibility() != 8) {
                if (this.C && !j10) {
                    if (this.K.e(view) <= this.K.e(G)) {
                    }
                    view = G;
                } else {
                    if (this.K.b(view) >= this.K.b(G)) {
                    }
                    view = G;
                }
            }
        }
        return view;
    }

    public final View X0(int i10, int i11) {
        int i12;
        boolean z10;
        boolean z11;
        if (i11 > i10) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        while (i10 != i11) {
            View G = G(i10);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.f5574v - getPaddingRight();
            int paddingBottom = this.f5575w - getPaddingBottom();
            int left = (G.getLeft() - RecyclerView.n.N(G)) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) G.getLayoutParams())).leftMargin;
            int top = (G.getTop() - RecyclerView.n.S(G)) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) G.getLayoutParams())).topMargin;
            int Q = RecyclerView.n.Q(G) + G.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) G.getLayoutParams())).rightMargin;
            int F = RecyclerView.n.F(G) + G.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) G.getLayoutParams())).bottomMargin;
            boolean z12 = false;
            if (left < paddingRight && Q < paddingLeft) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (top < paddingBottom && F < paddingTop) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z10 && z11) {
                z12 = true;
            }
            if (z12) {
                return G;
            }
            i10 += i12;
        }
        return null;
    }

    public final View Y0(int i10, int i11, int i12) {
        int i13;
        int O;
        R0();
        if (this.I == null) {
            this.I = new c();
        }
        int k10 = this.K.k();
        int g4 = this.K.g();
        if (i11 > i10) {
            i13 = 1;
        } else {
            i13 = -1;
        }
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View G = G(i10);
            if (G != null && (O = RecyclerView.n.O(G)) >= 0 && O < i12) {
                if (((RecyclerView.o) G.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = G;
                    }
                } else {
                    if (this.K.e(G) >= k10 && this.K.b(G) <= g4) {
                        return G;
                    }
                    if (view == null) {
                        view = G;
                    }
                }
            }
            i10 += i13;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void Z() {
        t0();
    }

    public final int Z0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10) {
        boolean z11;
        int i11;
        int g4;
        if (!j() && this.C) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            int k10 = i10 - this.K.k();
            if (k10 <= 0) {
                return 0;
            }
            i11 = b1(k10, uVar, a0Var);
        } else {
            int g10 = this.K.g() - i10;
            if (g10 <= 0) {
                return 0;
            }
            i11 = -b1(-g10, uVar, a0Var);
        }
        int i12 = i10 + i11;
        if (z10 && (g4 = this.K.g() - i12) > 0) {
            this.K.p(g4);
            return g4 + i11;
        }
        return i11;
    }

    @Override // qa.a
    public final void a(View view, int i10, int i11, qa.c cVar) {
        n(view, W);
        if (j()) {
            int Q = RecyclerView.n.Q(view) + RecyclerView.n.N(view);
            cVar.f28311e += Q;
            cVar.f28312f += Q;
            return;
        }
        int F = RecyclerView.n.F(view) + RecyclerView.n.S(view);
        cVar.f28311e += F;
        cVar.f28312f += F;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void a0(RecyclerView recyclerView) {
        this.T = (View) recyclerView.getParent();
    }

    public final int a1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10) {
        int i11;
        int k10;
        if (!j() && this.C) {
            int g4 = this.K.g() - i10;
            if (g4 <= 0) {
                return 0;
            }
            i11 = b1(-g4, uVar, a0Var);
        } else {
            int k11 = i10 - this.K.k();
            if (k11 <= 0) {
                return 0;
            }
            i11 = -b1(k11, uVar, a0Var);
        }
        int i12 = i10 + i11;
        if (z10 && (k10 = i12 - this.K.k()) > 0) {
            this.K.p(-k10);
            return i11 - k10;
        }
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public final PointF b(int i10) {
        View G;
        int i11;
        if (H() == 0 || (G = G(0)) == null) {
            return null;
        }
        if (i10 < RecyclerView.n.O(G)) {
            i11 = -1;
        } else {
            i11 = 1;
        }
        if (j()) {
            return new PointF(0.0f, i11);
        }
        return new PointF(i11, 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        int S0;
        int i13;
        com.google.android.flexbox.a aVar;
        if (H() == 0 || i10 == 0) {
            return 0;
        }
        R0();
        this.I.f8382j = true;
        if (!j() && this.C) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 ? i10 > 0 : i10 < 0) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        int abs = Math.abs(i10);
        this.I.f8381i = i11;
        boolean j10 = j();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f5574v, this.f5573t);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f5575w, this.u);
        if (!j10 && this.C) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.android.flexbox.a aVar2 = this.F;
        if (i11 == 1) {
            View G = G(H() - 1);
            if (G != null) {
                this.I.f8378e = this.K.b(G);
                int O = RecyclerView.n.O(G);
                View W0 = W0(G, this.E.get(aVar2.f8387c[O]));
                c cVar = this.I;
                cVar.h = 1;
                int i14 = O + 1;
                cVar.f8377d = i14;
                int[] iArr = aVar2.f8387c;
                if (iArr.length <= i14) {
                    cVar.f8376c = -1;
                } else {
                    cVar.f8376c = iArr[i14];
                }
                if (z11) {
                    cVar.f8378e = this.K.e(W0);
                    this.I.f8379f = this.K.k() + (-this.K.e(W0));
                    c cVar2 = this.I;
                    cVar2.f8379f = Math.max(cVar2.f8379f, 0);
                } else {
                    cVar.f8378e = this.K.b(W0);
                    this.I.f8379f = this.K.b(W0) - this.K.g();
                }
                int i15 = this.I.f8376c;
                if ((i15 == -1 || i15 > this.E.size() - 1) && this.I.f8377d <= getFlexItemCount()) {
                    c cVar3 = this.I;
                    int i16 = abs - cVar3.f8379f;
                    a.C0104a c0104a = this.V;
                    c0104a.f8390a = null;
                    c0104a.f8391b = 0;
                    if (i16 > 0) {
                        if (j10) {
                            aVar = aVar2;
                            this.F.b(c0104a, makeMeasureSpec, makeMeasureSpec2, i16, cVar3.f8377d, -1, this.E);
                        } else {
                            aVar = aVar2;
                            this.F.b(c0104a, makeMeasureSpec2, makeMeasureSpec, i16, cVar3.f8377d, -1, this.E);
                        }
                        aVar.h(makeMeasureSpec, makeMeasureSpec2, this.I.f8377d);
                        aVar.u(this.I.f8377d);
                    }
                }
                c cVar4 = this.I;
                cVar4.f8374a = abs - cVar4.f8379f;
            }
            c cVar5 = this.I;
            S0 = S0(uVar, a0Var, cVar5) + cVar5.f8379f;
            if (S0 >= 0) {
                return 0;
            }
            if (z10) {
                if (abs > S0) {
                    i13 = (-i11) * S0;
                }
                i13 = i10;
            } else {
                if (abs > S0) {
                    i13 = i11 * S0;
                }
                i13 = i10;
            }
            this.K.p(-i13);
            this.I.f8380g = i13;
            return i13;
        }
        View G2 = G(0);
        if (G2 != null) {
            this.I.f8378e = this.K.e(G2);
            int O2 = RecyclerView.n.O(G2);
            View U0 = U0(G2, this.E.get(aVar2.f8387c[O2]));
            c cVar6 = this.I;
            cVar6.h = 1;
            int i17 = aVar2.f8387c[O2];
            if (i17 == -1) {
                i17 = 0;
            }
            if (i17 > 0) {
                this.I.f8377d = O2 - this.E.get(i17 - 1).h;
            } else {
                cVar6.f8377d = -1;
            }
            c cVar7 = this.I;
            if (i17 > 0) {
                i12 = i17 - 1;
            } else {
                i12 = 0;
            }
            cVar7.f8376c = i12;
            if (z11) {
                cVar7.f8378e = this.K.b(U0);
                this.I.f8379f = this.K.b(U0) - this.K.g();
                c cVar8 = this.I;
                cVar8.f8379f = Math.max(cVar8.f8379f, 0);
            } else {
                cVar7.f8378e = this.K.e(U0);
                this.I.f8379f = this.K.k() + (-this.K.e(U0));
            }
            c cVar42 = this.I;
            cVar42.f8374a = abs - cVar42.f8379f;
        }
        c cVar52 = this.I;
        S0 = S0(uVar, a0Var, cVar52) + cVar52.f8379f;
        if (S0 >= 0) {
        }
    }

    @Override // qa.a
    public final View c(int i10) {
        return e(i10);
    }

    public final int c1(int i10) {
        int height;
        int i11;
        int i12;
        boolean z10 = false;
        if (H() == 0 || i10 == 0) {
            return 0;
        }
        R0();
        boolean j10 = j();
        View view = this.T;
        if (j10) {
            height = view.getWidth();
        } else {
            height = view.getHeight();
        }
        if (j10) {
            i11 = this.f5574v;
        } else {
            i11 = this.f5575w;
        }
        if (M() == 1) {
            z10 = true;
        }
        a aVar = this.J;
        if (z10) {
            int abs = Math.abs(i10);
            if (i10 < 0) {
                return -Math.min((i11 + aVar.f8362d) - height, abs);
            }
            i12 = aVar.f8362d;
            if (i12 + i10 <= 0) {
                return i10;
            }
        } else {
            if (i10 > 0) {
                return Math.min((i11 - aVar.f8362d) - height, i10);
            }
            i12 = aVar.f8362d;
            if (i12 + i10 >= 0) {
                return i10;
            }
        }
        return -i12;
    }

    @Override // qa.a
    public final int d(int i10, int i11, int i12) {
        return RecyclerView.n.I(o(), this.f5574v, this.f5573t, i11, i12);
    }

    public final void d1(RecyclerView.u uVar, c cVar) {
        int H;
        View G;
        int i10;
        boolean z10;
        int H2;
        int i11;
        View G2;
        int i12;
        boolean z11;
        if (!cVar.f8382j) {
            return;
        }
        int i13 = cVar.f8381i;
        int i14 = -1;
        com.google.android.flexbox.a aVar = this.F;
        if (i13 == -1) {
            if (cVar.f8379f >= 0 && (H2 = H()) != 0 && (G2 = G(H2 - 1)) != null && (i12 = aVar.f8387c[RecyclerView.n.O(G2)]) != -1) {
                qa.c cVar2 = this.E.get(i12);
                int i15 = i11;
                while (true) {
                    if (i15 < 0) {
                        break;
                    }
                    View G3 = G(i15);
                    if (G3 != null) {
                        int i16 = cVar.f8379f;
                        if (j() || !this.C ? this.K.e(G3) >= this.K.f() - i16 : this.K.b(G3) <= i16) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11) {
                            break;
                        }
                        if (cVar2.f28320o != RecyclerView.n.O(G3)) {
                            continue;
                        } else if (i12 <= 0) {
                            H2 = i15;
                            break;
                        } else {
                            i12 += cVar.f8381i;
                            cVar2 = this.E.get(i12);
                            H2 = i15;
                        }
                    }
                    i15--;
                }
                while (i11 >= H2) {
                    x0(i11, uVar);
                    i11--;
                }
                return;
            }
            return;
        }
        if (cVar.f8379f >= 0 && (H = H()) != 0 && (G = G(0)) != null && (i10 = aVar.f8387c[RecyclerView.n.O(G)]) != -1) {
            qa.c cVar3 = this.E.get(i10);
            int i17 = 0;
            while (true) {
                if (i17 >= H) {
                    break;
                }
                View G4 = G(i17);
                if (G4 != null) {
                    int i18 = cVar.f8379f;
                    if (j() || !this.C ? this.K.b(G4) <= i18 : this.K.f() - this.K.e(G4) <= i18) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        break;
                    }
                    if (cVar3.f28321p != RecyclerView.n.O(G4)) {
                        continue;
                    } else if (i10 >= this.E.size() - 1) {
                        i14 = i17;
                        break;
                    } else {
                        i10 += cVar.f8381i;
                        cVar3 = this.E.get(i10);
                        i14 = i17;
                    }
                }
                i17++;
            }
            while (i14 >= 0) {
                x0(i14, uVar);
                i14--;
            }
        }
    }

    @Override // qa.a
    public final View e(int i10) {
        View view = this.R.get(i10);
        if (view != null) {
            return view;
        }
        return this.G.d(i10);
    }

    public final void e1(int i10) {
        int i11 = this.A;
        if (i11 != i10) {
            if (i11 == 4 || i10 == 4) {
                t0();
                this.E.clear();
                a aVar = this.J;
                a.b(aVar);
                aVar.f8362d = 0;
            }
            this.A = i10;
            z0();
        }
    }

    @Override // qa.a
    public final int f(View view, int i10, int i11) {
        int S;
        int F;
        if (j()) {
            S = RecyclerView.n.N(view);
            F = RecyclerView.n.Q(view);
        } else {
            S = RecyclerView.n.S(view);
            F = RecyclerView.n.F(view);
        }
        return F + S;
    }

    public final void f1(int i10) {
        if (this.f8356x != i10) {
            t0();
            this.f8356x = i10;
            this.K = null;
            this.L = null;
            this.E.clear();
            a aVar = this.J;
            a.b(aVar);
            aVar.f8362d = 0;
            z0();
        }
    }

    @Override // qa.a
    public final int g(int i10, int i11, int i12) {
        return RecyclerView.n.I(p(), this.f5575w, this.u, i11, i12);
    }

    public final void g1(int i10) {
        if (i10 != 2) {
            int i11 = this.f8357y;
            if (i11 != i10) {
                if (i11 == 0 || i10 == 0) {
                    t0();
                    this.E.clear();
                    a aVar = this.J;
                    a.b(aVar);
                    aVar.f8362d = 0;
                }
                this.f8357y = i10;
                this.K = null;
                this.L = null;
                z0();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
    }

    @Override // qa.a
    public final int getAlignContent() {
        return 5;
    }

    @Override // qa.a
    public final int getAlignItems() {
        return this.A;
    }

    @Override // qa.a
    public final int getFlexDirection() {
        return this.f8356x;
    }

    @Override // qa.a
    public final int getFlexItemCount() {
        return this.H.b();
    }

    @Override // qa.a
    public final List<qa.c> getFlexLinesInternal() {
        return this.E;
    }

    @Override // qa.a
    public final int getFlexWrap() {
        return this.f8357y;
    }

    @Override // qa.a
    public final int getLargestMainSize() {
        if (this.E.size() == 0) {
            return 0;
        }
        int size = this.E.size();
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = Math.max(i10, this.E.get(i11).f28311e);
        }
        return i10;
    }

    @Override // qa.a
    public final int getMaxLine() {
        return this.B;
    }

    @Override // qa.a
    public final int getSumOfCrossSize() {
        int size = this.E.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += this.E.get(i11).f28313g;
        }
        return i10;
    }

    @Override // qa.a
    public final void h(View view, int i10) {
        this.R.put(i10, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void h0(int i10, int i11) {
        i1(i10);
    }

    public final void i1(int i10) {
        int i11 = -1;
        View X0 = X0(H() - 1, -1);
        if (X0 != null) {
            i11 = RecyclerView.n.O(X0);
        }
        if (i10 >= i11) {
            return;
        }
        int H = H();
        com.google.android.flexbox.a aVar = this.F;
        aVar.j(H);
        aVar.k(H);
        aVar.i(H);
        if (i10 >= aVar.f8387c.length) {
            return;
        }
        this.U = i10;
        View G = G(0);
        if (G == null) {
            return;
        }
        this.N = RecyclerView.n.O(G);
        if (!j() && this.C) {
            this.O = this.K.h() + this.K.b(G);
        } else {
            this.O = this.K.e(G) - this.K.k();
        }
    }

    @Override // qa.a
    public final boolean j() {
        int i10 = this.f8356x;
        if (i10 == 0 || i10 == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void j0(int i10, int i11) {
        i1(Math.min(i10, i11));
    }

    public final void j1(a aVar, boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean z12 = false;
        if (z11) {
            if (j()) {
                i11 = this.u;
            } else {
                i11 = this.f5573t;
            }
            c cVar = this.I;
            if (i11 == 0 || i11 == Integer.MIN_VALUE) {
                z12 = true;
            }
            cVar.f8375b = z12;
        } else {
            this.I.f8375b = false;
        }
        if (!j() && this.C) {
            this.I.f8374a = aVar.f8361c - getPaddingRight();
        } else {
            this.I.f8374a = this.K.g() - aVar.f8361c;
        }
        c cVar2 = this.I;
        cVar2.f8377d = aVar.f8359a;
        cVar2.h = 1;
        cVar2.f8381i = 1;
        cVar2.f8378e = aVar.f8361c;
        cVar2.f8379f = Integer.MIN_VALUE;
        cVar2.f8376c = aVar.f8360b;
        if (z10 && this.E.size() > 1 && (i10 = aVar.f8360b) >= 0 && i10 < this.E.size() - 1) {
            qa.c cVar3 = this.E.get(aVar.f8360b);
            c cVar4 = this.I;
            cVar4.f8376c++;
            cVar4.f8377d += cVar3.h;
        }
    }

    @Override // qa.a
    public final int k(View view) {
        int N;
        int Q;
        if (j()) {
            N = RecyclerView.n.S(view);
            Q = RecyclerView.n.F(view);
        } else {
            N = RecyclerView.n.N(view);
            Q = RecyclerView.n.Q(view);
        }
        return Q + N;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void k0(int i10, int i11) {
        i1(i10);
    }

    public final void k1(a aVar, boolean z10, boolean z11) {
        int i10;
        boolean z12 = false;
        if (z11) {
            if (j()) {
                i10 = this.u;
            } else {
                i10 = this.f5573t;
            }
            c cVar = this.I;
            if (i10 == 0 || i10 == Integer.MIN_VALUE) {
                z12 = true;
            }
            cVar.f8375b = z12;
        } else {
            this.I.f8375b = false;
        }
        if (!j() && this.C) {
            this.I.f8374a = (this.T.getWidth() - aVar.f8361c) - this.K.k();
        } else {
            this.I.f8374a = aVar.f8361c - this.K.k();
        }
        c cVar2 = this.I;
        cVar2.f8377d = aVar.f8359a;
        cVar2.h = 1;
        cVar2.f8381i = -1;
        cVar2.f8378e = aVar.f8361c;
        cVar2.f8379f = Integer.MIN_VALUE;
        int i11 = aVar.f8360b;
        cVar2.f8376c = i11;
        if (z10 && i11 > 0) {
            int size = this.E.size();
            int i12 = aVar.f8360b;
            if (size > i12) {
                qa.c cVar3 = this.E.get(i12);
                r6.f8376c--;
                this.I.f8377d -= cVar3.h;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void l0(int i10) {
        i1(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void m0(@NonNull RecyclerView recyclerView, int i10, int i11) {
        i1(i10);
        i1(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0240  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n0(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        View T0;
        w wVar;
        int i10;
        View G;
        boolean z14;
        int e10;
        boolean z15;
        boolean z16;
        int i11;
        int i12;
        boolean z17;
        int i13;
        int i14;
        a.C0104a c0104a;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        this.G = uVar;
        this.H = a0Var;
        int b9 = a0Var.b();
        if (b9 == 0 && a0Var.f5514g) {
            return;
        }
        int M = M();
        int i15 = this.f8356x;
        if (i15 != 0) {
            if (i15 != 1) {
                if (i15 != 2) {
                    if (i15 != 3) {
                        this.C = false;
                        this.D = false;
                    } else {
                        if (M == 1) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        this.C = z22;
                        if (this.f8357y == 2) {
                            this.C = !z22;
                        }
                        this.D = true;
                    }
                } else {
                    if (M == 1) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    this.C = z21;
                    if (this.f8357y == 2) {
                        this.C = !z21;
                    }
                    this.D = false;
                }
            } else {
                if (M != 1) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                this.C = z19;
                if (this.f8357y == 2) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                this.D = z20;
            }
        } else {
            if (M == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.C = z10;
            if (this.f8357y == 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.D = z11;
        }
        R0();
        if (this.I == null) {
            this.I = new c();
        }
        com.google.android.flexbox.a aVar = this.F;
        aVar.j(b9);
        aVar.k(b9);
        aVar.i(b9);
        this.I.f8382j = false;
        d dVar = this.M;
        if (dVar != null) {
            int i16 = dVar.f8383a;
            if (i16 >= 0 && i16 < b9) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (z18) {
                this.N = i16;
            }
        }
        a aVar2 = this.J;
        if (!aVar2.f8364f || this.N != -1 || dVar != null) {
            a.b(aVar2);
            d dVar2 = this.M;
            if (!a0Var.f5514g && (i10 = this.N) != -1) {
                if (i10 >= 0 && i10 < a0Var.b()) {
                    int i17 = this.N;
                    aVar2.f8359a = i17;
                    aVar2.f8360b = aVar.f8387c[i17];
                    d dVar3 = this.M;
                    if (dVar3 != null) {
                        int b10 = a0Var.b();
                        int i18 = dVar3.f8383a;
                        if (i18 >= 0 && i18 < b10) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            aVar2.f8361c = this.K.k() + dVar2.f8384b;
                            aVar2.f8365g = true;
                            aVar2.f8360b = -1;
                            z12 = true;
                            if (!z12) {
                                if (H() != 0) {
                                    if (aVar2.f8363e) {
                                        T0 = V0(a0Var.b());
                                    } else {
                                        T0 = T0(a0Var.b());
                                    }
                                    if (T0 != null) {
                                        FlexboxLayoutManager flexboxLayoutManager = FlexboxLayoutManager.this;
                                        if (flexboxLayoutManager.f8357y == 0) {
                                            wVar = flexboxLayoutManager.L;
                                        } else {
                                            wVar = flexboxLayoutManager.K;
                                        }
                                        if (!flexboxLayoutManager.j() && flexboxLayoutManager.C) {
                                            if (aVar2.f8363e) {
                                                aVar2.f8361c = wVar.m() + wVar.e(T0);
                                            } else {
                                                aVar2.f8361c = wVar.b(T0);
                                            }
                                        } else if (aVar2.f8363e) {
                                            aVar2.f8361c = wVar.m() + wVar.b(T0);
                                        } else {
                                            aVar2.f8361c = wVar.e(T0);
                                        }
                                        int O = RecyclerView.n.O(T0);
                                        aVar2.f8359a = O;
                                        aVar2.f8365g = false;
                                        int[] iArr = flexboxLayoutManager.F.f8387c;
                                        if (O == -1) {
                                            O = 0;
                                        }
                                        int i19 = iArr[O];
                                        if (i19 == -1) {
                                            i19 = 0;
                                        }
                                        aVar2.f8360b = i19;
                                        int size = flexboxLayoutManager.E.size();
                                        int i20 = aVar2.f8360b;
                                        if (size > i20) {
                                            aVar2.f8359a = flexboxLayoutManager.E.get(i20).f28320o;
                                        }
                                        z13 = true;
                                        if (!z13) {
                                            a.a(aVar2);
                                            aVar2.f8359a = 0;
                                            aVar2.f8360b = 0;
                                        }
                                    }
                                }
                                z13 = false;
                                if (!z13) {
                                }
                            }
                            aVar2.f8364f = true;
                        }
                    }
                    if (this.O == Integer.MIN_VALUE) {
                        View B = B(this.N);
                        if (B != null) {
                            if (this.K.c(B) > this.K.l()) {
                                a.a(aVar2);
                            } else if (this.K.e(B) - this.K.k() < 0) {
                                aVar2.f8361c = this.K.k();
                                aVar2.f8363e = false;
                            } else if (this.K.g() - this.K.b(B) < 0) {
                                aVar2.f8361c = this.K.g();
                                aVar2.f8363e = true;
                            } else {
                                if (aVar2.f8363e) {
                                    e10 = this.K.m() + this.K.b(B);
                                } else {
                                    e10 = this.K.e(B);
                                }
                                aVar2.f8361c = e10;
                            }
                        } else {
                            if (H() > 0 && (G = G(0)) != null) {
                                if (this.N < RecyclerView.n.O(G)) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                aVar2.f8363e = z14;
                            }
                            a.a(aVar2);
                        }
                    } else if (!j() && this.C) {
                        aVar2.f8361c = this.O - this.K.h();
                    } else {
                        aVar2.f8361c = this.K.k() + this.O;
                    }
                    z12 = true;
                    if (!z12) {
                    }
                    aVar2.f8364f = true;
                } else {
                    this.N = -1;
                    this.O = Integer.MIN_VALUE;
                }
            }
            z12 = false;
            if (!z12) {
            }
            aVar2.f8364f = true;
        }
        A(uVar);
        if (aVar2.f8363e) {
            k1(aVar2, false, true);
        } else {
            j1(aVar2, false, true);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f5574v, this.f5573t);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f5575w, this.u);
        int i21 = this.f5574v;
        int i22 = this.f5575w;
        boolean j10 = j();
        Context context = this.S;
        if (j10) {
            int i23 = this.P;
            if (i23 != Integer.MIN_VALUE && i23 != i21) {
                z16 = true;
            } else {
                z16 = false;
            }
            c cVar = this.I;
            if (cVar.f8375b) {
                i11 = context.getResources().getDisplayMetrics().heightPixels;
            } else {
                i11 = cVar.f8374a;
            }
        } else {
            int i24 = this.Q;
            if (i24 != Integer.MIN_VALUE && i24 != i22) {
                z16 = true;
            } else {
                z16 = false;
            }
            c cVar2 = this.I;
            if (cVar2.f8375b) {
                i11 = context.getResources().getDisplayMetrics().widthPixels;
            } else {
                i11 = cVar2.f8374a;
            }
        }
        int i25 = i11;
        this.P = i21;
        this.Q = i22;
        int i26 = this.U;
        a.C0104a c0104a2 = this.V;
        if (i26 == -1 && (this.N != -1 || z16)) {
            if (!aVar2.f8363e) {
                this.E.clear();
                c0104a2.f8390a = null;
                c0104a2.f8391b = 0;
                if (j()) {
                    c0104a = c0104a2;
                    this.F.b(this.V, makeMeasureSpec, makeMeasureSpec2, i25, 0, aVar2.f8359a, this.E);
                } else {
                    c0104a = c0104a2;
                    this.F.b(this.V, makeMeasureSpec2, makeMeasureSpec, i25, 0, aVar2.f8359a, this.E);
                }
                this.E = c0104a.f8390a;
                aVar.h(makeMeasureSpec, makeMeasureSpec2, 0);
                aVar.u(0);
                int i27 = aVar.f8387c[aVar2.f8359a];
                aVar2.f8360b = i27;
                this.I.f8376c = i27;
            }
        } else {
            if (i26 != -1) {
                i12 = Math.min(i26, aVar2.f8359a);
            } else {
                i12 = aVar2.f8359a;
            }
            c0104a2.f8390a = null;
            c0104a2.f8391b = 0;
            if (j()) {
                if (this.E.size() > 0) {
                    aVar.d(i12, this.E);
                    this.F.b(this.V, makeMeasureSpec, makeMeasureSpec2, i25, i12, aVar2.f8359a, this.E);
                } else {
                    aVar.i(b9);
                    this.F.b(this.V, makeMeasureSpec, makeMeasureSpec2, i25, 0, -1, this.E);
                }
            } else if (this.E.size() > 0) {
                aVar.d(i12, this.E);
                this.F.b(this.V, makeMeasureSpec2, makeMeasureSpec, i25, i12, aVar2.f8359a, this.E);
            } else {
                aVar.i(b9);
                this.F.b(this.V, makeMeasureSpec2, makeMeasureSpec, i25, 0, -1, this.E);
            }
            this.E = c0104a2.f8390a;
            aVar.h(makeMeasureSpec, makeMeasureSpec2, i12);
            aVar.u(i12);
        }
        S0(uVar, a0Var, this.I);
        if (aVar2.f8363e) {
            i14 = this.I.f8378e;
            z17 = true;
            j1(aVar2, true, false);
            S0(uVar, a0Var, this.I);
            i13 = this.I.f8378e;
        } else {
            z17 = true;
            i13 = this.I.f8378e;
            k1(aVar2, true, false);
            S0(uVar, a0Var, this.I);
            i14 = this.I.f8378e;
        }
        if (H() > 0) {
            if (aVar2.f8363e) {
                a1(Z0(i13, uVar, a0Var, z17) + i14, uVar, a0Var, false);
            } else {
                Z0(a1(i14, uVar, a0Var, z17) + i13, uVar, a0Var, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean o() {
        int i10;
        if (this.f8357y == 0) {
            return j();
        }
        if (j()) {
            int i11 = this.f5574v;
            View view = this.T;
            if (view != null) {
                i10 = view.getWidth();
            } else {
                i10 = 0;
            }
            if (i11 <= i10) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void o0(RecyclerView.a0 a0Var) {
        this.M = null;
        this.N = -1;
        this.O = Integer.MIN_VALUE;
        this.U = -1;
        a.b(this.J);
        this.R.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean p() {
        int i10;
        if (this.f8357y == 0) {
            return !j();
        }
        if (j()) {
            return true;
        }
        int i11 = this.f5575w;
        View view = this.T;
        if (view != null) {
            i10 = view.getHeight();
        } else {
            i10 = 0;
        }
        if (i11 > i10) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void p0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.M = (d) parcelable;
            z0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean q(RecyclerView.o oVar) {
        return oVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final Parcelable q0() {
        d dVar = this.M;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (H() > 0) {
            View G = G(0);
            dVar2.f8383a = RecyclerView.n.O(G);
            dVar2.f8384b = this.K.e(G) - this.K.k();
        } else {
            dVar2.f8383a = -1;
        }
        return dVar2;
    }

    @Override // qa.a
    public final void setFlexLines(List<qa.c> list) {
        this.E = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int u(@NonNull RecyclerView.a0 a0Var) {
        return O0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int v(@NonNull RecyclerView.a0 a0Var) {
        return P0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int w(@NonNull RecyclerView.a0 a0Var) {
        return Q0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int x(@NonNull RecyclerView.a0 a0Var) {
        return O0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int y(@NonNull RecyclerView.a0 a0Var) {
        return P0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int z(@NonNull RecyclerView.a0 a0Var) {
        return Q0(a0Var);
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.o implements qa.b {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: e, reason: collision with root package name */
        public final float f8366e;

        /* renamed from: f, reason: collision with root package name */
        public float f8367f;

        /* renamed from: i, reason: collision with root package name */
        public int f8368i;

        /* renamed from: p, reason: collision with root package name */
        public final float f8369p;

        /* renamed from: q, reason: collision with root package name */
        public int f8370q;

        /* renamed from: r, reason: collision with root package name */
        public int f8371r;

        /* renamed from: s, reason: collision with root package name */
        public final int f8372s;

        /* renamed from: t, reason: collision with root package name */
        public final int f8373t;
        public final boolean u;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8366e = 0.0f;
            this.f8367f = 1.0f;
            this.f8368i = -1;
            this.f8369p = -1.0f;
            this.f8372s = 16777215;
            this.f8373t = 16777215;
        }

        @Override // qa.b
        public final int E() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // qa.b
        public final void F(int i10) {
            this.f8371r = i10;
        }

        @Override // qa.b
        public final float G() {
            return this.f8366e;
        }

        @Override // qa.b
        public final float L() {
            return this.f8369p;
        }

        @Override // qa.b
        public final int P() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // qa.b
        public final int R() {
            return this.f8371r;
        }

        @Override // qa.b
        public final boolean S() {
            return this.u;
        }

        @Override // qa.b
        public final int U() {
            return this.f8373t;
        }

        @Override // qa.b
        public final int W() {
            return this.f8372s;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // qa.b
        public final int getOrder() {
            return 1;
        }

        @Override // qa.b
        public final int l() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // qa.b
        public final int p() {
            return this.f8368i;
        }

        @Override // qa.b
        public final float q() {
            return this.f8367f;
        }

        @Override // qa.b
        public final int t() {
            return this.f8370q;
        }

        @Override // qa.b
        public final int v() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.f8366e);
            parcel.writeFloat(this.f8367f);
            parcel.writeInt(this.f8368i);
            parcel.writeFloat(this.f8369p);
            parcel.writeInt(this.f8370q);
            parcel.writeInt(this.f8371r);
            parcel.writeInt(this.f8372s);
            parcel.writeInt(this.f8373t);
            parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // qa.b
        public final void x(int i10) {
            this.f8370q = i10;
        }

        @Override // qa.b
        public final int y() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // qa.b
        public final int z() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        public b() {
            super(-2, -2);
            this.f8366e = 0.0f;
            this.f8367f = 1.0f;
            this.f8368i = -1;
            this.f8369p = -1.0f;
            this.f8372s = 16777215;
            this.f8373t = 16777215;
        }

        public b(Parcel parcel) {
            super(-2, -2);
            this.f8366e = 0.0f;
            this.f8367f = 1.0f;
            this.f8368i = -1;
            this.f8369p = -1.0f;
            this.f8372s = 16777215;
            this.f8373t = 16777215;
            this.f8366e = parcel.readFloat();
            this.f8367f = parcel.readFloat();
            this.f8368i = parcel.readInt();
            this.f8369p = parcel.readFloat();
            this.f8370q = parcel.readInt();
            this.f8371r = parcel.readInt();
            this.f8372s = parcel.readInt();
            this.f8373t = parcel.readInt();
            this.u = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.n.d P = RecyclerView.n.P(context, attributeSet, i10, i11);
        int i12 = P.f5578a;
        if (i12 != 0) {
            if (i12 == 1) {
                if (P.f5580c) {
                    f1(3);
                } else {
                    f1(2);
                }
            }
        } else if (P.f5580c) {
            f1(1);
        } else {
            f1(0);
        }
        g1(1);
        e1(4);
        this.S = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void b0(RecyclerView recyclerView) {
    }

    @Override // qa.a
    public final void i(qa.c cVar) {
    }
}
